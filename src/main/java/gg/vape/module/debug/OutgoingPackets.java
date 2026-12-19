package gg.vape.module.debug;

import gg.vape.Vape;
import gg.vape.event.EventHandler;
import gg.vape.mapping.MappedClasses;
import gg.vape.module.Category;
import gg.vape.module.Mod;
import gg.vape.module.debug.rotation.RotationDebugSample;
import gg.vape.utils.MathUtil;
import gg.vape.utils.MutableFloatTriple;
import gg.vape.utils.Vec3d;
import gg.vape.utils.datas.DirectionalPosition;
import gg.vape.utils.render.GuiRenderPrimitives;
import gg.vape.utils.render.OpenGlBackendHolder;
import gg.vape.value.BooleanValue;
import gg.vape.wrapper.impl.C03PacketPlayer;
import gg.vape.wrapper.impl.CPacketPlayerBlockPlacement;
import gg.vape.wrapper.impl.Entity;
import gg.vape.wrapper.impl.EntityPlayerSP;
import gg.vape.wrapper.impl.ForgeVersion;
import gg.vape.wrapper.impl.GlStateManager;
import gg.vape.wrapper.impl.Minecraft;
import gg.vape.wrapper.impl.Packet;
import gg.vape.wrapper.impl.UseEntityPacketBridge;
import gg.vape.wrapper.impl.Vec3;
import gg.vape.wrapper.impl.Vec3i;
import gg.vape.wrapper.impl.WorldClient;
import java.awt.Color;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.util.ArrayList;
import java.util.function.ToDoubleFunction;
import org.lwjgl.opengl.GL11;

public class OutgoingPackets
extends Mod {
    private final BooleanValue logInteractions;
    private final BooleanValue logPlacements;
    private final BooleanValue logToFile;

    public OutgoingPackets() {
        super("OutgoingPackets", -256, Category.UTILITY, "");
        this.logToFile = BooleanValue.create(this, "Log to file", false);
        this.logInteractions = BooleanValue.create(this, "Interactions", false);
        this.logPlacements = BooleanValue.create(this, "Placements", false);
        this.addValue(this.logToFile, this.logInteractions, this.logPlacements);
    }
}
