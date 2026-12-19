package gg.vape.module.utility;

import gg.vape.config.ClientSettings;
import gg.vape.event.EventHandler;
import gg.vape.module.Category;
import gg.vape.module.Mod;
import gg.vape.rotation.RotationManager;
import gg.vape.utils.ItemStackScoreUtil;
import gg.vape.utils.TimerUtil;
import gg.vape.value.BooleanValue;
import gg.vape.value.NumberValue;
import gg.vape.wrapper.impl.InventoryPlayer;
import gg.vape.wrapper.impl.Item;
import gg.vape.wrapper.impl.ItemStack;
import gg.vape.wrapper.impl.Minecraft;
import gg.vape.wrapper.impl.RayTraceResult;

public class AutoTool
extends Mod {
    private final BooleanValue instantSwap;
    private final BooleanValue swapBack;
    private static final long MAGIC_ID = -983995720679623614L;
    private final BooleanValue swapWeapon = BooleanValue.create(this, "Swap weapon", true, "Swaps to the strongest weapon on your hotbar");
    private final NumberValue swapBackDelay;
    private final BooleanValue requireMouseDown;
    private final NumberValue swapToDelay;
    private final BooleanValue onlyWhileSneaking;

    public AutoTool() {
        super("AutoTool", (int)MAGIC_ID, Category.WORLD, "Automatically swaps your hand to the appropriate tool");
        this.instantSwap = BooleanValue.create(this, "Instant swap", true, "Swaps to weapon without swap delay");
        this.swapToDelay = NumberValue.create(this, "Swap to delay", "#", "ms", 0.0, 50.0, 500.0, 50.0, "How long to wait before swapping to tool");
        this.swapBack = BooleanValue.create(this, "Swap back", false, "Swaps back to your original item when not hovering over blocks");
        this.swapBackDelay = NumberValue.create(this, "Swap back delay", "#", "ms", 50.0, 350.0, 1000.0, 50.0, "How long to wait before swapping back");
        this.requireMouseDown = BooleanValue.create(this, "Require mouse down", true, "Only swaps tools while holding left click");
        this.onlyWhileSneaking = BooleanValue.create(this, "Only while sneaking", false, "Only swaps tools while sneaking");
        this.swapWeapon.addDependentValues(this.instantSwap);
        this.swapBack.addDependentValues(this.swapBackDelay);
        this.addValue(this.swapToDelay, this.swapWeapon, this.instantSwap, this.swapBack, this.swapBackDelay, this.requireMouseDown, this.onlyWhileSneaking);
    }

}
