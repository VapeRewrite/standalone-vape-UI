package gg.vape.module.utility;

import gg.vape.Vape;
import gg.vape.event.EventHandler;
import gg.vape.inventory.InventoryClick;
import gg.vape.mapping.ItemMappingEntry;
import gg.vape.module.Category;
import gg.vape.module.Mod;
import gg.vape.module.blatant.Fly;
import gg.vape.module.blatant.blockin.BlockInHotbarSlotHelper;
import gg.vape.module.blatant.blockin.BlockPlacementGraph;
import gg.vape.module.blatant.blockin.BlockPlacementUtility;
import gg.vape.module.blatant.blockin.HotbarSlotResolution;
import gg.vape.module.blatant.blockin.HotbarSlotResolutionWithValue;
import gg.vape.module.control.FallRescuePriorityManager;
import gg.vape.module.control.SharedModuleControlClaims;
import gg.vape.module.utility.inventory.ItemStackActionPredicate;
import gg.vape.module.utility.mlg.MLGPlacementController;
import gg.vape.rotation.AdaptiveRotationController;
import gg.vape.rotation.FixedRotationController;
import gg.vape.rotation.RotationManager;
import gg.vape.unmap.ItemLimitData;
import gg.vape.utils.BlockUtil;
import gg.vape.utils.TimerUtil;
import gg.vape.utils.datas.BlockCoordinate;
import gg.vape.value.BooleanValue;
import gg.vape.value.LimitValue;
import gg.vape.value.NumberValue;
import gg.vape.value.RandomValue;
import gg.vape.wrapper.impl.Block;
import gg.vape.wrapper.impl.BlockPos;
import gg.vape.wrapper.impl.BlockState;
import gg.vape.wrapper.impl.EntityPlayerSP;
import gg.vape.wrapper.impl.ForgeVersion;
import gg.vape.wrapper.impl.Minecraft;
import gg.vape.wrapper.impl.ModelPlayer;
import gg.vape.wrapper.impl.Slot;
import gg.vape.wrapper.impl.World;
import java.util.Arrays;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import gg.vape.event.impl.EventPreTick;

public class MLG
extends Mod {
    private final BooleanValue onLethalFall;
    public final NumberValue aimSpeed;
    public final BooleanValue checkInventory;
    private final BooleanValue onXDamage = BooleanValue.create(this, "On at least X damage", false, "Activate MLG when the fall will do at least X health");
    public final LimitValue nonRemovableItems;
    private final RandomValue clickDelayValue;
    private final NumberValue healthValue;
    public final BooleanValue useCobwebs;
    private static final long MAGIC_ID = 7584752828418109695L;
    private final BooleanValue pickUpWater;
    public final BooleanValue useBuckets;
    public final BooleanValue silentAim;


    public MLG() {
        super("MLG", (int)MAGIC_ID, Category.WORLD, "Automatically places water under you when you fall");
        this.onLethalFall = BooleanValue.create(this, "On lethal fall", true, "Activate MLG when the fall would deal enough damage to kill you");
        this.aimSpeed = NumberValue.create(this, "Aim speed", "#.#", "", 5.0, 5.0, 15.0, 0.5, "How quickly MLG will change your look angles");
        this.pickUpWater = BooleanValue.create(this, "Pick up water", false, "Pick up placed water back into the bucket");
        this.clickDelayValue = RandomValue.createWithDescription(this, "Click Delay", "#", "ms", 50.0, 75.0, 125.0, 200.0, 5.0, "Delay used between inv clicks");
        this.silentAim = BooleanValue.create(this, "Silent aim", false, "Uses Silent Aim system");
        this.useBuckets = BooleanValue.create(this, "Use buckets", true, "Allow use of water buckets to save from fall damage");
        this.useCobwebs = BooleanValue.create(this, "Use cobwebs", true, "Allow use of cobwebs to save from fall damage");
        this.checkInventory = BooleanValue.create(this, "Check inventory", true, "Retrieves MLG Item to use from Inventory if not in Hotbar");
        this.nonRemovableItems = LimitValue.create(this, "mlg-whitelisteditems", "Non-removable Items", LimitValue.ALLOW_LIST_COLOR, Arrays.asList(new ItemLimitData("Water Bucket"), new ItemLimitData("Bucket"), new ItemLimitData("Cobweb")));
        this.healthValue = NumberValue.create(this, "Health", "#", "", 1.0, 5.0, 20.0, 1.0, "Min amount of fall damage for activation");
        this.useBuckets.addDependentValues(this.pickUpWater);
        this.onXDamage.addDependentValues(this.healthValue);
        this.checkInventory.addDependentValues(this.clickDelayValue);
        this.addValue(this.useBuckets, this.pickUpWater, this.useCobwebs, this.checkInventory, this.clickDelayValue, this.silentAim, this.aimSpeed, this.onLethalFall, this.onXDamage, this.healthValue);
    }

    public Queue<InventoryClick> clickQueue;

    public TimerUtil inventoryClickTimer;

    public FixedRotationController pickupRotation;

    public MLGPlacementController placementController;

    public FixedRotationController placementRotation;

    public TimerUtil placementTimer;

    public HotbarSlotResolution closeInventory() { return null; }

    public boolean isInventoryClickReady() { return false; }

    public HotbarSlotResolution openInventory() { return null; }
}
