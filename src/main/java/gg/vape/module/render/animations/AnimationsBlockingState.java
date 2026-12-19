package gg.vape.module.render.animations;

import gg.vape.module.Mod;
import gg.vape.value.RandomValue;

public class AnimationsBlockingState
extends AnimationsMode {
    private boolean blocking = false;
    private final RandomValue chance = RandomValue.createWithDescription(this, "Chance", "#", "%", 0.0, 70.0, 90.0, 100.0, 1.0, "Chance that a click will blockhit\n(Blocks per second = Your CPS * Chance)");

    public AnimationsBlockingState(Mod parent, String name) {
        super(parent, name);
        this.addValue(this.chance);
    }

    @Override
    public boolean shouldBlock() {
        return this.chance.getRandomValue() >= Math.random() * 100.0;
    }

    @Override
    public String getDetailedSuffix() {
        return this.chance.getDisplayValue();
    }

    @Override
    public boolean isBlocking() {
        return this.blocking;
    }
}
