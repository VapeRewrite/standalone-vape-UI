package gg.vape.module.combat;

import gg.vape.config.ClientSettings;
import gg.vape.event.EventHandler;
import gg.vape.mapping.MappedClasses;
import gg.vape.module.Category;
import gg.vape.module.Mod;
import gg.vape.utils.MathUtil;
import gg.vape.utils.RotationUtil;
import gg.vape.value.BooleanValue;
import gg.vape.value.NumberValue;
import gg.vape.value.RandomValue;
import gg.vape.wrapper.impl.EntityPlayerSP;
import gg.vape.wrapper.impl.ForgeVersion;
import gg.vape.wrapper.impl.KeyBinding;
import gg.vape.wrapper.impl.Minecraft;
import gg.vape.wrapper.impl.Packet;
import gg.vape.wrapper.impl.PotionRegistry;
import gg.vape.wrapper.impl.SPacketEntityVelocity;
import java.util.Random;

public class JumpReset
extends Mod {
    private final RandomValue accuracy;
    public final NumberValue chance;
    private static final long MODULE_ID = 4814624859532464040L;
    private final BooleanValue waterCheck;
    public final BooleanValue onlyWhenTargeting;

    public JumpReset() {
        super("JumpReset", (int)MODULE_ID, Category.COMBAT, "Reduces knockback taken by jumping when hit");
        this.onlyWhenTargeting = BooleanValue.create(this, "Only when targeting", false, "Only reduce knockback while being face to face with opponent");
        this.accuracy = RandomValue.createWithDescription(this, "Accuracy", "#", "%", 0.0, 40.0, 60.0, 100.0, 1.0, "If you will jump, this is the chance that you will actually land a perfect jump reset on time");
        this.chance = NumberValue.createWithDescription(this, "Chance", "#", "%", 0.0, 40.0, 100.0, "Chance of reducing knockback");
        this.waterCheck = BooleanValue.create(this, "Water check", false, "Won't reduce knockback if in water");
        this.addValue(this.chance, this.accuracy, this.onlyWhenTargeting, this.waterCheck);
        this.chance.setMaximumFractionDigits(0);
    }

}
