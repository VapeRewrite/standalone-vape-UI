package gg.vape.module.utility;

import gg.vape.event.EventHandler;
import gg.vape.input.KeyBindingHelper;
import gg.vape.inventory.InventoryClick;
import gg.vape.mapping.MappedClasses;
import gg.vape.module.Category;
import gg.vape.module.Mod;
import gg.vape.module.utility.inventory.ItemStackActionPredicate;
import gg.vape.module.utility.mlg.MLGBlockWrapper;
import gg.vape.module.utility.mlg.MLGImpactState;
import gg.vape.utils.BlockUtil;
import gg.vape.utils.TimerUtil;
import gg.vape.value.BooleanValue;
import gg.vape.value.RandomValue;
import gg.vape.wrapper.impl.AxisAlignedBB;
import gg.vape.wrapper.impl.Block;
import gg.vape.wrapper.impl.BlockPos;
import gg.vape.wrapper.impl.BlockStateWorldBridge;
import gg.vape.wrapper.impl.Entity;
import gg.vape.wrapper.impl.EntityPlayerMacroBridge;
import gg.vape.wrapper.impl.EntityPlayerSP;
import gg.vape.wrapper.impl.ForgeVersion;
import gg.vape.wrapper.impl.GuiContainer;
import gg.vape.wrapper.impl.InventoryPlayer;
import gg.vape.wrapper.impl.ItemStack;
import gg.vape.wrapper.impl.KeyBinding;
import gg.vape.wrapper.impl.Material;
import gg.vape.wrapper.impl.Minecraft;
import gg.vape.wrapper.impl.Packet;
import gg.vape.wrapper.impl.SPacketEntityVelocity;
import gg.vape.wrapper.impl.Slot;
import gg.vape.wrapper.impl.World;
import gg.vape.wrapper.impl.WorldClient;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import org.jetbrains.annotations.Nullable;

public class AutoFish
extends Mod {
    private final BooleanValue refillRods;
    private final BooleanValue recastGround;
    private final RandomValue clickDelay = RandomValue.createWithDescription(this, "Click delay", "#", "ms", 50.0, 75.0, 125.0, 200.0, 5.0, "How long to wait between clicks in the inventory");
    private final BooleanValue recastCaught;

    public AutoFish() {
        super("AutoFish", 12452021, Category.WORLD, "Automatically fishes for you.");
        this.recastCaught = BooleanValue.create(this, "Recast caught", false, "Automatically recasts if the hook catches onto an entity");
        this.recastGround = BooleanValue.create(this, "Recast ground", false, "Automatically recasts if the hook hits the ground");
        this.refillRods = BooleanValue.create(this, "Refill rods", true, "Automatically replaces broken rods with rods from your inventory.");
        this.refillRods.addDependentValues(this.clickDelay);
        this.addValue(this.recastGround, this.recastCaught, this.refillRods, this.clickDelay);
    }
}
