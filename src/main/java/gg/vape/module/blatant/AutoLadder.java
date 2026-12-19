package gg.vape.module.blatant;

import gg.vape.Vape;
import gg.vape.event.EventHandler;
import gg.vape.event.EventPriority;
import gg.vape.mapping.MappedClasses;
import gg.vape.module.Category;
import gg.vape.module.Mod;
import gg.vape.module.ModuleDisplayInfo;
import gg.vape.module.blatant.autoladder.AutoLadderFallAdjustment;
import gg.vape.module.blatant.autoladder.AutoLadderMovementController;
import gg.vape.module.blatant.autoladder.AutoLadderPlan;
import gg.vape.module.blatant.autoladder.AutoLadderPlanner;
import gg.vape.module.blatant.autoladder.AutoLadderResetRotationController;
import gg.vape.module.blatant.autoladder.AutoLadderState;
import gg.vape.module.blatant.blockin.BlockPlacementGraph;
import gg.vape.module.blatant.blockin.BlockPlacementUtility;
import gg.vape.module.blatant.clutch.EntityFixedRotationController;
import gg.vape.module.control.FallRescuePriorityManager;
import gg.vape.module.control.SharedModuleControlClaims;
import gg.vape.module.none.ClientSettings;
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
import gg.vape.utils.RotationVectorMath;
import gg.vape.utils.TimerUtil;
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
import gg.vape.wrapper.impl.ModelPlayer;
import gg.vape.wrapper.impl.Packet;
import gg.vape.wrapper.impl.RayTraceResult;
import gg.vape.wrapper.impl.SPacketBlockChange;
import gg.vape.wrapper.impl.SPacketEntityVelocity;
import gg.vape.wrapper.impl.Vec3;
import gg.vape.wrapper.impl.World;
import gg.vape.wrapper.impl.WorldClient;
import java.awt.Color;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ThreadLocalRandom;
import gg.vape.event.impl.EventClickMouse;
import gg.vape.event.impl.EventMouseButton;
import gg.vape.event.impl.EventPacketReceive;
import gg.vape.event.impl.EventPostTick;
import gg.vape.event.impl.EventPreLocalPlayerTick;
import gg.vape.event.impl.EventPreTick;

public class AutoLadder extends Mod {

    private final BooleanValue onLethalFall;
    private final BooleanValue onMoreThanXBlocks;
    private final NumberValue blocksThreshold;
    private final BooleanValue silentAim;
    private final NumberValue failDelay;
    private final BooleanValue returnToLastSlot;
    private final RandomValue returnDelay;
    private final BooleanValue resetAngle;
    private final BooleanValue showLadderCount;
    private final BooleanValue blacklist;
    private final LimitValue blacklistBlocks;
    private final BooleanValue heldWhitelist;
    private final LimitValue whitelistBlocks;

    public AutoLadder() {
        super("AutoLadder", 7043655, Category.UTILITY,
                "Places and catches a ladder to prevent fall damage");
        this.onLethalFall = BooleanValue.create(this, "On lethal fall", true,
                "Activate when the predicted fall damage would be lethal");
        this.onMoreThanXBlocks = BooleanValue.create(this, "On more than x blocks", false,
                "Activate when the predicted total fall exceeds the configured height");
        this.blocksThreshold = NumberValue.create(
                this, "Blocks", "#", "", 3.0, 6.0, 10.0, 1.0);
        this.silentAim = BooleanValue.create(this, "Silent aim", false,
                "Uses server-side aim while placing");
        this.failDelay = NumberValue.create(this, "Fail delay", "#", "ms",
                0.0, 100.0, 500.0, 50.0,
                "Delay before searching again after a failed rescue");
        this.returnToLastSlot = BooleanValue.create(this, "Return to last slot", true,
                "Returns to the previously selected slot after the rescue");
        this.returnDelay = RandomValue.createWithDescription(this, "Return delay", "#", "tick",
                0.0, 3.0, 6.0, 10.0, 1.0,
                "Delay before returning to the previous slot");
        this.resetAngle = BooleanValue.create(this, "Reset angle", true,
                "Returns to the original view angle after non-silent placement");
        this.showLadderCount = BooleanValue.create(this, "Show ladder count", false,
                "Renders your ladder count on the center of your screen");
        this.blacklist = BooleanValue.create(this, "Blacklist", true,
                "Do not use blacklisted blocks as the ladder support");
        List<ItemLimitData> defaultBlacklist = new ArrayList<>(
                ItemLimitData.DEFAULT_BLOCK_BLACKLIST);
        defaultBlacklist.add(new ItemLimitData("Obsidian"));
        this.blacklistBlocks = LimitValue.create(this, "autoladder-blacklist", "Block blacklist",
                LimitValue.BLOCK_LIST_COLOR, defaultBlacklist);
        this.heldWhitelist = BooleanValue.create(this, "Held whitelist", false,
                "Only use the currently held whitelisted block as support");
        this.whitelistBlocks = LimitValue.create(this, "autoladder-allowedblocks",
                "Held block whitelist", LimitValue.ALLOW_LIST_COLOR,
                Arrays.asList(new ItemLimitData("blocks"), new ItemLimitData("Ladder")));

        this.onMoreThanXBlocks.addDependentValues(this.blocksThreshold);
        this.returnToLastSlot.addDependentValues(this.returnDelay);
        this.blacklist.addDependentValues(this.blacklistBlocks);
        this.heldWhitelist.addDependentValues(this.whitelistBlocks);
        this.silentAim.getDisabledCondition().applyTo(this.resetAngle);
        this.resetAngle.setOverrideColor(ThemeColors.J.r);
        this.addValue(this.onLethalFall, this.onMoreThanXBlocks, this.blocksThreshold,
                this.silentAim, this.resetAngle, this.returnToLastSlot, this.returnDelay,
                this.failDelay, this.showLadderCount, this.blacklist, this.blacklistBlocks,
                this.heldWhitelist, this.whitelistBlocks);
    }

    public boolean canHandleFall(EntityPlayerSP player) { return false; }

    public boolean isRescueEngaged() { return false; }

    public void onRotationResetComplete(AutoLadderResetRotationController controller) {}
}
