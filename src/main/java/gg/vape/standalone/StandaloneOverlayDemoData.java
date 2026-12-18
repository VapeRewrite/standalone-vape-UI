package gg.vape.standalone;

import gg.vape.friend.OnlineFriend;
import gg.vape.friend.OnlineFriendActivityState;
import gg.vape.friend.ui.OnlineActivitySettingsFrame;
import gg.vape.friend.ui.OnlineCombatStatsSettingsFrame;
import gg.vape.friend.ui.OnlinePlayerPreviewSettingsFrame;
import gg.vape.friend.ui.OnlineRadarSettingsFrame;
import gg.vape.ui.click.frame.impl.online.OnlineConnectionBackdropFrame;
import gg.vape.friend.ui.PartyActivityListPanel;
import gg.vape.manager.client.OnlineConnectionManager;
import gg.vape.module.none.ClientSettings;
import gg.vape.module.none.TextGuiSettingsFrame;
import gg.vape.ui.click.frame.Frame;
import gg.vape.ui.click.frame.impl.target.TargetInfoSettingsFrame;
import gg.vape.wrapper.impl.EntityLivingBase;
import gg.vape.wrapper.impl.ResourceLocation;
import gg.vape.utils.render.EntityModelRenderBackend;
import gg.vape.utils.render.EntityModelRenderCache;
import gg.vape.utils.render.EntityModelRenderCacheKey;
import gg.vape.utils.render.GlImageTexture;
import gg.vape.utils.render.ImageRenderer;
import gg.vape.utils.render.RemoteImageTextureManager;
import gg.vape.wrapper.impl.Minecraft;

import java.awt.Color;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

final class StandaloneOverlayDemoData {
    private StandaloneOverlayDemoData() {
    }

    static void install() throws ReflectiveOperationException {
        OnlineCombatStatsSettingsFrame duelInfo =
                ClientSettings.getFrame(OnlineCombatStatsSettingsFrame.class);
        OnlineActivitySettingsFrame partyOverlay =
                ClientSettings.getFrame(OnlineActivitySettingsFrame.class);
        OnlineRadarSettingsFrame radar =
                ClientSettings.getFrame(OnlineRadarSettingsFrame.class);

        setField(duelInfo, "targetLabel", "Demo Opponent");
        setIntField(duelInfo, "targetHitCount", 4);
        setIntField(duelInfo, "localHitCount", 3);
        Method updateComparisons = OnlineCombatStatsSettingsFrame.class.getDeclaredMethod("updateComparisons");
        updateComparisons.setAccessible(true);
        updateComparisons.invoke(duelInfo);
        if (duelInfo.q()) {
            duelInfo.w();
        }

        radar.getSettings().radarMode.setValue(radar.getSettings().twoDimensionalRadarMode);

        OnlineConnectionManager.INSTANCE.getSettings().getShowSelf().setValue(false);
        installPartyActivityData(partyOverlay);
        cacheLocalPartyAvatar();
    }

    static boolean isOverlayFrame(Frame frame) {
        return frame instanceof TextGuiSettingsFrame
                || frame instanceof OnlinePlayerPreviewSettingsFrame
                || frame instanceof OnlineCombatStatsSettingsFrame
                || frame instanceof TargetInfoSettingsFrame
                || frame instanceof OnlineActivitySettingsFrame
                || frame instanceof OnlineRadarSettingsFrame
                || frame instanceof OnlineConnectionBackdropFrame;
    }

    static boolean beginRender(Frame frame) {
        boolean inputEnabled = ClientSettings.INSTANCE.inputEnabled;
        if (isOverlayFrame(frame)) {
            ClientSettings.INSTANCE.inputEnabled = false;
            gg.vape.wrapper.impl.Minecraft.setDemoOverlayMockMode(
                    true, frame instanceof OnlineRadarSettingsFrame);
        }
        return inputEnabled;
    }

    static void endRender(Frame frame, boolean inputEnabled) {
        if (isOverlayFrame(frame)) {
            gg.vape.wrapper.impl.Minecraft.setDemoOverlayMockMode(false, false);
            ClientSettings.INSTANCE.inputEnabled = inputEnabled;
        }
    }

    private static void installPartyActivityData(OnlineActivitySettingsFrame frame)
            throws ReflectiveOperationException {
        ArrayList<OnlineFriendActivityState> activities = new ArrayList<>();
        for (String name : new String[]{"Player1", "Player2"}) {
            OnlineFriend friend = new OnlineFriend(name);
            friend.setMinecraftUsername("Steve");
            activities.add(new OnlineFriendActivityState(friend));
        }

        PartyActivityListPanel panel = frame.getActivityListPanel();
        Method rebuildActivityPanels = PartyActivityListPanel.class.getDeclaredMethod(
                "rebuildActivityPanels", List.class);
        rebuildActivityPanels.setAccessible(true);
        Minecraft.setDemoOverlayMockMode(true, false);
        try {
            rebuildActivityPanels.invoke(panel, activities);
        } finally {
            Minecraft.setDemoOverlayMockMode(false, false);
        }
    }

    private static void cacheLocalPartyAvatar() throws ReflectiveOperationException {
        GlImageTexture localAvatar = ImageRenderer.loadResource("default_user", false, false);
        if (localAvatar == null) {
            throw new IllegalStateException("Could not load the bundled default avatar for mock party data");
        }
        installDefaultAvatarRenderer(localAvatar);

        Throwable[] failure = new Throwable[1];
        Thread initializeTextureCache = new Thread(() -> {
            try {
                RemoteImageTextureManager manager = RemoteImageTextureManager.getInstance();
                Field cachesField = RemoteImageTextureManager.class.getDeclaredField("cachesBySize");
                cachesField.setAccessible(true);
                Map<?, ?> caches = (Map<?, ?>)cachesField.get(manager);
                Object cache = caches.get(32);
                Field texturesField = cache.getClass().getDeclaredField("textures");
                texturesField.setAccessible(true);
                @SuppressWarnings("unchecked")
                Map<String, GlImageTexture> textures = (Map<String, GlImageTexture>)texturesField.get(cache);
                textures.put("Steve", localAvatar);
            } catch (ReflectiveOperationException | RuntimeException exception) {
                failure[0] = exception;
            }
        }, "standalone-overlay-texture-cache");
        initializeTextureCache.setDaemon(true);
        initializeTextureCache.start();
        try {
            initializeTextureCache.join();
        } catch (InterruptedException exception) {
            Thread.currentThread().interrupt();
            throw new IllegalStateException("Interrupted while preparing local mock avatar data", exception);
        }
        if (failure[0] != null) {
            throw new IllegalStateException("Could not prepare local mock avatar data", failure[0]);
        }
    }

    private static void installDefaultAvatarRenderer(GlImageTexture avatar)
            throws ReflectiveOperationException {
        Field renderersField = EntityModelRenderCache.class.getDeclaredField("renderers");
        renderersField.setAccessible(true);
        @SuppressWarnings("unchecked")
        Map<EntityModelRenderCacheKey, EntityModelRenderBackend> renderers =
                (Map<EntityModelRenderCacheKey, EntityModelRenderBackend>)renderersField.get(null);
        renderers.put(new EntityModelRenderCacheKey("steve"), new EntityModelRenderBackend() {
            @Override
            public void captureEntity(EntityLivingBase entity) {
            }

            @Override
            public void render(float x, float y, int width, int height, Color color, float cornerRadius) {
                ImageRenderer.drawTexture(color, x, y, avatar, width, height, false);
            }

            @Override
            public void captureTexture(ResourceLocation texture) {
            }

            @Override
            public void dispose() {
            }
        });
    }

    private static void setField(Object target, String name, Object value) throws ReflectiveOperationException {
        Field field = target.getClass().getDeclaredField(name);
        field.setAccessible(true);
        field.set(target, value);
    }

    private static void setIntField(Object target, String name, int value) throws ReflectiveOperationException {
        Field field = target.getClass().getDeclaredField(name);
        field.setAccessible(true);
        field.setInt(target, value);
    }
}
