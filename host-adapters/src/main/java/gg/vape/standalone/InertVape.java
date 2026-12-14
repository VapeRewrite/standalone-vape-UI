package gg.vape.standalone;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import gg.vape.Vape;
import gg.vape.config.ModuleProfileMetadataCodec;
import gg.vape.config.Profile;
import gg.vape.config.PublicProfileSettings;
import gg.vape.event.EventBus;
import gg.vape.manager.MacroManager;
import gg.vape.manager.ModManager;
import gg.vape.manager.SearchManager;
import gg.vape.manager.ValueManager;
import gg.vape.manager.client.FriendManager;
import gg.vape.manager.client.IndependentSettingsManager;
import gg.vape.manager.client.OnlineFriendManager;
import gg.vape.manager.client.ProfilesManager;
import gg.vape.mapping.Mapper;
import gg.vape.mapping.mappings.MEnchantment;
import gg.vape.mapping.mappings.MResourceLocation;
import gg.vape.module.Mod;
import gg.vape.module.none.TextGuiSettings;
import gg.vape.notification.NotificationManager;
import gg.vape.ui.click.frame.impl.VisibleModuleListFrame;
import gg.vape.ui.font.FontSelector;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Map;
import java.util.function.Predicate;
import sun.misc.Unsafe;

public final class InertVape extends Vape {
    @Override
    public void traceStep(int step) {
    }

    public void initializeDemoServices() throws ReflectiveOperationException {
        Unsafe unsafe = getUnsafe();
        Mapper mapper = (Mapper)unsafe.allocateInstance(Mapper.class);
        setField("mapper", mapper);
        mapper.RC = new MEnchantment();
        mapper.resourceLocation = new MResourceLocation() {
            @Override
            public Object create(String location) {
                return location;
            }

            @Override
            public String getPath(Object resourceLocationHandle) {
                return String.valueOf(resourceLocationHandle);
            }
        };
        setField("independentSettingsManager", new IndependentSettingsManager());
        setField("valueManager", new ValueManager());
        ModManager modManager = new ModManager();
        setField("modManager", modManager);
        setField("macroManager", new MacroManager());
        setField("searchManager", new SearchManager());
        setField("fontSelector", new FontSelector());
        setField("publicProfileSettings", new PublicProfileSettings());
        setField("clientSettings", new InertClientSettings());
        NotificationManager notificationManager = new NotificationManager();
        setField("notificationManager", notificationManager);
        EventBus.getInstance().registerListener(notificationManager, new Predicate[0]);
        setField("friendManager", new FriendManager());
        setField("onlineFriendManager", new OnlineFriendManager());

        ModuleProfileMetadataCodec metadata =
                (ModuleProfileMetadataCodec)unsafe.allocateInstance(ModuleProfileMetadataCodec.class);
        Field selectedModules = ModuleProfileMetadataCodec.class.getDeclaredField("selectedModules");
        ArrayList<Mod> samples = new ArrayList<>();
        InertSampleMod sample = new InertSampleMod();
        sample.setFavorite(true);
        samples.add(sample);
        unsafe.putObject(metadata, unsafe.objectFieldOffset(selectedModules), samples);
        setField("moduleProfileMetadataCodec", metadata);

        Field activeModules = ModManager.class.getDeclaredField("activeModulesByType");
        activeModules.setAccessible(true);
        @SuppressWarnings("unchecked")
        Map<Class<? extends Mod>, Mod> active = (Map<Class<? extends Mod>, Mod>)activeModules.get(modManager);
        active.put(InertSampleMod.class, sample);
        active.put(TextGuiSettings.class, new TextGuiSettings());

        Method registerModule = ModManager.class.getDeclaredMethod(
                "registerModule", Mod.class, java.util.List.class, boolean.class);
        registerModule.setAccessible(true);
        registerModule.invoke(modManager, new InertSampleHudModule(), java.util.Collections.emptyList(), false);

        setField("onlineManager", (gg.vape.manager.client.OnlineManager)unsafe.allocateInstance(InertOnlineManager.class));

        ProfilesManager profilesManager = new ProfilesManager();
        Profile demoProfile = new Profile("Standalone Demo", "4.21");
        JsonObject profileData = new JsonObject();
        profileData.add("modules", new JsonArray());
        profileData.add("enabled", new JsonObject());
        profileData.add("legit_enabled", new JsonObject());
        JsonObject profileJson = new JsonObject();
        profileJson.addProperty("name", "Standalone Demo");
        profileJson.add("data", profileData);
        demoProfile.loadJson(profileJson);
        profilesManager.getProfiles().add(demoProfile);
        setObjectField(unsafe, profilesManager, ProfilesManager.class, "activeProfile", demoProfile);
        setField("profilesManager", profilesManager);

        gg.vape.module.none.ClientSettings demoClientSettings = new gg.vape.module.none.ClientSettings();
        active.put(gg.vape.module.none.ClientSettings.class, demoClientSettings);
        new VisibleModuleListFrame();
        VisibleModuleListFrame.e();
    }

    @Override
    public void saveAndStop() {
    }

    private void setField(String name, Object value) throws ReflectiveOperationException {
        Field field = Vape.class.getDeclaredField(name);
        field.setAccessible(true);
        field.set(this, value);
    }

    private static void setObjectField(Unsafe unsafe, Object target, Class<?> owner, String name, Object value)
            throws ReflectiveOperationException {
        Field field = owner.getDeclaredField(name);
        unsafe.putObject(target, unsafe.objectFieldOffset(field), value);
    }

    private static Unsafe getUnsafe() throws ReflectiveOperationException {
        Field field = Unsafe.class.getDeclaredField("theUnsafe");
        field.setAccessible(true);
        return (Unsafe)field.get(null);
    }
}
