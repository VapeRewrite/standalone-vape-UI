package gg.vape.module.blatant;

import gg.vape.Vape;
import gg.vape.event.EventHandler;
import gg.vape.event.EventPriority;
import gg.vape.input.KeyboardCodeUtil;
import gg.vape.input.MovementInputLock;
import gg.vape.mapping.MappedClasses;
import gg.vape.module.Category;
import gg.vape.module.Mod;
import gg.vape.module.ModuleDisplayInfo;
import gg.vape.module.VisibleModuleList;
import gg.vape.module.blatant.blockin.BlockInBooleanState;
import gg.vape.module.blatant.autoladder.AutoLadderMovementController;
import gg.vape.module.blatant.clutch.ClutchLadderPlan;
import gg.vape.module.blatant.clutch.ClutchLadderPlanner;
import gg.vape.module.blatant.clutch.ClutchPlacementSearchStrategy;
import gg.vape.module.blatant.clutch.ClutchSearchPlanner;
import gg.vape.module.blatant.blockin.BlockInTargetRotationState;
import gg.vape.module.blatant.clutch.ClutchThresholdRotationController;
import gg.vape.module.blatant.blockin.BlockPathPlanner;
import gg.vape.module.blatant.blockin.BlockPlacementGraph;
import gg.vape.module.blatant.blockin.BlockPlacementPathSegment;
import gg.vape.module.blatant.blockin.BlockPlacementPathSegmentState;
import gg.vape.module.blatant.clutch.EntityFixedRotationController;
import gg.vape.module.control.SharedModuleControlClaims;
import gg.vape.module.none.ClientSettings;
import gg.vape.module.render.hud.FreeLookHudModule;
import gg.vape.module.utility.RescueModuleUtil;
import gg.vape.module.utility.clutch.ClutchPlacementPathUtils;
import gg.vape.module.utility.clutch.PlacementTarget;
import gg.vape.movement.MovementInputHelper;
import gg.vape.notification.Notification;
import gg.vape.rotation.AdaptiveRotationController;
import gg.vape.rotation.FixedRotationController;
import gg.vape.rotation.RotationAngles;
import gg.vape.rotation.RotationControlClaim;
import gg.vape.rotation.RotationManager;
import gg.vape.ui.click.frame.impl.hud.ActiveModuleStackFrame;
import gg.vape.ui.theme.ThemeColors;
import gg.vape.unmap.ItemLimitData;
import gg.vape.utils.BlockUtil;
import gg.vape.utils.MathUtil;
import gg.vape.utils.PlayerSimulationUtil;
import gg.vape.utils.RotationUtil;
import gg.vape.utils.RotationVectorMath;
import gg.vape.utils.TimerUtil;
import gg.vape.utils.Vec3d;
import gg.vape.utils.datas.BlockCoordinate;
import gg.vape.utils.datas.BlockData;
import gg.vape.value.BooleanValue;
import gg.vape.value.LimitValue;
import gg.vape.value.NumberValue;
import gg.vape.value.RandomValue;
import gg.vape.wrapper.impl.AxisAlignedBB;
import gg.vape.wrapper.impl.Block;
import gg.vape.wrapper.impl.BlockPos;
import gg.vape.wrapper.impl.BlockState;
import gg.vape.wrapper.impl.Blocks;
import gg.vape.wrapper.impl.EntityPlayer;
import gg.vape.wrapper.impl.EntityPlayerSP;
import gg.vape.wrapper.impl.EnumFacing;
import gg.vape.wrapper.impl.ForgeVersion;
import gg.vape.wrapper.impl.GameSettings;
import gg.vape.wrapper.impl.GuiScreen;
import gg.vape.wrapper.impl.InventoryPlayer;
import gg.vape.wrapper.impl.Item;
import gg.vape.wrapper.impl.ItemBlock;
import gg.vape.wrapper.impl.ItemStack;
import gg.vape.wrapper.impl.KeyBinding;
import gg.vape.wrapper.impl.Minecraft;
import gg.vape.wrapper.impl.Packet;
import gg.vape.wrapper.impl.PacketVelocityBridge;
import gg.vape.wrapper.impl.RayTraceResult;
import gg.vape.wrapper.impl.SPacketBlockChange;
import gg.vape.wrapper.impl.SPacketEntityVelocity;
import gg.vape.wrapper.impl.Vec3;
import gg.vape.wrapper.impl.World;
import gg.vape.wrapper.impl.WorldClient;
import java.awt.Color;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Objects;
import java.util.Stack;
import java.util.Vector;
import org.jetbrains.annotations.Nullable;
import gg.vape.event.impl.EventClickMouse;
import gg.vape.event.impl.EventMouseButton;
import gg.vape.event.impl.EventPacketReceive;
import gg.vape.event.impl.EventPostTick;
import gg.vape.event.impl.EventPreLocalPlayerTick;
import gg.vape.event.impl.EventPreTick;

public class Clutch
extends Mod {
    private final LimitValue blacklistBlocks;
    private final BooleanValue limitBlocks;
    private final RandomValue resetAngleDelay;
    private final BooleanValue silentAim;
    private final RandomValue returnDelay;
    private final BooleanValue heldWhitelist;
    private final BooleanValue resetAngle;
    private final RandomValue clutchMoveDelay;
    private final NumberValue maxBlocks;
    private final NumberValue blocksThreshold;
    private final BooleanValue showBlockCount;
    private final BooleanValue returnToLastSlot;
    private final BooleanValue blacklist;
    private final LimitValue whitelistBlocks;
    private final BooleanValue onLethalFall;
    private final NumberValue speed;
    private final BooleanValue onVoid = BooleanValue.create(this, "On void", true, "Catches the player if they are about to fall into the void");
    private final NumberValue failDelay;
    private final BooleanValue onMoreThanXBlocks;
    private final BooleanValue allowStaircaseUp;
    private final BooleanValue autoLadder;

    public Clutch() {
        super("Clutch", -65404, Category.UTILITY, "Saves yourself from falling");
        this.onLethalFall = BooleanValue.create(this, "On lethal fall", true, "Catches the player if they are about to die due to fall damage");
        this.onMoreThanXBlocks = BooleanValue.create(this, "On more than x blocks", false, "Catches the player if their landing block is more than x amount of blocks");
        this.blocksThreshold = NumberValue.create((Object)this, "Blocks", "#", "", 3.0, 6.0, 10.0, 1.0);
        this.speed = NumberValue.create(this, "Speed", "#.#", "", 1.0, 3.5, 10.0, 0.1, "Maximum flick speed when placing blocks");
        this.silentAim = BooleanValue.create(this, "Silent aim", false, "Silent aim when placing blocks");
        this.allowStaircaseUp = BooleanValue.create(this, "Allow staircase up", true, "Allows clutch to staircase on repeat jumps");
        this.clutchMoveDelay = RandomValue.createWithDescription(this, "Clutch move delay", "#", "tick", 0.0, 3.0, 6.0, 10.0, 1.0, "Freezes movement for a few ticks after completing a long clutch\nNOTE: Only affects clutches related to high velocity.");
        this.failDelay = NumberValue.create(this, "Fail delay", "#", "ms", 0.0, 100.0, 500.0, 50.0, "Delay before retrying to find a clutch path");
        this.showBlockCount = BooleanValue.create(this, "Show block count", false);
        this.limitBlocks = BooleanValue.create(this, "Limit blocks", false, "Only clutch if it requires fewer than the max number of blocks");
        this.maxBlocks = NumberValue.create(this, "Max blocks", "#", "", 1.0, 5.0, 10.0, 1.0, "Maximum blocks allowed for a clutch");
        this.returnToLastSlot = BooleanValue.create(this, "Return to last slot", true, "Selects previously selected slot when clutch is completed");
        this.returnDelay = RandomValue.createWithDescription(this, "Return delay", "#", "tick", 0.0, 3.0, 6.0, 10.0, 1.0, "Delay before returning to the last slot");
        this.resetAngle = BooleanValue.create(this, "Reset angle", true, "Looks back to your original angle after clutching\nNOTE: Only affects non silent aim.");
        this.resetAngleDelay = RandomValue.createWithDescription(this, "Reset angle delay", "#", "tick", 0.0, 3.0, 6.0, 10.0, 1.0, "Delay before resetting your angles after clutching");
        this.blacklist = BooleanValue.create(this, "Blacklist", true, "Clutch will not use these blocks");
        this.blacklistBlocks = LimitValue.create(this, "clutch-blacklist", "Block blacklist", LimitValue.BLOCK_LIST_COLOR, ItemLimitData.DEFAULT_BLOCK_BLACKLIST);
        this.heldWhitelist = BooleanValue.create(this, "Held whitelist", false, "Only activates clutch when a whitelisted block is held\nWill only use held block for Clutching");
        this.whitelistBlocks = LimitValue.create(this, "clutch-allowedblocks", "Held block whitelist", LimitValue.ALLOW_LIST_COLOR, new ItemLimitData("blocks"));
        this.autoLadder = BooleanValue.create(this, "Auto ladder", true, "When the platform would be unreachable in time, quickly extends blocks and places a ladder to catch the fall");
        this.blacklist.addDependentValues(this.blacklistBlocks);
        this.heldWhitelist.addDependentValues(this.whitelistBlocks);
        this.onMoreThanXBlocks.addDependentValues(this.blocksThreshold);
        this.returnToLastSlot.addDependentValues(this.returnDelay);
        this.limitBlocks.addDependentValues(this.maxBlocks);
        this.silentAim.getDisabledCondition().applyTo(this.resetAngle);
        this.resetAngle.setOverrideColor(ThemeColors.J.r);
        this.addValue(this.onVoid, this.onLethalFall, this.onMoreThanXBlocks, this.blocksThreshold, this.autoLadder, this.speed, this.silentAim, this.resetAngle, this.resetAngleDelay, this.returnToLastSlot, this.returnDelay, this.clutchMoveDelay, this.failDelay, this.allowStaircaseUp, this.showBlockCount, this.limitBlocks, this.maxBlocks, this.blacklist, this.blacklistBlocks, this.heldWhitelist, this.whitelistBlocks);
    }

    public static ArrayList<Vector<PlacementTarget>> DEBUG_PLACEMENT_PATHS;

    public boolean canHandleFall(EntityPlayerSP localPlayer) { return false; }

    public VisibleModuleList<BlockData> getPlacedBlocks() { return null; }

    public RotationControlClaim getRotationClaim() { return null; }

    public boolean isRescueEngaged() { return false; }

    public int scorePlacementPath(ArrayList<Vec3d> candidatePositions, World world, Vector<PlacementTarget> path) { return 0; }

    public void setSavedYaw(double savedYaw) {}
}
