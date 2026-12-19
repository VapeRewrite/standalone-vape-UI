package gg.vape.module.combat;

import gg.vape.Vape;
import gg.vape.event.EventHandler;
import gg.vape.mapping.MappedClasses;
import gg.vape.module.Category;
import gg.vape.module.Mod;
import gg.vape.module.combat.autoclicker.AutoClickerEntityPositionState;
import gg.vape.notification.NotificationType;
import gg.vape.unmap.ModeOption;
import gg.vape.utils.RayTraceUtil;
import gg.vape.utils.RotationUtil;
import gg.vape.value.BooleanValue;
import gg.vape.value.ModeValue;
import gg.vape.value.NumberValue;
import gg.vape.value.RandomValue;
import gg.vape.wrapper.impl.EffectRenderer;
import gg.vape.wrapper.impl.Entity;
import gg.vape.wrapper.impl.EntityFX;
import gg.vape.wrapper.impl.EntityOtherPlayerMP;
import gg.vape.wrapper.impl.EntityPlayerSP;
import gg.vape.wrapper.impl.ForgeVersion;
import gg.vape.wrapper.impl.Minecraft;
import gg.vape.wrapper.impl.Packet;
import gg.vape.wrapper.impl.RayTraceResult;
import gg.vape.wrapper.impl.World;
import gg.vape.wrapper.impl.WorldClient;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;
import gg.vape.event.impl.EventPostAttack;
import gg.vape.event.impl.EventPostRenderTick;
import gg.vape.event.impl.EventPostTick;
import gg.vape.event.impl.EventPreRenderTick;
import gg.vape.event.impl.EventPreTick;

public class Reach
extends Mod {
    private final BooleanValue misplace;
    private final BooleanValue disableInWater;
    private final NumberValue chance;
    private final RandomValue range = RandomValue.createWithDescription(this, "Range", "#.##", "", 3.0, 3.0, 3.1, 4.0, 0.01, "The range in which your reach will be increased to.");
    private final BooleanValue verticalCheck;
    private final ModeValue chanceMode;
    private final BooleanValue disadvantage;
    private final BooleanValue onlyWhileSprinting;
    private final ModeOption normalMode;
    private final ModeOption advancedMode;

    public Reach() {
        super("Reach", -16711936, Category.COMBAT, "Extends attack reach");
        this.chance = NumberValue.createWithDescription(this, "Chance", "#", "%", 0.0, 50.0, 100.0, "The chance of reach taking affect when hitting an opponent");
        this.advancedMode = new ModeOption("Advanced");
        this.normalMode = new ModeOption("Normal");
        this.chanceMode = ModeValue.create((Object)this, "Chance mode", this.advancedMode, this.advancedMode, this.normalMode);
        this.misplace = BooleanValue.create(this, "Misplace", false, "Pulls players towards you rather than giving you extra reach distance. Uses the minimum slider value.");
        this.disadvantage = BooleanValue.create(this, "Disadvantage", false, "Moves misplaced players in opposite direction. Useful for framing other players");
        this.verticalCheck = BooleanValue.create(this, "Vertical check", false, "Prevents hitting players which are y0.2 above or below you\nfor more legitimate use");
        this.onlyWhileSprinting = BooleanValue.create(this, "Only while sprinting", false, "Only give extra reach while sprinting");
        this.disableInWater = BooleanValue.create(this, "Disable in water", false, "Won't give any extra reach while standing in water");
        this.misplace.addDependentValues(this.disadvantage);
        this.range.setAbsoluteClampLimit(100.0);
        this.addValue(this.range, this.chance, this.chanceMode, this.misplace, this.disadvantage, this.verticalCheck, this.onlyWhileSprinting, this.disableInWater);
    }

    public double getReachDistance() { return 0.0d; }
}
