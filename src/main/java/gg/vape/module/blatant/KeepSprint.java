package gg.vape.module.blatant;

import gg.vape.Vape;
import gg.vape.event.EventHandler;
import gg.vape.module.Category;
import gg.vape.module.Mod;
import gg.vape.module.blatant.Scaffold;
import gg.vape.utils.MathUtil;
import gg.vape.utils.TimerUtil;
import gg.vape.value.BooleanValue;
import gg.vape.value.NumberValue;
import gg.vape.wrapper.impl.EntityPlayerSP;
import gg.vape.wrapper.impl.Minecraft;

public class KeepSprint
extends Mod {
    private final NumberValue retainFactor = new NumberValue(this, "Retain factor", 0.95, 0.6, 1.0, "#.##", "");
    private final BooleanValue resetSprint = new BooleanValue((Object)this, "Reset sprint", false);
    private static final long MODULE_ID = -249991328817855756L;

    public KeepSprint() {
        super("KeepSprint", (int)MODULE_ID, Category.OTHER, "Prevents you from losing sprint when attacking");
        this.addValue(this.retainFactor, this.resetSprint);
    }
}
