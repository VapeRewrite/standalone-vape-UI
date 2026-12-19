package gg.vape.module.blatant;

import gg.vape.mapping.MappedClasses;
import gg.vape.module.Category;
import gg.vape.module.Mod;
import gg.vape.module.ModuleDisplayInfo;
import gg.vape.module.blatant.scaffold.BlatantScaffoldMode;
import gg.vape.module.blatant.scaffold.LegitScaffoldMode;
import gg.vape.module.blatant.scaffold.ScaffoldPointRotationController;
import gg.vape.module.blatant.scaffold.TellyBridgeScaffoldMode;
import gg.vape.module.control.SharedModuleControlClaims;
import gg.vape.module.none.ClientSettings;
import gg.vape.module.render.hud.FreeLookHudModule;
import gg.vape.movement.MovementInputHelper;
import gg.vape.movement.PlayerMovementTaskManager;
import gg.vape.rotation.FixedRotationController;
import gg.vape.rotation.PointRotationController;
import gg.vape.rotation.RotationControlClaim;
import gg.vape.rotation.RotationManager;
import gg.vape.ui.click.frame.impl.hud.ActiveModuleStackFrame;
import gg.vape.unmap.ItemLimitData;
import gg.vape.unmap.ModeSelection;
import gg.vape.utils.MathUtil;
import gg.vape.utils.RotationUtil;
import gg.vape.value.BooleanValue;
import gg.vape.value.LimitValue;
import gg.vape.value.ModeValue;
import gg.vape.value.NumberValue;
import gg.vape.value.ValueDisplayDescriptor;
import gg.vape.wrapper.impl.Block;
import gg.vape.wrapper.impl.Blocks;
import gg.vape.wrapper.impl.EntityPlayerSP;
import gg.vape.wrapper.impl.EnumFacing;
import gg.vape.wrapper.impl.EnumHand;
import gg.vape.wrapper.impl.ForgeVersion;
import gg.vape.wrapper.impl.GuiScreen;
import gg.vape.wrapper.impl.Item;
import gg.vape.wrapper.impl.ItemStack;
import gg.vape.wrapper.impl.Minecraft;
import java.awt.Color;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Scaffold
extends Mod {
    private static final long MODULE_ID = 5194648552353087966L;
    private BlatantScaffoldMode godBridgeMode;
    private TellyBridgeScaffoldMode tellyBridgeMode;
    private final NumberValue pitchValue;
    protected final BooleanValue blockCountDisplay;
    protected final ModeValue mode;
    private final LimitValue whitelistLimit;
    private final List<ItemLimitData> blacklistItems;
    private final LimitValue blacklistLimit;
    private LegitScaffoldMode legitMode = new LegitScaffoldMode(this, "Legit");
    private final BooleanValue whitelistToggle;
    private final BooleanValue blacklistToggle;
    private final BooleanValue pitchCheckToggle;

    public Scaffold() {
        super("Scaffold", (int)MODULE_ID, Category.UTILITY, "Helps you make bridges/scaffold walk.");
        this.godBridgeMode = new BlatantScaffoldMode(this, "GodBridge");
        this.tellyBridgeMode = new TellyBridgeScaffoldMode(this, "TellyBridge");
        this.blockCountDisplay = BooleanValue.create(this, "Block count", false, "Renders your block count on the center of your screen");
        this.pitchCheckToggle = BooleanValue.create(this, "Pitch check", false, "Scaffold will not activate unless you are aiming lower than this angle");
        this.pitchValue = NumberValue.create(this, "Pitch", "#", " ", 0.0, 45.0, 90.0);
        this.blacklistToggle = BooleanValue.create(this, "Blacklist", true, "Scaffold will not use these blocks for scaffolding");
        this.blacklistItems = Arrays.asList(new ItemLimitData("Dispenser"), new ItemLimitData("Note Block"), new ItemLimitData("Cobweb"), new ItemLimitData("TNT"), new ItemLimitData("Monster Spawner"), new ItemLimitData("Enchantment Table"), new ItemLimitData("Oak Fence"), new ItemLimitData("Jukebox"), new ItemLimitData("Melon"), new ItemLimitData("Command Block"), new ItemLimitData("Anvil"), new ItemLimitData("Glass Pane"), new ItemLimitData("White Stained Glass Pane"), new ItemLimitData("Iron Bars"), new ItemLimitData("Ice"), new ItemLimitData("Packed Ice"), new ItemLimitData("Anvil"), new ItemLimitData("Block of Redstone"), new ItemLimitData("Gold Ore"), new ItemLimitData("Iron Ore"), new ItemLimitData("Coal Ore"), new ItemLimitData("Lapis Lazuli Ore"), new ItemLimitData("Redstone Ore"), new ItemLimitData("Acacia Wood Stairs"), new ItemLimitData("Wooden Pressure Plate"), new ItemLimitData("Stone Pressure Plate"), new ItemLimitData("Beacon"), new ItemLimitData("Oak Sapling"), new ItemLimitData("Powered Rail"), new ItemLimitData("Detector Rail"), new ItemLimitData("Shrub"), new ItemLimitData("Dead Bush"), new ItemLimitData("Dandelion"), new ItemLimitData("Poppy"), new ItemLimitData("Mushroom"), new ItemLimitData("Ladder"), new ItemLimitData("Rail"), new ItemLimitData("Wooden Trapdoor"), new ItemLimitData("Lily Pad"), new ItemLimitData("Tripwire Hook"), new ItemLimitData("Carpet"), new ItemLimitData("Snow"), new ItemLimitData("Trapped Chest"), new ItemLimitData("Daylight Sensor"), new ItemLimitData("Hopper"), new ItemLimitData("Chest"), new ItemLimitData("Torch"), new ItemLimitData("Lever"), new ItemLimitData("Redstone Torch"), new ItemLimitData("Button"), new ItemLimitData("Cactus"));
        this.blacklistLimit = LimitValue.create(this, "scaffold-blacklist", "Block Blacklist", LimitValue.BLOCK_LIST_COLOR, this.blacklistItems);
        this.whitelistToggle = BooleanValue.create(this, "Whitelist", false, "Only activates scaffold when\nwhitelisted blocks are held.");
        this.whitelistLimit = (LimitValue)LimitValue.create(this, "scaffold-allowedblocks", "Block Whitelist", LimitValue.ALLOW_LIST_COLOR, new ItemLimitData("blocks")).setDescription("Scaffold will not function unless you are currently holding an item whitelisted here");
        this.mode = ForgeVersion.MC_1_16_5.d() || ForgeVersion.MC_1_7_10.L() ? ModeValue.create((Object)this, "Mode", "Legit - Automatically shifts at edge of block when backwards (fastbridge/ninja/eagle)\nGodBridge - Places while walking at full speed diagonally without needing to shift\n", (ModeSelection)this.legitMode.getSelectionValue(), this.legitMode.getSelectionValue(), this.godBridgeMode.getSelectionValue()) : ModeValue.create((Object)this, "Mode", "Legit - Automatically shifts at edge of block when backwards (fastbridge/ninja/eagle)\nGodBridge - Places while walking at full speed diagonally without needing to shift\nTellyBridge - Places blocks behind you while jumping (tellybridging may be prevented on some servers, even if done legitimately)\n", (ModeSelection)this.legitMode.getSelectionValue(), this.legitMode.getSelectionValue(), this.godBridgeMode.getSelectionValue(), this.tellyBridgeMode.getSelectionValue());
        this.pitchCheckToggle.addDependentValues(this.pitchValue);
        this.blacklistToggle.addDependentValues(this.blacklistLimit);
        this.whitelistToggle.addDependentValues(this.whitelistLimit);
        this.addValue(this.mode, this.blockCountDisplay, this.pitchCheckToggle, this.pitchValue, this.blacklistToggle, this.blacklistLimit, this.whitelistToggle, this.whitelistLimit);
    }


    public FixedRotationController rotationController;

    public double angularDistance(double firstAngle, double secondAngle) { return 0.0d; }

    public void applyFixedRotation(float[] rotation, float speed) {}

    public void applyPointRotation(double[] target, float speed, int direction, double[] placementPosition) {}

    public boolean canActivate() { return false; }

    public void cancelMovementTask() {}

    public double[] computeElevatedPlacementPoint(double[] position, double lateralOffset, int direction) { return null; }

    public double[] computePlacementAimPoint(double[] position, double lateralOffset, double verticalOffset, int direction) { return null; }

    public float computeRotationSpeed(float[] rotation) { return 0.0f; }

    public int countBlocks(int inventorySection) { return 0; }

    public int countBlocks(int inventorySection, boolean exactCount) { return 0; }

    public int findBlockHotbarSlot() { return 0; }

    public int findMatchingHotbarSlot(EntityPlayerSP player, ItemStack targetStack) { return 0; }

    public int getCardinalDirection() { return 0; }

    public float getDirectionRotationSpeed(int direction) { return 0.0f; }

    public EnumFacing getFacingForDirection(int direction) { return null; }

    public double getPitchThreshold() { return 0.0d; }

    public double getPlacementY(EntityPlayerSP player) { return 0.0d; }

    public boolean hasPlacementDrifted(double[] placementPosition, double[] playerPosition, int direction, Double activationDistance, int blocksPlaced) { return false; }

    public boolean isAirBlockAt(double[] position) { return false; }

    public boolean isAirBlockAt(double x, double y, double z) { return false; }

    public boolean isPitchCheckEnabled() { return false; }

    public boolean isValidBlockStack(ItemStack itemStack) { return false; }

    public double[] offsetPosition(double[] position, int distance, int direction) { return null; }

    public void releaseControls() {}

    public void releaseRotation() {}

    public void selectHotbarSlot(int slot) {}

    public int sumPlacementHistory(ArrayList<Integer> placementHistory) { return 0; }

    public ArrayList<Integer> updatePlacementHistory(ArrayList<Integer> placementHistory) { return null; }
}
