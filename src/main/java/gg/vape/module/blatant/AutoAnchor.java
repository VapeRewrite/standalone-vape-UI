package gg.vape.module.blatant;

import gg.vape.Vape;
import gg.vape.event.EventHandler;
import gg.vape.module.Category;
import gg.vape.module.Mod;
import gg.vape.module.blatant.autoanchor.AnchorBlockHitTarget;
import gg.vape.module.blatant.autoanchor.AnchorMacroState;
import gg.vape.module.blatant.autoanchor.AnchorObstructionPlacementCandidate;
import gg.vape.module.control.SharedModuleControlClaims;
import gg.vape.module.utility.clutch.ClutchPlacementPathUtils;
import gg.vape.notification.NotificationType;
import gg.vape.rotation.AdaptiveRotationController;
import gg.vape.rotation.FixedRotationController;
import gg.vape.rotation.PointRotationController;
import gg.vape.rotation.RotationAngles;
import gg.vape.rotation.RotationControlClaim;
import gg.vape.rotation.RotationManager;
import gg.vape.unmap.ItemLimitData;
import gg.vape.unmap.ModeOption;
import gg.vape.unmap.ModeSelection;
import gg.vape.utils.BlockUtil;
import gg.vape.utils.MathUtil;
import gg.vape.utils.RayTraceUtil;
import gg.vape.utils.RotationVectorMath;
import gg.vape.utils.TimerUtil;
import gg.vape.utils.datas.BlockData;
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
import gg.vape.wrapper.impl.InventoryPlayer;
import gg.vape.wrapper.impl.Item;
import gg.vape.wrapper.impl.ItemStack;
import gg.vape.wrapper.impl.KeyBinding;
import gg.vape.wrapper.impl.Minecraft;
import gg.vape.wrapper.impl.RayTraceResult;
import gg.vape.wrapper.impl.Vec3;
import gg.vape.wrapper.impl.Vec3i;
import gg.vape.wrapper.impl.World;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

public class AutoAnchor
extends Mod {
    private final BooleanValue explosionItemWhitelist;
    private final BooleanValue safeAnchor;
    private final NumberValue aimSpeed;
    private final BooleanValue aimAssist;
    private final ModeOption onBindMode = new ModeOption("On bind");
    private final BooleanValue silentAim;
    private final RandomValue delay;
    private final ModeValue mode;
    private final ModeOption onPlaceMode = new ModeOption("On place");
    private final BooleanValue doubleAnchor;
    private final LimitValue explosionItem;

    public AutoAnchor() {
        super("AutoAnchor", -8109323, Category.UTILITY, "Places, charges, and detonates a respawn anchor");
        this.mode = ModeValue.create((Object)this, "Mode", "On bind - places, charges, and detonates on keybind press\nOn place - automatically charges and detonates after you place an anchor", (ModeSelection)this.onBindMode, this.onBindMode, this.onPlaceMode);
        this.doubleAnchor = BooleanValue.create(this, "Double anchor", false, "Places a second anchor on detonation, then charges it\nWill require lower delay to work reliably");
        this.safeAnchor = BooleanValue.create(this, "Safe anchor", false, "Places a glowstone block between you and the anchor before charging\nto reduce explosion damage by providing block cover");
        this.explosionItemWhitelist = BooleanValue.create(this, "Explosion item whitelist", false, "Swaps to the first whitelisted hotbar item before exploding\ninstead of swapping back to the anchor");
        this.explosionItem = LimitValue.create(this, "autoanchor-explosionitemwhitelist", "Explosion item", LimitValue.ALLOW_LIST_COLOR, new ItemLimitData("totem of undying"));
        this.aimAssist = BooleanValue.create(this, "Aim assist", true, "Holds center of the anchor target");
        this.silentAim = BooleanValue.create(this, "Silent aim", true, "Uses Silent Aim system");
        this.aimSpeed = NumberValue.create(this, "Aim speed", "#.#", "", 1.0, 12.0, 15.0, 0.1, "Speed of aim when placing/charging anchors");
        this.delay = RandomValue.createWithDescription(this, "Delay", "#", "ms", 0.0, 50.0, 100.0, 500.0, 1.0, "Delay between each action");
        this.addValue(this.mode, this.doubleAnchor, this.safeAnchor, this.explosionItemWhitelist, this.explosionItem, this.aimAssist, this.silentAim, this.aimSpeed, this.delay);
        this.explosionItemWhitelist.addDependentValues(this.explosionItem);
        this.aimAssist.addDependentValues(this.silentAim, this.aimSpeed);
    }
}
