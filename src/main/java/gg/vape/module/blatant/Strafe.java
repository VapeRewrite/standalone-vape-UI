package gg.vape.module.blatant;

import gg.vape.Vape;
import gg.vape.config.ClientSettings;
import gg.vape.event.EventHandler;
import gg.vape.input.KeyBindingHelper;
import gg.vape.module.Category;
import gg.vape.module.Mod;
import gg.vape.module.combat.AimAssist;
import gg.vape.utils.RotationUtil;
import gg.vape.value.NumberValue;
import gg.vape.wrapper.impl.EntityLivingBase;
import gg.vape.wrapper.impl.EntityPlayerSP;
import gg.vape.wrapper.impl.GameSettings;
import gg.vape.wrapper.impl.KeyBinding;
import gg.vape.wrapper.impl.Minecraft;

public class Strafe
extends Mod {
    private final NumberValue selfMinAngle;
    private final NumberValue distance = NumberValue.create((Object)this, "Distance", "#.#", "", 0.1, 3.3, 6.0, 0.1);
    private final NumberValue targetMinAngle;
    private final NumberValue speed = NumberValue.create(this, "Speed", "#.#", "", 0.1, 0.5, 1.0);

    public Strafe() {
        super("Strafe", -256, Category.OTHER);
        this.targetMinAngle = NumberValue.create(this, "Target minimum angle", "#", "", 1.0, 120.0, 360.0);
        this.selfMinAngle = NumberValue.create(this, "Your minimum angle", "#", "", 1.0, 90.0, 360.0);
        this.addValue(this.distance, this.speed, this.targetMinAngle, this.selfMinAngle);
    }
}
