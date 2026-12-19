package gg.vape.module.render;

import gg.vape.config.ClientSettings;
import gg.vape.event.EventHandler;
import gg.vape.mapping.MappedClasses;
import gg.vape.module.Category;
import gg.vape.module.Mod;
import gg.vape.utils.RotationUtil;
import gg.vape.utils.render.OpenGlBackendHolder;
import gg.vape.utils.render.RenderUtil;
import gg.vape.value.BooleanValue;
import gg.vape.value.NumberValue;
import gg.vape.value.OptionalLimitValue;
import gg.vape.wrapper.impl.EntityPlayerSP;
import gg.vape.wrapper.impl.ForgeVersion;
import gg.vape.wrapper.impl.MatrixStack;
import gg.vape.wrapper.impl.Minecraft;
import gg.vape.wrapper.impl.RenderManager;
import gg.vape.wrapper.impl.TileEntityMobSpawner;
import java.awt.Color;
import org.lwjgl.opengl.GL11;

public class SpawnerFinder
extends Mod {
    private final OptionalLimitValue spawnerWhitelist;
    private final BooleanValue showDistance;
    private final NumberValue scale = NumberValue.create((Object)this, "Scale", "#.#", "", 0.1, 1.0, 1.5, 0.1);
    private static final long moduleId = -5031384321297466627L;


    public SpawnerFinder() {
        super("SpawnerFinder", (int)moduleId, Category.RENDER);
        this.showDistance = BooleanValue.create(this, "Show distance", true);
        this.spawnerWhitelist = OptionalLimitValue.create(this, "Spawner names-whitelist", "Spawners", OptionalLimitValue.ALLOW_LIST_COLOR, "Zombie", "Skeleton", "Creeper", "Spider");
        this.addValue(this.scale, this.showDistance, this.spawnerWhitelist);
    }
}
