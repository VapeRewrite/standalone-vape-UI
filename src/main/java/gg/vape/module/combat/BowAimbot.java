package gg.vape.module.combat;

import gg.vape.Vape;
import gg.vape.event.EventHandler;
import gg.vape.input.InputEventDispatcher;
import gg.vape.input.KeyBindingInputState;
import gg.vape.input.MouseButtonInputLock;
import gg.vape.input.MovementInputLock;
import gg.vape.mapping.MappedClasses;
import gg.vape.module.Category;
import gg.vape.module.Mod;
import gg.vape.module.blatant.InvWalk;
import gg.vape.module.control.SharedModuleControlClaims;
import gg.vape.rotation.AdaptiveRotationController;
import gg.vape.rotation.FixedRotationController;
import gg.vape.rotation.RotationControlClaim;
import gg.vape.rotation.RotationManager;
import gg.vape.utils.MathUtil;
import gg.vape.utils.RotationUtil;
import gg.vape.utils.Vec3d;
import gg.vape.value.BooleanValue;
import gg.vape.value.NumberValue;
import gg.vape.wrapper.impl.AxisAlignedBB;
import gg.vape.wrapper.impl.Entity;
import gg.vape.wrapper.impl.EntityArrow;
import gg.vape.wrapper.impl.EntityArrowBridge;
import gg.vape.wrapper.impl.EntityPlayer;
import gg.vape.wrapper.impl.EntityPlayerSP;
import gg.vape.wrapper.impl.ForgeVersion;
import gg.vape.wrapper.impl.GameSettings;
import gg.vape.wrapper.impl.KeyBinding;
import gg.vape.wrapper.impl.Minecraft;
import gg.vape.wrapper.impl.RayTraceResult;
import gg.vape.wrapper.impl.RayTraceResult_type;
import gg.vape.wrapper.impl.Vec3;
import gg.vape.wrapper.impl.World;
import gg.vape.wrapper.impl.WorldClient;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class BowAimbot
extends Mod {
    private final NumberValue angleLimit = NumberValue.create((Object)this, "Angle limit", "#", "", 1.0, 45.0, 180.0, 5.0);
    public BooleanValue stopMovement;
    public final NumberValue aimSpeed = NumberValue.create((Object)this, "Aim speed", "#.#", "", 1.0, 9.0, 10.0, 0.1);
    private final BooleanValue silentAim;
    private static final long MODULE_ID = -321105662139610036L;
    public BooleanValue moveOnFinish;

    public BowAimbot() {
        super("AntiFireball", (int)MODULE_ID, Category.UTILITY, "Aims and swings at a fireball to reflect it.\nBy default will only attack fireballs heading towards you.");
        this.stopMovement = BooleanValue.create(this, "Stop movement", false, "Forces you to stand when attacking fireball");
        this.moveOnFinish = BooleanValue.create(this, "Move on finish", false, "Will repress your movement keys after attacking");
        this.silentAim = BooleanValue.create(this, "Silent aim", false, "Uses Silent Aim system");
        this.stopMovement.addDependentValues(this.moveOnFinish);
        this.addValue(this.angleLimit, this.aimSpeed, this.stopMovement, this.moveOnFinish, this.silentAim);
    }
}
