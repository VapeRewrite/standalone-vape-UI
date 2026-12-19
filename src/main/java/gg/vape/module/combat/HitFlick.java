package gg.vape.module.combat;

import gg.vape.Vape;
import gg.vape.config.ClientSettings;
import gg.vape.event.EventHandler;
import gg.vape.event.EventPriority;
import gg.vape.input.AttackKeyController;
import gg.vape.mapping.MappedClasses;
import gg.vape.module.Category;
import gg.vape.module.Mod;
import gg.vape.combat.AttackPacketTimingTracker;
import gg.vape.module.combat.hitflick.HitFlickAdaptiveRotationController;
import gg.vape.module.combat.silentaura.SilentAuraAdaptiveRotationEntry;
import gg.vape.module.combat.silentaura.SilentAuraRotationMode;
import gg.vape.module.control.PrimaryActionControlClaim;
import gg.vape.module.control.SharedModuleControlClaims;
import gg.vape.rotation.AdaptiveRotationController;
import gg.vape.rotation.RotationAngles;
import gg.vape.rotation.RotationControlClaim;
import gg.vape.rotation.RotationManager;
import gg.vape.unmap.ItemLimitData;
import gg.vape.utils.MathUtil;
import gg.vape.utils.RotationUtil;
import gg.vape.utils.TimerUtil;
import gg.vape.utils.Vec3d;
import gg.vape.utils.network.PacketDispatchGuard;
import gg.vape.value.BooleanValue;
import gg.vape.value.EntityTargetFilterValue;
import gg.vape.value.LimitValue;
import gg.vape.value.NumberValue;
import gg.vape.wrapper.impl.EntityLivingBase;
import gg.vape.wrapper.impl.EntityPlayerSP;
import gg.vape.wrapper.impl.ItemStack;
import gg.vape.wrapper.impl.KeyBinding;
import gg.vape.wrapper.impl.Minecraft;
import gg.vape.wrapper.impl.Packet;
import gg.vape.wrapper.impl.RayTraceResult;
import gg.vape.wrapper.impl.UseEntityPacketBridge;
import gg.vape.wrapper.impl.Vec3;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.Queue;
import java.util.concurrent.ThreadLocalRandom;
import gg.vape.event.impl.EventClickMouse;
import gg.vape.event.impl.EventKeyInputBase;
import gg.vape.event.impl.EventKeyPress;
import gg.vape.event.impl.EventMouseButton;
import gg.vape.event.impl.EventPacketSend;
import gg.vape.event.impl.EventPostAttack;
import gg.vape.event.impl.EventPreAttack;
import gg.vape.event.impl.EventPrePlayerTick;
import gg.vape.event.impl.EventPreTick;
import gg.vape.event.impl.EventSetSprinting;
import gg.vape.event.impl.SyntheticAttackRequestEvent;

public class HitFlick
extends Mod {
    private final BooleanValue randomizeOffset;
    private final NumberValue chance;
    private final NumberValue angle;
    private final NumberValue flickDelay;
    private final EntityTargetFilterValue targetFilter = EntityTargetFilterValue.createForModule(this);
    private final BooleanValue selectHits;
    private final BooleanValue strafeInvert;
    private final NumberValue randomizeOffsetRange;
    private final BooleanValue blink = BooleanValue.create(this, "Blink", false, "Chokes outgoing packets during the flick and flushes once the attack is sent");
    private final LimitValue allowedItems;
    private final BooleanValue limitToItems;

    public HitFlick() {
        super("HitFlick", -3580417, Category.COMBAT, "Flicks off and on target to displace knockback angle");
        this.angle = NumberValue.create(this, "Angle", "#", "deg", 0.0, 90.0, 360.0, 1.0, "0 = none, 90 = right, 180 = pull toward, 270 = left");
        this.chance = NumberValue.create(this, "Chance", "#", "%", 0.0, 100.0, 100.0, 1.0, "Chance of starting a hit flick for a given attack");
        this.flickDelay = NumberValue.create(this, "Flick delay", "#", "ms", 0.0, 250.0, 2000.0, 25.0, "Minimum delay between hit flick attempts");
        this.randomizeOffset = BooleanValue.create(this, "Randomize offset", false, "Randomizes the configured angle by a per-flick range");
        this.randomizeOffsetRange = NumberValue.create(this, "Randomize offset", "#", "deg", 0.0, 0.0, 180.0, 1.0, "Applies a random offset range around Angle\nExample: 10 means Angle +/- 5 degrees per flick");
        this.strafeInvert = BooleanValue.create(this, "Strafe invert", false, "Flips the flick side when you strafe toward the current push direction");
        this.selectHits = BooleanValue.create(this, "Select hits", true, "Only start a hit flick when the target is vulnerable");
        this.limitToItems = BooleanValue.create(this, "Limit to items", false, "HitFlick functions only while holding selected items");
        this.allowedItems = LimitValue.create(this, "hitflick-alloweditems", "Allowed Items", LimitValue.ALLOW_LIST_COLOR, Arrays.asList(new ItemLimitData("swords")));
        this.randomizeOffset.addDependentValues(this.randomizeOffsetRange);
        this.limitToItems.addDependentValues(this.allowedItems);
        this.limitToItems.setCompactListValue(this.allowedItems);
        this.addValue(this.targetFilter, this.angle, this.chance, this.flickDelay, this.randomizeOffset, this.randomizeOffsetRange, this.strafeInvert, this.selectHits, this.blink, this.limitToItems, this.allowedItems);
        this.chance.setMaximumFractionDigits(0);
    }

    public float getAttackRotationSpeed() { return 0.0f; }

    public float getFlickAwayRotationSpeed() { return 0.0f; }

    public SilentAuraRotationMode getRotationMode() { return null; }
}
