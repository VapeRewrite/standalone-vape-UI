package gg.vape.module.world.fakelag;

import gg.vape.event.EventHandler;
import gg.vape.event.EventPriority;
import gg.vape.mapping.MappedClasses;
import gg.vape.module.Mod;
import gg.vape.module.SubModule;
import gg.vape.combat.AttackPacketTimingTracker;
import gg.vape.module.control.PrimaryActionControlClaim;
import gg.vape.module.control.SharedModuleControlClaims;
import gg.vape.module.world.FakeLag;
import gg.vape.utils.SleepUtil;
import gg.vape.utils.network.PacketDispatchGuard;
import gg.vape.wrapper.impl.Entity;
import gg.vape.wrapper.impl.EntityLivingBase;
import gg.vape.wrapper.impl.Minecraft;
import gg.vape.wrapper.impl.NetHandlerPlayClientImpl;
import gg.vape.wrapper.impl.Packet;
import gg.vape.wrapper.impl.UseEntityPacketBridge;
import java.util.LinkedList;
import java.util.Queue;
import java.util.concurrent.ThreadLocalRandom;
import java.util.concurrent.atomic.AtomicBoolean;

public class LegacyFakeLagCombatPacketQueueMode
extends SubModule<FakeLag> {
    public LegacyFakeLagCombatPacketQueueMode(Mod parent, String name) {
        super(parent, name);
    }

    @Override
    public String getDetailedSuffix() {
        String suffix = "Repel " + ((FakeLag)this.getParent()).delay.getDisplayValue() + "ms";
        return suffix;
    }
}
