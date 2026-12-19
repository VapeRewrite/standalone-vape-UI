package gg.vape.module.render.hud;

public class NoHurtDelayHudModule
extends HudModule {
    public NoHurtDelayHudModule() {
        super("NoJumpDelay", HudModuleGroup.GAME, "no_jump_delay");
        this.setSuffix("Removes the delay between jumps when hitting a block above you");
    }
}
