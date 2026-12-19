package gg.vape.module.render.hud;

public class NoClickDelayHudModule
extends HudModule {
    public NoClickDelayHudModule() {
        super("NoClickDelay", HudModuleGroup.GAME, "no_click_delay2");
        this.setSuffix("Removes the click delay that normally occurs after missing an attack");
    }
}
