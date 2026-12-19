package gg.vape.module.render;

import gg.vape.event.EventHandler;
import gg.vape.mapping.MappedClasses;
import gg.vape.module.Category;
import gg.vape.module.Mod;
import gg.vape.module.render.pearl.PearlEspEnderPearlEntityWrapper;
import gg.vape.utils.render.OpenGlBackendHolder;
import gg.vape.utils.render.RenderUtil;
import gg.vape.utils.render.glu.GluSphere;
import gg.vape.value.BooleanValue;
import gg.vape.wrapper.impl.Minecraft;
import gg.vape.wrapper.impl.RenderManager;
import org.lwjgl.opengl.GL11;

public class Explosions
extends Mod {
    public final BooleanValue showBlastRing = BooleanValue.create(this, "Blast ring", true, "Shows the blast radius where blocks will be broken");


    public Explosions() {
        super("Explosions", 11534100, Category.RENDER, "Shows the explosion radius of TNT");
        this.addValue(this.showBlastRing);
    }
}
