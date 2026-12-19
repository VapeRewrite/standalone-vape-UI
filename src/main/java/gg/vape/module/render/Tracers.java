package gg.vape.module.render;

import gg.vape.Vape;
import gg.vape.event.EventHandler;
import gg.vape.mapping.MappedClasses;
import gg.vape.module.Category;
import gg.vape.module.Mod;
import gg.vape.module.render.entity.RenderEntityContext;
import gg.vape.module.render.entity.RenderEntityContextCache;
import gg.vape.module.render.entity.RenderEntityContextEntry;
import gg.vape.utils.MutableColor;
import gg.vape.utils.RotationUtil;
import gg.vape.utils.Vec3d;
import gg.vape.utils.render.BufferedRenderPrimitives;
import gg.vape.utils.render.GuiRenderPrimitives;
import gg.vape.utils.render.OpenGlBackendHolder;
import gg.vape.utils.render.RenderUtil;
import gg.vape.utils.render.RenderUtils;
import gg.vape.value.BooleanValue;
import gg.vape.value.ColorValue;
import gg.vape.value.RandomValue;
import gg.vape.wrapper.impl.ActiveRenderInfo;
import gg.vape.wrapper.impl.Entity;
import gg.vape.wrapper.impl.EntityLivingBase;
import gg.vape.wrapper.impl.EntityPlayerSP;
import gg.vape.wrapper.impl.ForgeVersion;
import gg.vape.wrapper.impl.Minecraft;
import gg.vape.wrapper.impl.RenderManager;
import gg.vape.wrapper.impl.WorldClient;
import java.awt.Color;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.lwjgl.opengl.GL11;

public class Tracers
extends Mod {
    private final BooleanValue showInvisibles;
    private final RandomValue animalDistance;
    private final BooleanValue highlightFocusing;
    private final BooleanValue colorByDistance;
    private static final long MODULE_COLOR = 6957373267435107050L;
    private final BooleanValue mobDistanceCheck;
    private final BooleanValue renderAnimals;
    private final ColorValue playerColor;
    private final RandomValue mobDistance;
    private final BooleanValue animalDistanceCheck;
    private final ColorValue mobColor;
    private final BooleanValue renderPlayers;
    private final BooleanValue renderMobs;
    private final BooleanValue enemyOnly = BooleanValue.create(this, "Enemy Only", false);
    private final BooleanValue enemyListOnly = BooleanValue.create(this, "Enemies List Only", false);
    private final RandomValue playerDistance;
    private final ColorValue animalColor;
    private final BooleanValue playerDistanceCheck;


    public Tracers() {
        super("Tracers", (int)MODULE_COLOR, Category.RENDER);
        this.renderPlayers = BooleanValue.create(this, "Render Players", true);
        this.renderMobs = BooleanValue.create(this, "Render Mobs", false);
        this.renderAnimals = BooleanValue.create(this, "Render Animals", false);
        this.playerDistanceCheck = BooleanValue.create(this, "Distance Check", false);
        this.mobDistanceCheck = BooleanValue.create(this, "Distance Check", false);
        this.animalDistanceCheck = BooleanValue.create(this, "Distance Check", false);
        this.showInvisibles = BooleanValue.create(this, "Invisibles", false);
        this.colorByDistance = BooleanValue.create(this, "Color by distance", false);
        this.highlightFocusing = BooleanValue.create(this, "Highlight if focusing", false, "If another player is looking at you their tracer will be highlighted");
        this.playerDistance = RandomValue.create(this, "Player Distance", "#", "", 0.0, 0.0, 32.0, 256.0);
        this.mobDistance = RandomValue.create(this, "Mob Distance", "#", "", 0.0, 0.0, 32.0, 256.0);
        this.animalDistance = RandomValue.create(this, "Animal Distance", "#", "", 0.0, 0.0, 32.0, 256.0);
        this.playerColor = ColorValue.create(this, "Player Color", new Color(0, 150, 255, 255));
        this.mobColor = ColorValue.create(this, "Mob Color", new Color(255, 154, 0));
        this.animalColor = ColorValue.create(this, "Animal Color", new Color(255, 255, 255));
        this.renderPlayers.addDependentValues(this.enemyOnly, this.playerDistanceCheck, this.playerColor);
        this.renderMobs.addDependentValues(this.mobDistanceCheck, this.mobColor);
        this.renderAnimals.addDependentValues(this.animalDistanceCheck, this.animalColor);
        this.playerDistanceCheck.addDependentValues(this.playerDistance);
        this.mobDistanceCheck.addDependentValues(this.mobDistance);
        this.animalDistanceCheck.addDependentValues(this.animalDistance);
        this.addValue(this.showInvisibles, this.colorByDistance, this.highlightFocusing, this.renderPlayers, this.enemyOnly, this.playerDistanceCheck, this.playerDistance, this.playerColor, this.renderAnimals, this.animalDistanceCheck, this.animalDistance, this.animalColor, this.renderMobs, this.mobDistanceCheck, this.mobDistance, this.mobColor);
    }
}
