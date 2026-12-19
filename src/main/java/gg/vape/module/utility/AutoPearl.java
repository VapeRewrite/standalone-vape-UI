package gg.vape.module.utility;

import gg.vape.event.EventHandler;
import gg.vape.input.KeyBindingHelper;
import gg.vape.mapping.MappedClasses;
import gg.vape.module.Category;
import gg.vape.module.Mod;
import gg.vape.module.control.SharedModuleControlClaims;
import gg.vape.module.utility.autopearl.AutoPearlAimLock;
import gg.vape.module.utility.autopearl.AutoPearlPointRotationController;
import gg.vape.module.utility.autopearl.AutoPearlRotationController;
import gg.vape.module.utility.autopearl.AutoPearlState;
import gg.vape.module.utility.autopearl.AutoPearlTrackedPearl;
import gg.vape.rotation.AdaptiveRotationController;
import gg.vape.rotation.FixedRotationController;
import gg.vape.rotation.RotationControlClaim;
import gg.vape.rotation.RotationManager;
import gg.vape.unmap.ItemLimitData;
import gg.vape.unmap.ModeOption;
import gg.vape.unmap.ModeSelection;
import gg.vape.utils.MathUtil;
import gg.vape.utils.ProjectilePitchUtil;
import gg.vape.utils.TimerUtil;
import gg.vape.value.BooleanValue;
import gg.vape.value.LimitValue;
import gg.vape.value.ModeValue;
import gg.vape.value.NumberValue;
import gg.vape.wrapper.impl.Container;
import gg.vape.wrapper.impl.Entity;
import gg.vape.wrapper.impl.EntityEnderPearl;
import gg.vape.wrapper.impl.EntityPlayer;
import gg.vape.wrapper.impl.EntityPlayerSP;
import gg.vape.wrapper.impl.InventoryPlayer;
import gg.vape.wrapper.impl.Item;
import gg.vape.wrapper.impl.ItemStack;
import gg.vape.wrapper.impl.KeyBinding;
import gg.vape.wrapper.impl.Minecraft;
import gg.vape.wrapper.impl.Slot;
import gg.vape.wrapper.impl.Vec3;
import gg.vape.wrapper.impl.WorldClient;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class AutoPearl
extends Mod {
    private final BooleanValue verticalCheckValue;
    private final ModeValue modeValue;
    private final BooleanValue limitToItemsValue;
    private static final long MODULE_ID = -5394869744341811456L;
    private final ModeOption aggroMode = new ModeOption("Aggro");
    private final NumberValue cooldownValue;
    private final NumberValue aimSpeedValue = NumberValue.create(this, "Aim speed", "#.#", "", 0.1, 5.0, 15.0, 0.5, "How quickly your aim moves towards the pearl");
    private final BooleanValue silentAimValue;
    private final ModeOption onBindMode;
    private final NumberValue minHealthValue;
    private final LimitValue allowedItemsValue = LimitValue.create(this, "autopearl-alloweditems", "Allowed items", LimitValue.ALLOW_LIST_COLOR, new ItemLimitData("swords"), new ItemLimitData("ender pearl"), new ItemLimitData("hand"));
    private final NumberValue distanceLimitValue;
    private final NumberValue angleLimitValue;

    public AutoPearl() {
        super("AutoPearl", (int)MODULE_ID, Category.UTILITY, "Aims and throws a pearl at an enemies pearl trajectory.");
        this.cooldownValue = NumberValue.createWithDescription(this, "Pearl cooldown", "#.#", "sec", 0.0, 1.0, 15.0, "Minimum delay between pearl throws");
        this.distanceLimitValue = NumberValue.create(this, "Distance limit", "#.#", "m", 0.0, 6.0, 10.0, 0.1, "The minimum distance a pearl needs to land away from you\nin order to pearl towards it.");
        this.angleLimitValue = NumberValue.create(this, "Angle limit", "#", "", 30.0, 180.0, 360.0, 5.0, "Maximum angle from your crosshair a pearl can be\nin order to be chased");
        this.limitToItemsValue = BooleanValue.create(this, "Limit to items", true, "AutoPearl only functions while holding selected items");
        this.minHealthValue = NumberValue.create(this, "Min health", "#", "HP", 1.0, 5.0, 20.0, 1.0, "Minimum amount of health you must have\nin order to throw a pearl");
        this.onBindMode = new ModeOption("On bind");
        this.modeValue = ModeValue.create((Object)this, "Mode", "On bind - searches for thrown pearls and throws upon pressing bind\nAggro - Throws pearl as soon as enemy throws theirs", (ModeSelection)this.onBindMode, this.onBindMode, this.aggroMode);
        this.silentAimValue = BooleanValue.create(this, "Silent aim", false, "Uses Silent Aim system");
        this.verticalCheckValue = BooleanValue.create(this, "Vertical check", false, "Doesn't attempt to chase pearls that are landing a certain amount above your current Y position.");
        this.limitToItemsValue.addDependentValues(this.allowedItemsValue);
        this.limitToItemsValue.setCompactListValue(this.allowedItemsValue);
        this.addValue(this.modeValue, this.aimSpeedValue, this.angleLimitValue, this.minHealthValue, this.distanceLimitValue, this.verticalCheckValue, this.cooldownValue, this.silentAimValue, this.limitToItemsValue, this.allowedItemsValue);
    }
}
