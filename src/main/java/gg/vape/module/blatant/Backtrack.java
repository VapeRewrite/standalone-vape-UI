package gg.vape.module.blatant;

import gg.vape.event.EventHandler;
import gg.vape.event.EventPriority;
import gg.vape.mapping.MappedClasses;
import gg.vape.module.Category;
import gg.vape.module.Mod;
import gg.vape.module.blatant.backtrack.BacktrackPacketQueueEntry;
import gg.vape.module.blatant.backtrack.BacktrackPacketReplayState;
import gg.vape.module.blatant.backtrack.BacktrackPacketState;
import gg.vape.utils.datas.PlayerLocationSnapshot;
import gg.vape.utils.network.PacketDispatchGuard;
import gg.vape.utils.render.RenderUtil;
import gg.vape.value.BooleanValue;
import gg.vape.value.ColorValue;
import gg.vape.value.RandomValue;
import gg.vape.wrapper.impl.Entity;
import gg.vape.wrapper.impl.EntityLivingBase;
import gg.vape.wrapper.impl.EntityPlayerSP;
import gg.vape.wrapper.impl.ForgeVersion;
import gg.vape.wrapper.impl.GlStateManager;
import gg.vape.wrapper.impl.Minecraft;
import gg.vape.wrapper.impl.NetHandlerPlayClientImpl;
import gg.vape.wrapper.impl.NetworkPlayerInfo;
import gg.vape.wrapper.impl.Packet;
import gg.vape.wrapper.impl.RenderManager;
import gg.vape.wrapper.impl.SEntityPacket;
import gg.vape.wrapper.impl.SPacketEntity;
import gg.vape.wrapper.impl.SPacketEntityTeleport;
import gg.vape.wrapper.impl.SPacketEntityVelocity;
import gg.vape.wrapper.impl.WorldClient;
import java.awt.Color;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.lwjgl.opengl.GL11;

public class Backtrack
extends Mod {
    private final BooleanValue renderServerPosition;
    public final RandomValue latency = RandomValue.create(this, "Latency", "#", "ms", 0.0, 50.0, 100.0, 500.0);
    private final ColorValue renderColor;

    public Backtrack() {
        super("BackTrack", -57312, Category.UTILITY);
        this.renderServerPosition = BooleanValue.create(this, "Render server pos", true);
        this.renderColor = ColorValue.createWithAlpha(this, "Color", new Color(5, 134, 105), 100);
        this.renderServerPosition.addDependentValues(this.renderColor);
        this.addValue(this.latency, this.renderServerPosition, this.renderColor);
    }
}
