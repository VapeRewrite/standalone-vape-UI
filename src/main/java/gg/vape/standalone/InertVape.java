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
import java.util.function.Predicate;

public final class InertVape extends Vape {
    @Override
    public void traceStep(int step) {
    }

    public void initializeDemoServices() {
        INSTANCE = this;
        IndependentSettingsManager independentSettingsManager = new IndependentSettingsManager();
        ValueManager valueManager = new ValueManager();
        setStandaloneIndependentSettingsManager(independentSettingsManager);
        setStandaloneValueManager(valueManager);
        Mapper mapper = new Mapper();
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
        setStandaloneMapper(mapper);
        ModManager modManager = new ModManager();
        setStandaloneModManager(modManager);
        PublicProfileSettings publicProfileSettings = new PublicProfileSettings();
        setStandalonePublicProfileSettings(publicProfileSettings);
        NotificationManager notificationManager = new NotificationManager();
        setStandaloneNotificationManager(notificationManager);
        EventBus.getInstance().registerListener(notificationManager, new Predicate[0]);

        ModuleProfileMetadataCodec metadata = new ModuleProfileMetadataCodec(true);
        InertSampleMod sample = new InertSampleMod();
        sample.setFavorite(true);
        metadata.getSelectedModules().add(sample);
        modManager.addStandaloneActiveModule(sample);
        modManager.addStandaloneActiveModule(new TextGuiSettings());
        modManager.addStandaloneActiveModule(new InertSampleHudModule());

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

        gg.vape.module.none.ClientSettings demoClientSettings = new gg.vape.module.none.ClientSettings();
        modManager.addStandaloneActiveModule(demoClientSettings);
        profilesManager.setActiveProfile(demoProfile);

        setStandaloneDemoServices(
                mapper,
                independentSettingsManager,
                valueManager,
                modManager,
                new MacroManager(),
                new SearchManager(),
                new FontSelector(),
                publicProfileSettings,
                new InertClientSettings(),
                notificationManager,
                new FriendManager(),
                new OnlineFriendManager(),
                metadata,
                profilesManager,
                null);
        new VisibleModuleListFrame();
        VisibleModuleListFrame.e();
    }

    @Override
    public void saveAndStop() {
    }
}
