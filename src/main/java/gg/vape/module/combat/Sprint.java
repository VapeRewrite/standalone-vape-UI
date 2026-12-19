package gg.vape.module.combat;

import gg.vape.Vape;
import gg.vape.event.EventHandler;
import gg.vape.module.Category;
import gg.vape.module.Mod;
import gg.vape.module.blatant.Scaffold;
import gg.vape.module.control.SharedModuleControlClaims;
import gg.vape.value.BooleanValue;
import gg.vape.wrapper.impl.KeyBinding;
import gg.vape.wrapper.impl.Minecraft;
import gg.vape.wrapper.impl.PotionRegistry;

public class Sprint
extends Mod {
    private final BooleanValue cancelInvis = BooleanValue.create(this, "Cancel Invis", false, "Does not sprint when you are invisible.\nUseful to prevent sprint particles.");
    private static final long MODULE_ID = -2755412642150416500L;

    public Sprint() {
        super("Sprint", (int)MODULE_ID, Category.COMBAT, "Sets your sprinting to true.");
        this.addValue(this.cancelInvis);
    }
}
