package gg.vape.module.render.animations;

import gg.vape.module.Mod;
import gg.vape.value.RandomValue;

public class LegacyBlockingPacketBufferedAnimationsMode
extends AnimationsMode {
    private final RandomValue delay;

    @Override
    public boolean isBlocking() {
        return false;
    }

    public LegacyBlockingPacketBufferedAnimationsMode(Mod parent, String name) {
        super(parent, name);
        this.delay = RandomValue.create(this, "Delay", "#", "", 0.0, 50.0, 100.0, 500.0);
        this.addValue(this.delay);
    }
}
