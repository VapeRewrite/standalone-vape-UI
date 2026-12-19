package gg.vape.standalone;

import gg.vape.Vape;
import gg.vape.module.Category;
import gg.vape.module.none.ClientSettings;
import gg.vape.module.none.TextGuiSettingsFrame;
import gg.vape.friend.ui.OnlineFriendsFrame;
import gg.vape.friend.ui.OnlineActivitySettingsFrame;
import gg.vape.friend.ui.OnlineCombatStatsSettingsFrame;
import gg.vape.friend.ui.OnlinePlayerPreviewSettingsFrame;
import gg.vape.friend.ui.OnlineRadarSettingsFrame;
import gg.vape.ui.click.frame.Frame;
import gg.vape.ui.click.frame.FrameStackManager;
import gg.vape.ui.click.frame.impl.ClientSettingsFrame;
import gg.vape.ui.click.frame.impl.ClientSettingsSearchFrame;
import gg.vape.ui.click.frame.impl.ClientSettingsSectionFrame;
import gg.vape.ui.click.frame.impl.ModuleCategoryFrame;
import gg.vape.ui.click.frame.impl.ModuleSearchFrame;
import gg.vape.ui.click.frame.impl.VisibleModuleListFrame;
import gg.vape.ui.click.frame.impl.FrameMacros;
import gg.vape.ui.click.frame.impl.target.TargetInfoSettingsFrame;
import gg.vape.ui.click.frame.impl.hud.HudEditorReturnToMainLayerFrame;
import gg.vape.ui.click.frame.impl.hud.HudModuleConfigFrame;
import gg.vape.ui.click.frame.impl.hud.HudModuleOverviewFrame;
import gg.vape.ui.click.frame.impl.hud.HudModuleSelectorFrame;
import gg.vape.ui.click.frame.impl.profile.ProfilesSettingsFrame;
import gg.vape.ui.click.frame.impl.quickactions.QuickActionsFrame;
import gg.vape.wrapper.impl.Minecraft;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;

public final class StandaloneUiFrameBootstrap {
    private StandaloneUiFrameBootstrap() {
    }

    public static List<Frame> initialize(ModuleCategoryFrame renderCategory)
            throws ReflectiveOperationException {
        ArrayList<Frame> frames = new ArrayList<>();
        registerOverlayFrames();

        VisibleModuleListFrame favoritesFrame = new VisibleModuleListFrame();
        register(favoritesFrame);
        frames.add(favoritesFrame);
        VisibleModuleListFrame.e();

        OnlineFriendsFrame friendsFrame = new OnlineFriendsFrame();
        register(friendsFrame);
        frames.add(friendsFrame);

        ProfilesSettingsFrame profilesFrame = new ProfilesSettingsFrame();
        register(profilesFrame);
        frames.add(profilesFrame);

        FrameMacros macrosFrame = new FrameMacros();
        register(macrosFrame);
        frames.add(macrosFrame);

        QuickActionsFrame quickActionsFrame = new QuickActionsFrame();
        register(quickActionsFrame);
        frames.add(quickActionsFrame);

        HudModuleConfigFrame hudModuleConfigFrame = new HudModuleConfigFrame();
        register(hudModuleConfigFrame, ClientSettings.hudEditorStack);
        HudModuleSelectorFrame hudModuleSelectorFrame = new HudModuleSelectorFrame();
        register(hudModuleSelectorFrame, ClientSettings.hudEditorStack);
        register(hudModuleSelectorFrame.getModuleListPanel(), ClientSettings.hudEditorStack);
        HudModuleOverviewFrame hudModuleOverviewFrame = new HudModuleOverviewFrame();
        register(hudModuleOverviewFrame, ClientSettings.hudEditorStack);
        register(hudModuleOverviewFrame.getModuleList(), ClientSettings.hudEditorStack);
        register(new HudEditorReturnToMainLayerFrame(), ClientSettings.hudEditorStack);

        ModuleSearchFrame moduleSearchFrame = new ModuleSearchFrame();
        ClientSettings.moduleSearchFrame = moduleSearchFrame;
        register(moduleSearchFrame);
        frames.add(moduleSearchFrame);

        ClientSettingsSearchFrame searchFrame = new ClientSettingsSearchFrame();
        Field settingsSearchFrame = ClientSettings.class.getDeclaredField("settingsSearchFrame");
        settingsSearchFrame.setAccessible(true);
        settingsSearchFrame.set(null, searchFrame);
        register(searchFrame);
        frames.add(searchFrame);

        ClientSettingsFrame settingsFrame = new ClientSettingsFrame();
        register(settingsFrame);
        frames.add(settingsFrame);

        ClientSettingsSectionFrame settingsSectionFrame = new ClientSettingsSectionFrame();
        register(settingsSectionFrame);
        frames.add(settingsSectionFrame);

        ArrayList<Category> categories = new ArrayList<>();
        categories.add(Category.COMBAT);
        if (Vape.INSTANCE.isFeatureDisabled()) {
            categories.add(Category.OTHER);
        }
        categories.add(Category.RENDER);
        categories.add(Category.UTILITY);
        categories.add(Category.WORLD);
        categories.add(Category.INVENTORY);
        for (Category category : categories) {
            ModuleCategoryFrame categoryFrame = category == Category.RENDER
                    ? renderCategory
                    : new ModuleCategoryFrame(category);
            register(categoryFrame);
            frames.add(categoryFrame);
        }

        searchFrame.M(18.0, 20.0);
        settingsFrame.M(18.0, 20.0);
        settingsFrame.setVisible(false);
        searchFrame.setVisible(true);
        settingsSectionFrame.setVisible(false);
        favoritesFrame.setVisible(true);

        double startX = 18.0 + settingsFrame.A() + 8.0;
        double availableWidth = Minecraft.J() / 2.0 - 10.0;
        double x = startX;
        double y = 20.0;
        double rowHeight = 0.0;
        for (Frame frame : frames) {
            if (!(frame instanceof ModuleCategoryFrame)
                    || frame instanceof VisibleModuleListFrame
                    || frame instanceof ClientSettingsSearchFrame) {
                continue;
            }
            if (x > startX && x + frame.A() > availableWidth) {
                x = startX;
                y += rowHeight + 8.0;
                rowHeight = 0.0;
            }
            frame.M(x, y);
            frame.setVisible(true);
            rowHeight = Math.max(rowHeight, frame.L());
            x += frame.A() + 8.0;
        }
        favoritesFrame.M(startX, y + rowHeight + 8.0);
        double miscX = Math.max(490.0, availableWidth + 20.0);
        friendsFrame.M(miscX, 20.0);
        profilesFrame.M(miscX + 120.0, 20.0);
        macrosFrame.M(miscX + 240.0, 20.0);
        friendsFrame.setVisible(false);
        profilesFrame.setVisible(false);
        macrosFrame.setVisible(false);
        ProfilesSettingsFrame.refreshProfileList();
        return frames;
    }

    private static void registerOverlayFrames() throws ReflectiveOperationException {
        TextGuiSettingsFrame textGuiFrame = new TextGuiSettingsFrame();
        textGuiFrame.setShowDisabledOverlay(false);
        textGuiFrame.setHeaderBackgroundWhenFrameBackgroundDisabled(true);
        addOverlayFrame(textGuiFrame, 340.0, 20.0);
        addOverlayFrame(new OnlinePlayerPreviewSettingsFrame(), 340.0, 20.0);
        addOverlayFrame(new OnlineCombatStatsSettingsFrame(), 200.0, 20.0);
        addOverlayFrame(new TargetInfoSettingsFrame(), 200.0, 130.0);
        addOverlayFrame(new OnlineActivitySettingsFrame(), 340.0, 160.0);
        addOverlayFrame(new OnlineRadarSettingsFrame(), 340.0, 100.0);
        StandaloneOverlayDemoData.install();
    }

    private static void addOverlayFrame(Frame frame, double x, double y)
            throws ReflectiveOperationException {
        register(frame);
        frame.setVisible(false);
        frame.c(false);
        frame.M(x, y);
    }

    private static void register(Frame frame) throws ReflectiveOperationException {
        register(frame, ClientSettings.mainStack);
    }

    private static void register(Frame frame, FrameStackManager... stacks)
            throws ReflectiveOperationException {
        Method registerFrame = ClientSettings.class.getDeclaredMethod(
                "registerFrame", Frame.class, FrameStackManager[].class);
        registerFrame.setAccessible(true);
        registerFrame.invoke(null, new Object[]{frame, stacks});
    }

}
