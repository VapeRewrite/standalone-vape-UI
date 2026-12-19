package gg.vape.module.combat;

import gg.vape.Vape;
import gg.vape.config.ClientSettings;
import gg.vape.mapping.MappedClasses;
import gg.vape.module.Category;
import gg.vape.module.Mod;
import gg.vape.module.combat.aimassist.AimAssistRotationSubModule;
import gg.vape.module.combat.aimassist.AimAssistTargetingSubModule;
import gg.vape.module.control.SharedModuleControlClaims;
import gg.vape.unmap.ItemLimitData;
import gg.vape.unmap.ModeOption;
import gg.vape.unmap.ModeSelection;
import gg.vape.utils.EntityAngleComparator;
import gg.vape.utils.EntityArmorValueComparator;
import gg.vape.utils.EntityDistanceComparator;
import gg.vape.utils.EntityEquipmentValueComparator;
import gg.vape.utils.EntityHealthComparator;
import gg.vape.utils.RayTraceUtil;
import gg.vape.utils.RotationUtil;
import gg.vape.value.BooleanValue;
import gg.vape.value.EntityTargetFilterValue;
import gg.vape.value.LimitValue;
import gg.vape.value.ModeValue;
import gg.vape.value.NumberValue;
import gg.vape.wrapper.impl.Entity;
import gg.vape.wrapper.impl.EntityLivingBase;
import gg.vape.wrapper.impl.EntityPlayerSP;
import gg.vape.wrapper.impl.ItemStack;
import gg.vape.wrapper.impl.Minecraft;
import gg.vape.wrapper.impl.PlayerControllerMP;
import gg.vape.wrapper.impl.RayTraceResult;
import gg.vape.wrapper.impl.RayTraceResult_type;
import gg.vape.wrapper.impl.WorldClient;
import java.util.ArrayList;
import java.util.Arrays;
import org.jetbrains.annotations.Nullable;

public class AimAssist
extends Mod {
    private final BooleanValue strafeIncrease;
    public ModeValue targetArea;
    protected final ModeValue mode;
    public final ModeOption closestAreaMode;
    public final ModeOption centerMode;
    private final AimAssistTargetingSubModule adaptiveTargeting;
    public final ModeOption yawMode;
    public final ModeOption threatMode;
    private final NumberValue horizontalSpeed;
    private final AimAssistRotationSubModule simpleRotation = new AimAssistRotationSubModule(this, "Simple");
    private final LimitValue allowedItems;
    private final NumberValue maxAngle;
    private final BooleanValue limitToItems;
    public ModeValue targetMode;
    private final LimitValue blockBreakItems;
    private final BooleanValue aimVertically;
    public final ModeOption healthMode;
    private final BooleanValue breakBlocksWhitelist;
    private final BooleanValue checkBlockBreak;
    private final ModeOption distanceMode;
    private final EntityTargetFilterValue targetFilter;
    private final NumberValue verticalSpeed;
    private final BooleanValue requireMouseDown;
    public final ModeOption armorMode;
    private final NumberValue distance;

    public AimAssist() {
        super("AimAssist", -327674, Category.COMBAT, "Smoothly aims to closest valid target");
        this.adaptiveTargeting = new AimAssistTargetingSubModule(this, "Adaptive");
        this.mode = ModeValue.create((Object)this, "Mode", "Simple - Lightweight smooth aiming\nAdaptive - Advanced tracking with adaptive behavior", (ModeSelection)this.simpleRotation.getSelectionValue(), this.simpleRotation.getSelectionValue(), this.adaptiveTargeting.getSelectionValue());
        this.targetFilter = EntityTargetFilterValue.createForModule(this);
        this.requireMouseDown = BooleanValue.create(this, "Require mouse down", true, "Only aim while mouse is down");
        this.aimVertically = BooleanValue.create(this, "Aim vertically", false, "Aims up and down as well");
        this.strafeIncrease = BooleanValue.create(this, "Strafe increase", false, "Increase speed while strafing away from target");
        this.checkBlockBreak = BooleanValue.create(this, "Check block break", false, "Prevents from aiming while breaking blocks");
        this.breakBlocksWhitelist = BooleanValue.create(this, "Break blocks whitelist", false);
        this.blockBreakItems = LimitValue.create(this, "aimassist-blockbreak-items", "Items", LimitValue.ALLOW_LIST_COLOR, Arrays.asList(new ItemLimitData("pickaxes"), new ItemLimitData("shovels")));
        this.limitToItems = BooleanValue.create(this, "Limit to items", false, "AimAssist functions only while holding selected items");
        this.allowedItems = LimitValue.create(this, "aimassist-alloweditems", "Allowed Items", LimitValue.ALLOW_LIST_COLOR, new ItemLimitData("swords"));
        this.verticalSpeed = NumberValue.create(this, "Vertical speed", "#.#", "", 1.0, 5.0, 10.0);
        this.horizontalSpeed = NumberValue.create(this, "Horizontal speed", "#.#", "", 1.0, 5.0, 10.0);
        this.maxAngle = NumberValue.create(this, "Max angle", "#", "", 1.0, 180.0, 360.0, 1.0, "Maximum allowed angle to still aim at target");
        this.distance = NumberValue.create(this, "Distance", "#.#", "", 1.0, 5.0, 8.0, 0.1, "Maximum distance allowed to still aim at target");
        this.distanceMode = new ModeOption("Distance");
        this.yawMode = new ModeOption("Yaw");
        this.armorMode = new ModeOption("Armor");
        this.threatMode = new ModeOption("Threat");
        this.healthMode = new ModeOption("Health");
        this.targetMode = ModeValue.create((Object)this, "Target mode", "How Aimassist should prioritize targets\nArmor/Threat will default to Distance for non player targets", (ModeSelection)this.yawMode, this.yawMode, this.distanceMode, this.armorMode, this.threatMode, this.healthMode);
        this.centerMode = new ModeOption("Center");
        this.closestAreaMode = new ModeOption("Closest");
        this.targetArea = ModeValue.create((Object)this, "Target area", "Where Aimassist will aim towards\nCenter: Center of entity\nClosest: Closest position on entity hitbox", (ModeSelection)this.centerMode, this.centerMode, this.closestAreaMode);
        this.aimVertically.addDependentValues(this.verticalSpeed);
        this.limitToItems.addDependentValues(this.allowedItems);
        this.limitToItems.setCompactListValue(this.allowedItems);
        this.breakBlocksWhitelist.setCompactListValue(this.blockBreakItems);
        this.breakBlocksWhitelist.addDependentValues(this.blockBreakItems);
        this.checkBlockBreak.addDependentValues(this.breakBlocksWhitelist);
        this.addValue(this.mode, this.targetFilter, this.requireMouseDown, this.strafeIncrease, this.checkBlockBreak, this.breakBlocksWhitelist, this.blockBreakItems, this.aimVertically, this.verticalSpeed, this.horizontalSpeed, this.maxAngle, this.distance, this.limitToItems, this.allowedItems, this.targetArea, this.targetMode);
        this.horizontalSpeed.setMaximumFractionDigits(0);
    }


    public boolean canAim() { return false; }

    public EntityLivingBase findBestTarget() { return null; }

    public BooleanValue getAimVertically() { return null; }

    public EntityLivingBase getCurrentTarget() { return null; }

    public NumberValue getDistance() { return null; }

    public NumberValue getHorizontalSpeed() { return null; }

    public BooleanValue getRequireMouseDown() { return null; }

    public BooleanValue getStrafeIncrease() { return null; }

    public NumberValue getVerticalSpeed() { return null; }

    public boolean isValidTarget(EntityLivingBase target) { return false; }
}

