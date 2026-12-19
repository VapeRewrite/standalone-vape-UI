package gg.vape.module.render.hud;

public class NoHurtCameraHudModule
extends HudModule {
    public NoHurtCameraHudModule() {
        super("NoHurtCam", HudModuleGroup.GAME, "legitmodeicon");
        this.setSuffix("Disables the hurt camera shaking effect");
    }
}
