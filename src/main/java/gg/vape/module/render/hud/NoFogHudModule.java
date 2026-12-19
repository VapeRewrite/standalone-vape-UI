package gg.vape.module.render.hud;

public class NoFogHudModule
extends HudModule {
    public NoFogHudModule() {
        super("Clear Water", HudModuleGroup.GAME, "clearwater");
        this.setSuffix("Makes water clear when under water");
    }
}
