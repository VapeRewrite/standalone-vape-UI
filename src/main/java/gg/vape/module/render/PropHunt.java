package gg.vape.module.render;

import gg.vape.event.EventHandler;
import gg.vape.mapping.MappedClasses;
import gg.vape.module.Category;
import gg.vape.module.Mod;
import gg.vape.utils.render.OpenGlBackendHolder;
import gg.vape.utils.render.RenderUtil;
import gg.vape.wrapper.impl.AxisAlignedBB;
import gg.vape.wrapper.impl.BlockPos;
import gg.vape.wrapper.impl.Entity;
import gg.vape.wrapper.impl.Minecraft;
import gg.vape.wrapper.impl.Packet;
import gg.vape.wrapper.impl.RenderManager;
import gg.vape.wrapper.impl.SPacketBlockChange;
import gg.vape.wrapper.impl.Vec3i;
import java.awt.Color;
import java.util.concurrent.ConcurrentHashMap;
import org.lwjgl.opengl.GL11;

public class PropHunt
extends Mod {

    public PropHunt() {
        super("PropHunt", 0, 15962879, Category.WORLD, "Renders where all the hidden props are.");
    }
}
