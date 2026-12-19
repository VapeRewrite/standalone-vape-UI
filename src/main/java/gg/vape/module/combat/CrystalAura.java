package gg.vape.module.combat;

import gg.vape.Vape;
import gg.vape.mapping.ItemMappingEntry;
import gg.vape.mapping.MappedClasses;
import gg.vape.module.Category;
import gg.vape.module.MinecraftVersionConstraint;
import gg.vape.module.Mod;
import gg.vape.module.ModuleDisplayInfo;
import gg.vape.module.combat.crystalaura.CrystalAuraPlacementSubModule;
import gg.vape.module.combat.crystalaura.CrystalAuraTargetSubModule;
import gg.vape.module.combat.crystalaura.ExplosionType;
import gg.vape.module.control.SharedModuleControlClaims;
import gg.vape.module.none.ClientSettings;
import gg.vape.module.render.Freecam;
import gg.vape.rotation.RotationControlClaim;
import gg.vape.ui.click.frame.impl.hud.ActiveModuleStackFrame;
import gg.vape.unmap.ModeSelection;
import gg.vape.utils.MathUtil;
import gg.vape.utils.datas.DirectionalPosition;
import gg.vape.utils.math.NumericMathUtil;
import gg.vape.value.ModeValue;
import gg.vape.wrapper.impl.AxisAlignedBB;
import gg.vape.wrapper.impl.BlockState;
import gg.vape.wrapper.impl.EnchantmentHelper;
import gg.vape.wrapper.impl.Enchantments;
import gg.vape.wrapper.impl.Entity;
import gg.vape.wrapper.impl.EntityLiving;
import gg.vape.wrapper.impl.EntityLivingBase;
import gg.vape.wrapper.impl.EntityPlayerSP;
import gg.vape.wrapper.impl.ForgeVersion;
import gg.vape.wrapper.impl.ItemStack;
import gg.vape.wrapper.impl.MonsterAttributesBridge;
import gg.vape.wrapper.impl.PotionRegistry;
import gg.vape.wrapper.impl.RayTraceResult_type;
import gg.vape.wrapper.impl.Vec3;
import gg.vape.wrapper.impl.World;

public class CrystalAura
extends Mod {
    private final ModeValue mode;
    private final CrystalAuraPlacementSubModule autoSubModule = new CrystalAuraPlacementSubModule(this, "Auto");
    private final CrystalAuraTargetSubModule manualSubModule = new CrystalAuraTargetSubModule(this, "Manual");

    public CrystalAura() {
        super("CrystalAura", -4263937, Category.COMBAT, "Automatically places crystals on obsidian and breaks them for you.");
        this.mode = ModeValue.create((Object)this, "Mode", "Auto - Automatically finds targets and places/breaks crystals\nManual - Hold right-click on obsidian with crystal to place and break crystals", (ModeSelection)this.autoSubModule.getSelectionValue(), this.autoSubModule.getSelectionValue(), this.manualSubModule.getSelectionValue());
    }

    public static float calculateBlockDensity(Vec3 explosionPosition, Entity entity, World world) { return 0.0f; }

    public int countCrystalsInHotbar(EntityPlayerSP player) { return 0; }

    public int findCrystalSlot(EntityPlayerSP player) { return 0; }

    public int findObsidianSlot(EntityPlayerSP player) { return 0; }

    public Vec3 getInteractionPoint(DirectionalPosition directionalPosition) { return null; }

    public boolean isCrystalBaseBlock(BlockState blockState) { return false; }

    public boolean isEndCrystal(ItemStack itemStack) { return false; }

    public boolean isObsidian(ItemStack itemStack) { return false; }

    public boolean isSelfDamageSafe(Vec3 explosionPosition, ExplosionType explosionType, EntityPlayerSP player, World world, boolean preventSuicide, double maximumDamage) { return false; }

    public boolean shouldPause() { return false; }
}
