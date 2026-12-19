package gg.vape.module.render.animations;

import gg.vape.module.Mod;

public class DamageResponsiveAnimationsMode
extends AnimationsMode {
    @Override
    public boolean shouldBlock() {
        return false;
    }

    @Override
    public boolean isBlocking() {
        return false;
    }


    public DamageResponsiveAnimationsMode(Mod parent, String name) {
        super(parent, name);
    }
}
