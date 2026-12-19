package gg.vape.module.render.hud;

public class ReachDisplayHudModule
extends HudModule {
    private long lastAttackTime;
    private float lastReach;

    public float getLastReach() {
        if (System.currentTimeMillis() - this.lastAttackTime >= 5000L) {
            this.lastReach = 0.0f;
            this.lastAttackTime = 0L;
        }
        return this.lastReach;
    }

    public ReachDisplayHudModule() {
        super("Reach Display", HudModuleGroup.HUD, "reach_display");
        this.setSuffix("Shows how far away your last attack was");
    }
}
