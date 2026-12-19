package gg.vape.module.render;

import gg.vape.Vape;
import gg.vape.event.EventHandler;
import gg.vape.mapping.MappedClasses;
import gg.vape.module.Category;
import gg.vape.module.Mod;
import gg.vape.render.OffscreenRenderContext;
import gg.vape.unmap.ColorUtil;
import gg.vape.utils.MathUtil;
import gg.vape.utils.render.BufferedGuiRenderPrimitives;
import gg.vape.utils.render.GuiRenderPrimitives;
import gg.vape.utils.render.ImageRenderer;
import gg.vape.utils.render.OpenGlBackendHolder;
import gg.vape.utils.render.RenderUtil;
import gg.vape.utils.render.RenderUtils;
import gg.vape.value.BooleanValue;
import gg.vape.value.ColorValue;
import gg.vape.value.NumberValue;
import gg.vape.wrapper.impl.Entity;
import gg.vape.wrapper.impl.EntityPlayer;
import gg.vape.wrapper.impl.EntityPlayerSP;
import gg.vape.wrapper.impl.FontRenderer;
import gg.vape.wrapper.impl.GlStateManager;
import gg.vape.wrapper.impl.MatrixStack;
import gg.vape.wrapper.impl.Minecraft;
import gg.vape.wrapper.impl.RenderManager;
import java.awt.Color;
import java.util.HashMap;
import java.util.Map;

public class Arrows
extends Mod {
    private final BooleanValue showDistance;
    private final NumberValue radiusScale;
    private final ColorValue color = ColorValue.create(this, "Color", new Color(255, 0, 0));
    private static final long MODULE_COLOR = 6320396365828000318L;
    private final BooleanValue scaleOpacity;

    public Arrows() {
        super("Arrows", (int)MODULE_COLOR, Category.RENDER, "Draws arrows on screen when entities\nare out of your field of view.");
        this.showDistance = BooleanValue.create(this, "Show Distance", false, "Renders the distance next to the arrow.");
        this.scaleOpacity = BooleanValue.create(this, "Scale Opacity", false, "Lowers the opacity the farther they are.");
        this.radiusScale = NumberValue.create((Object)this, "Radius Scale", "#.##", "x", 0.0, 0.5, 1.0, 0.05);
        this.addValue(this.color, this.radiusScale, this.showDistance, this.scaleOpacity);
    }
}
