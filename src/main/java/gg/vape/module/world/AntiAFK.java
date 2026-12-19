package gg.vape.module.world;

import gg.vape.module.Category;
import gg.vape.module.Mod;
import gg.vape.value.BooleanValue;
import gg.vape.value.NumberValue;
import gg.vape.value.RandomValue;

public class AntiAFK
extends Mod {
    private final NumberValue frequency;
    private static final long MODULE_ID = -1750558580268514572L;
    private final NumberValue maxPitchChange;
    private final RandomValue startDelay;
    private final BooleanValue keepClose;
    private final BooleanValue silentAim;
    private final BooleanValue rotationEnabled;
    private final NumberValue maxYawChange;

    public AntiAFK() {
        super("Anti-AFK", (int)MODULE_ID, Category.WORLD);
        this.startDelay = RandomValue.createWithDescription(this, "Start delay", "##", "sec", 10.0, 30.0, 40.0, 200.0, 1.0, "How long to wait after moving to start");
        this.frequency = NumberValue.createWithDescription(this, "Frequency", "#.#", "", 0.1, 0.2, 20.0, "How often you should move");
        this.rotationEnabled = BooleanValue.create(this, "Rotation", true, "Moves your camera around");
        this.silentAim = BooleanValue.create(this, "Silent aim", false, "Uses Silent Aim system");
        this.keepClose = BooleanValue.create(this, "Keep close", false, "Keeps your position and rotation close to the original");
        this.maxYawChange = NumberValue.create(this, "Max yaw change", "#", "\u00b0", 1.0, 10.0, 180.0, 1.0, "Max you will turn left and right");
        this.maxPitchChange = NumberValue.create(this, "Max pitch change", "#", "\u00b0", 1.0, 5.0, 90.0, 1.0, "Max you will tilt up and down");
        this.rotationEnabled.addDependentValues(this.silentAim, this.maxYawChange, this.maxPitchChange);
        this.addValue(this.startDelay, this.frequency, this.keepClose, this.rotationEnabled, this.silentAim, this.maxYawChange, this.maxPitchChange);
    }
}
