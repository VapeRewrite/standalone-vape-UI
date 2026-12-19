package gg.vape.module.combat;

import gg.vape.event.EventHandler;
import gg.vape.event.EventPriority;
import gg.vape.module.Category;
import gg.vape.module.Mod;
import gg.vape.combat.AttackPacketTimingTracker;
import gg.vape.module.control.SecondaryActionControlClaim;
import gg.vape.module.control.SharedModuleControlClaims;
import gg.vape.utils.MathUtil;
import gg.vape.utils.RotationUtil;
import gg.vape.utils.network.PacketDispatchGuard;
import gg.vape.value.BooleanValue;
import gg.vape.value.NumberValue;
import gg.vape.value.RandomValue;
import gg.vape.wrapper.impl.Entity;
import gg.vape.wrapper.impl.EntityLivingBase;
import gg.vape.wrapper.impl.EntityPlayerSP;
import gg.vape.wrapper.impl.Minecraft;
import gg.vape.wrapper.impl.NetHandlerPlayClientImpl;
import gg.vape.wrapper.impl.Packet;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Random;

public class KnockbackDelay
extends Mod {
    private static final long MODULE_ID = 6243151782707490976L;
    private final RandomValue airDelay;
    private final NumberValue chance;
    private final RandomValue groundDelay;
    private final BooleanValue waterCheck;

    public KnockbackDelay() {
        super("KnockbackDelay", (int)MODULE_ID, Category.UTILITY, "Delays incoming knockback packets");
        this.chance = NumberValue.createWithDescription(this, "Chance", "#", "%", 0.0, 40.0, 100.0, "Chance of delaying knockback");
        this.airDelay = RandomValue.create(this, "Air delay", "#", "", 0.0, 50.0, 100.0, 500.0);
        this.groundDelay = RandomValue.create(this, "Ground delay", "#", "", 0.0, 200.0, 250.0, 500.0);
        this.waterCheck = BooleanValue.create(this, "Water check", false, "Won't delay knockback if in water");
        this.addValue(this.chance, this.airDelay, this.groundDelay, this.waterCheck);
        this.chance.setMaximumFractionDigits(0);
    }
}
