package gg.vape.module.render.proj;

import gg.vape.event.EventHandler;
import gg.vape.mapping.MappedClasses;
import gg.vape.module.Category;
import gg.vape.module.Mod;
import gg.vape.runtime.NativeBridge;
import gg.vape.utils.render.BufferedRenderPrimitives;
import gg.vape.utils.render.GuiRenderPrimitives;
import gg.vape.utils.render.OpenGlBackendHolder;
import gg.vape.utils.render.RenderUtil;
import gg.vape.value.BooleanValue;
import gg.vape.wrapper.impl.AxisAlignedBB;
import gg.vape.wrapper.impl.Entity;
import gg.vape.wrapper.impl.EntityEnderPearl;
import gg.vape.wrapper.impl.EntityPlayerSP;
import gg.vape.wrapper.impl.ForgeVersion;
import gg.vape.wrapper.impl.Minecraft;
import gg.vape.wrapper.impl.RayTraceResult;
import gg.vape.wrapper.impl.RayTraceResult_type;
import gg.vape.wrapper.impl.RenderManager;
import gg.vape.wrapper.impl.Vec3;
import gg.vape.wrapper.impl.WorldClient;
import java.awt.Color;
import java.nio.FloatBuffer;
import java.nio.IntBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.lwjgl.BufferUtils;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL14;

public class Projectiles
extends Mod {
    private final BooleanValue showPearls;
    private final BooleanValue showArrows;
    private final BooleanValue showPotions;
    private final BooleanValue showSnowballs;
    private final BooleanValue showEggs;

    public Projectiles() {
        super("Projectiles", -16535661, Category.RENDER, "Shows projectile trajectories while in air");
        this.showArrows = BooleanValue.create(this, "Show Arrows", true);
        this.showPearls = BooleanValue.create(this, "Show Pearls", true);
        this.showPotions = BooleanValue.create(this, "Show Potions", false);
        this.showEggs = BooleanValue.create(this, "Show Eggs", false);
        this.showSnowballs = BooleanValue.create(this, "Show Snowballs", false);
        this.addValue(this.showArrows, this.showPearls, this.showPotions, this.showEggs, this.showSnowballs);
    }
}
