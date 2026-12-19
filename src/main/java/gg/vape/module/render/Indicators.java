package gg.vape.module.render;

import gg.vape.event.EventHandler;
import gg.vape.mapping.MappedClasses;
import gg.vape.module.Category;
import gg.vape.module.Mod;
import gg.vape.module.render.proj.ArrowProjectile;
import gg.vape.module.render.proj.EnderPearlProjectileBridge;
import gg.vape.module.render.proj.IProjectile;
import gg.vape.module.render.proj.PotionProjectile;
import gg.vape.module.render.proj.Projectile;
import gg.vape.render.OffscreenRenderContext;
import gg.vape.unmap.ColorUtil;
import gg.vape.unmap.ModeOption;
import gg.vape.utils.MathUtil;
import gg.vape.utils.render.BufferedGuiRenderPrimitives;
import gg.vape.utils.render.GuiRenderPrimitives;
import gg.vape.utils.render.ImageRenderer;
import gg.vape.utils.render.ItemStackRenderUtils;
import gg.vape.utils.render.OpenGlBackendHolder;
import gg.vape.utils.render.RenderUtil;
import gg.vape.value.BooleanValue;
import gg.vape.value.ColorValue;
import gg.vape.value.ModeValue;
import gg.vape.value.NumberValue;
import gg.vape.wrapper.impl.AxisAlignedBB;
import gg.vape.wrapper.impl.Entity;
import gg.vape.wrapper.impl.EntityArrow;
import gg.vape.wrapper.impl.EntityEnderPearl;
import gg.vape.wrapper.impl.EntityOtherPlayerMP;
import gg.vape.wrapper.impl.EntityPlayerSP;
import gg.vape.wrapper.impl.FontRenderer;
import gg.vape.wrapper.impl.ForgeVersion;
import gg.vape.wrapper.impl.GameProfile;
import gg.vape.wrapper.impl.GlStateManager;
import gg.vape.wrapper.impl.Item;
import gg.vape.wrapper.impl.ItemStack;
import gg.vape.wrapper.impl.MatrixStack;
import gg.vape.wrapper.impl.Minecraft;
import gg.vape.wrapper.impl.RayTraceResult;
import gg.vape.wrapper.impl.RayTraceResult_type;
import gg.vape.wrapper.impl.RenderManager;
import gg.vape.wrapper.impl.Vec3;
import gg.vape.wrapper.impl.WorldClient;
import java.awt.Color;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

public class Indicators
extends Mod {
    private final BooleanValue showEggs;
    private static final long MODULE_ID = 68822152240924204L;
    private final BooleanValue showArrows;
    private final ModeOption threatMode;
    private final BooleanValue showDistance;
    private final BooleanValue showFireballs;
    private final BooleanValue showPearls;
    private final ModeOption hitOnlyMode;
    private final ColorValue uncommonProjectileColor;
    private final BooleanValue showSnowballs;
    private final ModeValue alertType;
    private final NumberValue radiusScale;
    private final BooleanValue showPotions;
    private final ModeOption alwaysMode;

    public Indicators() {
        super("Indicators", (int)MODULE_ID, Category.RENDER, "Draws arrows on screen when projectiles\nare nearby/hitting you.");
        this.alwaysMode = new ModeOption("Always");
        this.threatMode = new ModeOption("Threat");
        this.hitOnlyMode = new ModeOption("Hit Only");
        this.alertType = ModeValue.create((Object)this, "Alert Type", this.threatMode, this.alwaysMode, this.threatMode, this.hitOnlyMode);
        this.uncommonProjectileColor = ColorValue.create(this, "Uncommon Projectile Color", new Color(255, 0, 0));
        this.showDistance = BooleanValue.create(this, "Show Distance", false, "Renders the distance next to the arrow.");
        this.radiusScale = NumberValue.create((Object)this, "Radius Scale", "#.##", "x", 0.0, 0.15, 1.0, 0.05);
        this.showArrows = BooleanValue.create(this, "Show Arrows", true);
        this.showPearls = BooleanValue.create(this, "Show Pearls", false);
        this.showPotions = BooleanValue.create(this, "Show Potions", false);
        this.showEggs = BooleanValue.create(this, "Show Eggs", true);
        this.showSnowballs = BooleanValue.create(this, "Show Snowballs", true);
        this.showFireballs = BooleanValue.create(this, "Show Fireballs", true);
        this.addValue(this.alertType, this.uncommonProjectileColor, this.showArrows, this.showPearls, this.showPotions, this.showEggs, this.showSnowballs, this.showFireballs, this.radiusScale, this.showDistance);
    }
}
