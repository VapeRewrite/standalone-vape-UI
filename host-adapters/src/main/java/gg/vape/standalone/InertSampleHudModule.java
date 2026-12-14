package gg.vape.standalone;

import gg.vape.module.render.hud.HudModule;
import gg.vape.module.render.hud.HudModuleGroup;
import gg.vape.value.BooleanValue;

public final class InertSampleHudModule extends HudModule {
    public InertSampleHudModule() {
        super("Sample HUD", HudModuleGroup.HUD, "standalone_sample_hud");
        this.addValue(BooleanValue.create(this, "Sample setting", true));
    }
}
