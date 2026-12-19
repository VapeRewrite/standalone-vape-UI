package gg.vape.module.render;

import gg.vape.event.EventHandler;
import gg.vape.mapping.MappedClasses;
import gg.vape.module.Category;
import gg.vape.module.Mod;
import gg.vape.module.render.trajectories.TrajectoriesProjectileRenderState;
import gg.vape.module.render.proj.ArrowProjectile;
import gg.vape.module.render.proj.IProjectile;
import gg.vape.module.render.proj.PotionProjectile;
import gg.vape.module.render.proj.Projectile;
import gg.vape.module.render.trajectories.WideArrowProjectile;
import gg.vape.utils.MathUtil;
import gg.vape.utils.render.BufferedRenderPrimitives;
import gg.vape.utils.render.GuiRenderPrimitives;
import gg.vape.utils.render.OpenGlBackendHolder;
import gg.vape.utils.render.RenderUtil;
import gg.vape.utils.render.RenderUtils;
import gg.vape.value.BooleanValue;
import gg.vape.value.ColorValue;
import gg.vape.wrapper.impl.AxisAlignedBB;
import gg.vape.wrapper.impl.Entity;
import gg.vape.wrapper.impl.EntityPlayerSP;
import gg.vape.wrapper.impl.EnumFacing;
import gg.vape.wrapper.impl.EnumHand;
import gg.vape.wrapper.impl.ForgeVersion;
import gg.vape.wrapper.impl.Item;
import gg.vape.wrapper.impl.ItemStack;
import gg.vape.wrapper.impl.Minecraft;
import gg.vape.wrapper.impl.RayTraceResult;
import gg.vape.wrapper.impl.RayTraceResult_type;
import gg.vape.wrapper.impl.RenderManager;
import gg.vape.wrapper.impl.TrajectoriesItemBridge;
import gg.vape.wrapper.impl.Vec3;
import gg.vape.wrapper.impl.WorldClient;
import java.awt.Color;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.function.Predicate;
import org.jetbrains.annotations.Nullable;
import org.lwjgl.opengl.GL11;

public class Trajectories
extends Mod {
    private final ColorValue targetColor;
    private final ColorValue trajectoryColor;
    private final ColorValue aimingColor = ColorValue.create(this, "Aiming Color", new Color(255, 255, 255));
    private Color currentColor;
    private final BooleanValue ghostBowCharge;

    public Trajectories() {
        super("Trajectories", -16535661, Category.RENDER, "Shows a path of where your projectile will land\nTarget Color will only be used on the cross if there is an entity intersecting it");
        this.ghostBowCharge = BooleanValue.create(this, "Ghost Bow Charge", false, "Draws a ghost trajectory of a fully charged\nshot when not pulling back bow");
        this.targetColor = ColorValue.create(this, "Target Color", new Color(0, 0, 255, 255));
        this.trajectoryColor = ColorValue.create(this, "Trajectory Color", new Color(255, 0, 0, 255));
        this.addValue(this.aimingColor, this.trajectoryColor, this.targetColor, this.ghostBowCharge);
        this.currentColor = this.trajectoryColor.getMutableColor();
    }
}
