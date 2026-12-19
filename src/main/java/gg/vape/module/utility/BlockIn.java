package gg.vape.module.utility;

import gg.vape.Vape;
import gg.vape.config.ClientSettings;
import gg.vape.event.EventHandler;
import gg.vape.input.MovementInputLock;
import gg.vape.mapping.MappedClasses;
import gg.vape.module.Category;
import gg.vape.module.Mod;
import gg.vape.module.blatant.blockin.BlockPlacementPathSegmentState;
import gg.vape.module.control.SharedModuleControlClaims;
import gg.vape.module.utility.clutch.BlockPathSearchStrategy;
import gg.vape.module.utility.clutch.BlockPlacementNode;
import gg.vape.module.utility.clutch.ClutchBlockPlacementPathSearchStrategy;
import gg.vape.module.utility.clutch.ClutchPlacementPathUtils;
import gg.vape.module.utility.clutch.ClutchSolidBlockPathSearchStrategy;
import gg.vape.module.utility.clutch.PlacementTarget;
import gg.vape.movement.PlayerMovementTaskManager;
import gg.vape.movement.TargetPositionMovementTask;
import gg.vape.notification.NotificationType;
import gg.vape.rotation.AdaptiveRotationController;
import gg.vape.rotation.FixedRotationController;
import gg.vape.rotation.PointRotationController;
import gg.vape.rotation.RotationControlClaim;
import gg.vape.rotation.RotationManager;
import gg.vape.unmap.ItemLimitData;
import gg.vape.unmap.ModeOption;
import gg.vape.unmap.ModeSelection;
import gg.vape.utils.BlockUtil;
import gg.vape.utils.MathUtil;
import gg.vape.utils.TimerUtil;
import gg.vape.utils.datas.BlockCoordinate;
import gg.vape.utils.datas.BlockData;
import gg.vape.utils.datas.DirectionalPosition;
import gg.vape.value.BooleanValue;
import gg.vape.value.LimitValue;
import gg.vape.value.ModeValue;
import gg.vape.value.NumberValue;
import gg.vape.value.RandomValue;
import gg.vape.wrapper.impl.AxisAlignedBB;
import gg.vape.wrapper.impl.Block;
import gg.vape.wrapper.impl.BlockPos;
import gg.vape.wrapper.impl.EntityPlayerSP;
import gg.vape.wrapper.impl.EnumFacing;
import gg.vape.wrapper.impl.ForgeVersion;
import gg.vape.wrapper.impl.Item;
import gg.vape.wrapper.impl.ItemStack;
import gg.vape.wrapper.impl.KeyBinding;
import gg.vape.wrapper.impl.Minecraft;
import gg.vape.wrapper.impl.RayTraceResult;
import gg.vape.wrapper.impl.Vec3;
import gg.vape.wrapper.impl.World;
import gg.vape.wrapper.impl.WorldClient;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Stack;
import java.util.Vector;

public class BlockIn
extends Mod {
    private final BooleanValue keepSneak;
    private final ModeOption lowestCostMode = new ModeOption("Lowest cost");
    private final NumberValue aimSpeed;
    private final BooleanValue returnToLastSlot;
    private final ModeOption hardestMode = new ModeOption("Hardest");
    private final BooleanValue useBlacklist;
    private final RandomValue placeDelay;
    private final BooleanValue silentAim;
    private final BooleanValue sneak;
    private final ModeValue blockPriorityMode;
    private final BooleanValue bedFinder;
    private final LimitValue blockBlacklist;


    public BlockIn() {
        super("Block-In", 8191953, Category.WORLD, "Automatically blocks you in by building walls around you");
        this.silentAim = BooleanValue.create(this, "Silent aim", false, "Uses Silent Aim system");
        this.sneak = BooleanValue.create(this, "Sneak", false, "Sneak when placing blocks");
        this.keepSneak = BooleanValue.create(this, "Keep sneak", true, "Keeps sneak held after placing blocks.\nMust press sneak again to release");
        this.bedFinder = BooleanValue.create(this, "Bed finder", true, "Finds nearby beds to block in towards");
        this.blockPriorityMode = ModeValue.create((Object)this, "Block priority", "Lowest cost - Prioritizes by block type: Wool > Stone > Wood > Sandstone > Stained Clay > End Stone > Obsidian\nHardest - uses the block hardness value.", (ModeSelection)this.lowestCostMode, this.lowestCostMode, this.hardestMode);
        this.placeDelay = RandomValue.createWithDescription(this, "Place delay", "#", "ms", 0.0, 0.0, 30.0, 250.0, 1.0, "Delay between each block placement");
        this.aimSpeed = NumberValue.create(this, "Aim speed", "#.#", "", 1.0, 12.0, 25.0, 0.1, "Speed of aim when placing blocks");
        this.returnToLastSlot = BooleanValue.create(this, "Return to last slot", true, "Returns hotbar to previous slot when completed");
        this.useBlacklist = BooleanValue.create(this, "Use blacklist", true, "BlockIn will not use these blocks");
        this.blockBlacklist = LimitValue.create(this, "blockin-blacklist", "Block blacklist", LimitValue.BLOCK_LIST_COLOR, ItemLimitData.DEFAULT_BLOCK_BLACKLIST);
        this.useBlacklist.addDependentValues(this.blockBlacklist);
        this.sneak.addDependentValues(this.keepSneak);
        this.addValue(this.aimSpeed, this.placeDelay, this.blockPriorityMode, this.silentAim, this.sneak, this.keepSneak, this.bedFinder, this.returnToLastSlot, this.useBlacklist, this.blockBlacklist);
    }

}
