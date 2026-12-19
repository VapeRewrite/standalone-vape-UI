package gg.vape.module.render.hud;

import gg.vape.unmap.ModeOption;
import gg.vape.value.BooleanValue;
import gg.vape.value.ModeValue;
import gg.vape.value.NumberValue;
import gg.vape.Vape;
import gg.vape.event.EventHandler;
import gg.vape.event.EventPriority;
import gg.vape.event.impl.EventScoreboardScores;
import gg.vape.event.impl.EventPostEntityRendererMouseUpdate;
import gg.vape.event.impl.EventPostRenderTick;
import gg.vape.event.impl.EventPostRenderWorldPass;
import gg.vape.event.impl.EventPostTick;
import gg.vape.event.impl.EventPreEntityRendererMouseUpdate;
import gg.vape.event.impl.EventPreRenderTick;
import gg.vape.event.impl.EventPreRenderWorldPass;
import gg.vape.event.impl.EventRenderPlayerPost;
import gg.vape.event.impl.EventRenderPlayerPre;
import gg.vape.event.impl.EventTickBase;
import gg.vape.module.control.SharedModuleControlClaims;
import gg.vape.rotation.RotationManager;
import gg.vape.unmap.ModeSelection;
import gg.vape.utils.MathUtil;
import gg.vape.wrapper.impl.EntityLivingBase;
import gg.vape.wrapper.impl.EntityPlayerSP;
import gg.vape.wrapper.impl.ForgeVersion;
import gg.vape.wrapper.impl.Minecraft;

public class FreeLookHudModule
extends HudModule {
    private final ModeOption holdMode = new ModeOption("Hold");
    private final ModeOption forwardMode;
    private final ModeOption thirdPersonMode;
    private final NumberValue sensitivity;
    private final ModeOption toggleMode = new ModeOption("Toggle");
    private final BooleanValue customSensitivity;
    private final ModeOption firstPersonMode;
    public final ModeValue startingPositionMode;
    public final ModeValue activationMode = ModeValue.create((Object)this, "Activate Freelook", this.holdMode, this.holdMode, this.toggleMode);
    public final ModeValue perspectiveMode;
    private final ModeOption backwardMode;

    public FreeLookHudModule() {
        super("Freelook", HudModuleGroup.GAME, "freelook2");
        this.customSensitivity = BooleanValue.create(this, "Use Custom Sensitivity", false, "Enable to set a separate sensitivity from Minecraft using a slider");
        this.sensitivity = NumberValue.create(this, "Sensitivity", "#.#", "", 0.001, 0.5, 1.0);
        this.thirdPersonMode = new ModeOption("3rd Person");
        this.firstPersonMode = new ModeOption("1st Person");
        this.perspectiveMode = ModeValue.create((Object)this, "Perspective", this.thirdPersonMode, this.thirdPersonMode, this.firstPersonMode);
        this.forwardMode = new ModeOption("Forward");
        this.backwardMode = new ModeOption("Backward");
        this.startingPositionMode = ModeValue.create((Object)this, "Starting Position", this.forwardMode, this.forwardMode, this.backwardMode);
        this.setSuffix("Freely rotates your perspective");
        this.setShowKeybindSetting(true);
        this.addValue(this.activationMode, this.startingPositionMode, this.customSensitivity, this.sensitivity);
        this.customSensitivity.addDependentValues(this.sensitivity);
    }

    public static float getSavedPitch() { return 0.0f; }

    public static float getSavedYaw() { return 0.0f; }

    public static boolean isActive() { return false; }
}
