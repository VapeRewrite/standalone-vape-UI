package gg.vape.module.blatant;

import gg.vape.Vape;
import gg.vape.config.ClientSettings;
import gg.vape.event.EventHandler;
import gg.vape.event.EventPriority;
import gg.vape.mapping.MappedClasses;
import gg.vape.module.Category;
import gg.vape.module.Mod;
import gg.vape.unmap.ModeOption;
import gg.vape.unmap.ModeSelection;
import gg.vape.utils.Vec3d;
import gg.vape.utils.network.PacketDispatchTask;
import gg.vape.utils.render.GuiRenderPrimitives;
import gg.vape.utils.render.OpenGlBackendHolder;
import gg.vape.utils.render.RenderUtil;
import gg.vape.value.BooleanValue;
import gg.vape.value.ModeValue;
import gg.vape.value.NumberValue;
import gg.vape.wrapper.impl.EntityOtherPlayerMP;
import gg.vape.wrapper.impl.EntityPlayerSP;
import gg.vape.wrapper.impl.ForgeVersion;
import gg.vape.wrapper.impl.GuiScreen;
import gg.vape.wrapper.impl.Minecraft;
import gg.vape.wrapper.impl.Packet;
import gg.vape.wrapper.impl.RenderManager;
import java.awt.Color;
import java.util.List;
import java.util.Queue;
import java.util.UUID;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.CopyOnWriteArrayList;
import org.lwjgl.opengl.GL11;

public class DiscardedBlink
extends Mod {
    private final ModeOption bidirectionalMode;
    private final ModeValue packetType;
    private final BooleanValue breadcrumbs;
    private final BooleanValue autoSend;
    private final ModeValue directionMode;
    private final BooleanValue spawnFakePlayer;
    private final NumberValue sendThreshold;
    private final ModeOption allPacketsMode;
    private final ModeOption outgoingOnlyMode = new ModeOption("Outgoing only");
    private static final long MODULE_ID = -1017515784348886721L;
    private final ModeOption movementOnlyMode;

    public DiscardedBlink() {
        super("Blink", (int)MODULE_ID, Category.UTILITY, "Chokes packets until disabled.");
        this.bidirectionalMode = new ModeOption("Bi-directional");
        this.directionMode = ModeValue.create((Object)this, "Direction", "Outgoing only - only chokes packets that you're sending\nBi-directional - additionally chokes incoming packets from the server", (ModeSelection)this.outgoingOnlyMode, this.outgoingOnlyMode, this.bidirectionalMode);
        this.allPacketsMode = new ModeOption("All");
        this.movementOnlyMode = new ModeOption("Movement only");
        this.packetType = ModeValue.create((Object)this, "Type", "All - chokes all packets of all types\nMovement only - Only chokes movement related packets", (ModeSelection)this.allPacketsMode, this.allPacketsMode, this.movementOnlyMode);
        this.breadcrumbs = BooleanValue.create(this, "Breadcrumbs", false, "Drops breadcrumbs in case you forgot where you came from.");
        this.spawnFakePlayer = BooleanValue.create(this, "Spawn fake", false, "Spawns a fake player where you started/are on the servers side.");
        this.autoSend = BooleanValue.create(this, "Auto send", false, "Automatically sends packets after a limit is reached");
        this.sendThreshold = NumberValue.create(this, "Send threshold", "#", "", 0.0, 50.0, 100.0, 1.0, "Allows you to choke your packets for a custom set limit.\nAfter the limit is reached, all packets will be sent.\nNOTE: 0 = No Limit");
        this.autoSend.addDependentValues(this.sendThreshold);
        this.addValue(this.directionMode, this.packetType, this.breadcrumbs,
                this.spawnFakePlayer, this.autoSend, this.sendThreshold);
    }
}
