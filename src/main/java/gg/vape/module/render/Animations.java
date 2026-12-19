package gg.vape.module.render;

import gg.vape.module.Category;
import gg.vape.module.Mod;
import gg.vape.module.render.animations.AnimationsBlockingState;
import gg.vape.module.render.animations.AnimationsMode;
import gg.vape.module.render.animations.DamageResponsiveAnimationsMode;
import gg.vape.module.render.animations.LegacyBlockingPacketBufferedAnimationsMode;
import gg.vape.module.render.animations.SwordUseMouseGuardAnimationsMode;
import gg.vape.utils.ItemStackScoreUtil;
import gg.vape.utils.RotationUtil;
import gg.vape.value.BooleanValue;
import gg.vape.value.ModeValue;
import gg.vape.value.NumberValue;
import gg.vape.value.SubModuleValue;
import gg.vape.wrapper.impl.EntityLivingBase;
import gg.vape.wrapper.impl.Minecraft;

public class Animations
extends Mod {
    private static final long MODULE_COLOR = -1033271949203766542L;
    private final ModeValue mode;
    private final SubModuleValue<DamageResponsiveAnimationsMode> predictiveMode;
    private final SubModuleValue<AnimationsBlockingState> manualMode = new AnimationsBlockingState(this, "Manual").getSelectionValue();
    private final SubModuleValue<LegacyBlockingPacketBufferedAnimationsMode> lagMode;
    public final BooleanValue requireMouseDown;
    public final BooleanValue ignoreManualBlock;
    public final NumberValue targetDistance;
    private final SubModuleValue<AnimationsMode> automaticMode;
    public final NumberValue targetAngle;

    public Animations() {
        super("BlockHit", (int)MODULE_COLOR, Category.COMBAT, "Automatically blockhit");
        this.predictiveMode = new DamageResponsiveAnimationsMode(this, "Predict").getSelectionValue();
        this.automaticMode = new SwordUseMouseGuardAnimationsMode(this, "Auto").getSelectionValue();
        this.lagMode = new LegacyBlockingPacketBufferedAnimationsMode(this, "Lag").getSelectionValue();
        this.requireMouseDown = BooleanValue.create(this, "Require mouse down", true, "Require block to be pressed to blockhit");
        this.ignoreManualBlock = BooleanValue.create(this, "Ignore manual block", true, "Prevents manually blocking, useful for holding right click to activate");
        this.targetAngle = NumberValue.createWithDescription(this, "Angle", "#", "", 0.0, 90.0, 360.0, "Max target angle to blockhit");
        this.targetDistance = NumberValue.createWithDescription(this, "Distance", "#.#", "", 0.0, 5.0, 6.0, "Max target distance to blockhit");
        this.mode = ModeValue.create((Object)this, "Mode", this.manualMode, this.manualMode, this.predictiveMode, this.automaticMode, this.lagMode);
        this.mode.setDescription("Manual: Blockhit based on your CPS\nPredict: Predicts when a player can hit you and blocks ahead of time\nAuto: Legacy auto mode from AutoClicker\nLag: Lags you after blocking to maximize server side block time\n");
        this.requireMouseDown.addDependentValues(this.ignoreManualBlock);
        this.mode.addModeDependentValues(this.lagMode, this.ignoreManualBlock);
        this.mode.addModeDependentValues(this.lagMode, this.targetAngle);
        this.mode.addModeDependentValues(this.lagMode, this.targetDistance);
        this.addValue(this.mode, this.requireMouseDown, this.ignoreManualBlock, this.targetAngle, this.targetDistance);
    }

    public AnimationsMode getActiveMode() { return null; }

    public boolean isHoldingSword() { return false; }

    public boolean requiresMouseDown() { return false; }

    public boolean shouldBlock() { return false; }
}

