package gg.vape.module.render;

import gg.vape.config.ClientSettings;
import gg.vape.event.EventBus;
import gg.vape.input.KeyboardInput;
import gg.vape.mapping.MappedClasses;
import gg.vape.module.Category;
import gg.vape.module.Mod;
import gg.vape.module.control.SharedModuleControlClaims;
import gg.vape.module.render.freecam.FreecamController;
import gg.vape.module.render.freecam.FreecamLegacyController;
import gg.vape.module.render.freecam.FreecamModernController;
import gg.vape.rotation.RotationControlClaim;
import gg.vape.rotation.RotationManager;
import gg.vape.utils.PlayerSimulationUtil;
import gg.vape.value.BooleanValue;
import gg.vape.value.NumberValue;
import gg.vape.wrapper.impl.EntityOtherPlayerMP;
import gg.vape.wrapper.impl.EntityPlayerSP;
import gg.vape.wrapper.impl.ForgeVersion;
import gg.vape.wrapper.impl.Minecraft;
import gg.vape.wrapper.impl.NetworkManager;
import gg.vape.wrapper.impl.Packet;
import gg.vape.wrapper.impl.UseEntityPacketBridge;
import java.util.function.Predicate;

public class Freecam
extends Mod {
    public final BooleanValue moveFakePlayer;
    public final BooleanValue allowInteracting;
    private static final long MODULE_ID = -3715766461932661926L;
    public final BooleanValue spawnFakePlayer;
    public final NumberValue verticalSpeed;
    public final NumberValue horizontalSpeed;

    public Freecam() {
        super("Freecam", (int)MODULE_ID, Category.WORLD, "Lets you fly and clip through walls freely\nwithout moving your player server-sided.");
        this.allowInteracting = BooleanValue.create(this, "Allow Interacting", true, "Allows you to interact with blocks and entities while in freecam.");
        this.horizontalSpeed = NumberValue.create(this, "Speed", "#.#", "", 1.0, 3.0, 5.0, 0.1, "Horizontal speed multiplier");
        this.moveFakePlayer = BooleanValue.create(this, "Move Fake", false, "Move your fake entity with your arrow keys.");
        this.spawnFakePlayer = BooleanValue.create(this, "Spawn Fake", true, "Spawns an entity on where your player is server-sided.\nUsing this will allow for simulated physics.");
        this.verticalSpeed = NumberValue.create(this, "Vertical Speed", "#.#", "", 1.0, 3.0, 5.0, 0.1, "Vertical speed multiplier");
        this.spawnFakePlayer.addDependentValues(this.moveFakePlayer);
        this.addValue(this.horizontalSpeed, this.verticalSpeed);
        this.addValue(this.spawnFakePlayer, this.moveFakePlayer);
    }


    public Object bypassPacket;

    public boolean disableRequested;

    public int fakeEntityId;

    public EntityOtherPlayerMP fakePlayer;

    public boolean initializationPending;

    public float lastReportedPitch;

    public double lastReportedX;

    public double lastReportedY;

    public float lastReportedYaw;

    public double lastReportedZ;

    public NetworkManager networkManager;

    public int positionUpdateTicks;

    public RotationControlClaim rotationClaim;

    public void completeDisable() {}

    public void removeFakePlayer() {}

    public boolean shouldCancelPacket(Packet packet) { return false; }

    public void spawnLegacyFakePlayer() {}

    public void updateLegacyFakePlayerMovement() {}
}
