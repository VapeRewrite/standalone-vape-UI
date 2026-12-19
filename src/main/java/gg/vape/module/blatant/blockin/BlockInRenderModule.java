package gg.vape.module.blatant.blockin;

import gg.vape.Vape;
import gg.vape.event.EventHandler;
import gg.vape.event.EventPriority;
import gg.vape.module.Category;
import gg.vape.module.Mod;
import gg.vape.rotation.AdaptiveRotationController;
import gg.vape.rotation.MouseRotationController;
import gg.vape.rotation.RotationManager;
import gg.vape.utils.render.OpenGlBackendHolder;
import gg.vape.utils.render.RenderUtil;
import gg.vape.utils.render.RenderUtils;
import gg.vape.wrapper.impl.EntityPlayer;
import gg.vape.wrapper.impl.EntityPlayerSP;
import gg.vape.wrapper.impl.ForgeVersion;
import gg.vape.wrapper.impl.GameSettings;
import gg.vape.wrapper.impl.Minecraft;
import gg.vape.wrapper.impl.RenderManager;
import gg.vape.wrapper.impl.World;
import java.awt.Color;
import org.lwjgl.opengl.GL11;

public class BlockInRenderModule
extends Mod {
    private static final long MODULE_ID = 4400050581515796479L;

    public BlockInRenderModule() {
        super("Simulation", (int)MODULE_ID, Category.UTILITY);
    }
}
