package gg.vape.module.blatant;

import gg.vape.event.EventHandler;
import gg.vape.module.Category;
import gg.vape.module.Mod;
import gg.vape.value.BooleanValue;
import gg.vape.wrapper.impl.EntityPlayerSP;
import gg.vape.wrapper.impl.Minecraft;

public class SafeWalk
extends Mod {
    private static final long MODULE_ID = -5388886013077358019L;
    private final BooleanValue directionCheck = BooleanValue.create(this, "Direction Check", true, "Checks if you're walking forwards and it'll allow you to walk off the edge");

    public SafeWalk() {
        super("SafeWalk", (int)MODULE_ID, Category.WORLD, "Helps you from falling off the edge.");
        this.addValue(this.directionCheck);
    }
}
