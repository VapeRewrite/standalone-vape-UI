package gg.vape.module.render;

import com.google.common.collect.Lists;
import gg.vape.Vape;
import gg.vape.config.ClientSettings;
import gg.vape.event.EventHandler;
import gg.vape.mapping.MappedClasses;
import gg.vape.module.Category;
import gg.vape.module.Mod;
import gg.vape.utils.render.OpenGlBackendHolder;
import gg.vape.utils.render.RenderUtil;
import gg.vape.utils.render.RenderUtils;
import gg.vape.value.BooleanValue;
import gg.vape.value.ColorValue;
import gg.vape.value.Value;
import gg.vape.wrapper.impl.Entity;
import gg.vape.wrapper.impl.EntityLivingBase;
import gg.vape.wrapper.impl.EntityPlayer;
import gg.vape.wrapper.impl.EntityPlayerSP;
import gg.vape.wrapper.impl.ForgeVersion;
import gg.vape.wrapper.impl.GlStateManager;
import gg.vape.wrapper.impl.Minecraft;
import gg.vape.wrapper.impl.Tessellator;
import java.awt.Color;
import java.util.ArrayList;
import org.lwjgl.opengl.GL11;

public class Chams
extends Mod {
    private final ColorValue occludedColor;
    private final ColorValue visibleColor;
    private final BooleanValue colored;
    private final BooleanValue colorBehindWalls;
    private final BooleanValue hideBots = BooleanValue.create(this, "Hide Bots", false, "Doesn't apply chams on bots.");

    public Chams() {
        super("Chams", -16711936, Category.RENDER, "Render players through walls.");
        this.colored = BooleanValue.create(this, "Colored", false, "Colors entities.");
        this.visibleColor = ColorValue.create(this, "Visible Color", new Color(255, 0, 0));
        this.colorBehindWalls = BooleanValue.create(this, "Color Behind Walls", true, "Renders a different color when\nplayers are behind walls.");
        this.occludedColor = ColorValue.create(this, "Invisible Color", new Color(255, 255, 0));
        this.addValue(new Value[]{this.hideBots, this.colored.addDependentValues(new Value[]{this.visibleColor, this.colorBehindWalls.addDependentValues(this.occludedColor)}), this.visibleColor, this.colorBehindWalls, this.occludedColor});
    }
}
