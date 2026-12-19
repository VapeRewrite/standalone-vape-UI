package gg.vape.module.combat;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import gg.vape.Vape;
import gg.vape.config.ConfigJsonUtils;
import gg.vape.event.EventHandler;
import gg.vape.mapping.MappedClasses;
import gg.vape.module.Category;
import gg.vape.module.Mod;
import gg.vape.notification.NotificationType;
import gg.vape.unmap.NumberFormat;
import gg.vape.utils.MathUtil;
import gg.vape.utils.RotationUtil;
import gg.vape.utils.Vec3d;
import gg.vape.value.BooleanValue;
import gg.vape.value.NumberValue;
import gg.vape.wrapper.impl.EntityPlayerSP;
import gg.vape.wrapper.impl.ForgeVersion;
import gg.vape.wrapper.impl.Minecraft;
import gg.vape.wrapper.impl.Packet;
import gg.vape.wrapper.impl.PacketVelocityBridge;
import gg.vape.wrapper.impl.SPacketEntityVelocity;
import java.util.Random;

public class Velocity
extends Mod {
    private final BooleanValue kiteMode;
    private final BooleanValue waterCheck;
    private static final long COLOR_ID = 2393379545127256196L;
    private final NumberValue kiteVertical;
    private final NumberValue vertical;
    private final BooleanValue onlyWhenTargeting = BooleanValue.create(this, "Only when targeting", false, "Only reduce knockback while being face to face with opponent");
    private final NumberValue chance;
    private final NumberValue ticks;
    private final NumberValue horizontal;
    private final NumberValue kiteHorizontal;
    private final BooleanValue alwaysKite;

    public Velocity() {
        super("Velocity", (int)COLOR_ID, Category.UTILITY, "Reduces knockback taken");
        this.waterCheck = BooleanValue.create(this, "Water check", false, "Won't reduce knockback if in water");
        this.chance = NumberValue.createWithDescription(this, "Chance", "#", "%", 0.0, 40.0, 100.0, "Chance of reducing knockback");
        this.kiteMode = BooleanValue.create(this, "Kite mode", false, "Increases knockback while not facing opponent");
        this.alwaysKite = BooleanValue.create(this, "Always Kite", false, "Increase knockback regardless if not facing opponent");
        this.horizontal = NumberValue.create(this, "Horizontal", "#", "%", 0.0, 90.0, 100.0);
        this.vertical = NumberValue.create(this, "Vertical", "#", "%", 0.0, 100.0, 100.0);
        this.ticks = NumberValue.create(this, "Ticks", "#", "", 0.0, 1.0, 10.0, 1.0, "How many ticks to wait before activating\nDoes not delay Kite");
        this.kiteHorizontal = NumberValue.create(this, "Kite horizontal", "#", "%", 100.0, 120.0, 300.0);
        this.kiteVertical = NumberValue.create(this, "Kite vertical", "#", "%", 100.0, 120.0, 300.0);
        this.kiteMode.addDependentValues(this.kiteHorizontal, this.kiteVertical, this.alwaysKite);
        this.addValue(this.chance, this.horizontal, this.vertical, this.ticks, this.kiteMode, this.kiteHorizontal, this.kiteVertical, this.alwaysKite, this.onlyWhenTargeting, this.waterCheck);
        this.chance.setMaximumFractionDigits(0);
        this.vertical.setMaximumFractionDigits(0);
        this.horizontal.setMaximumFractionDigits(0);
    }
}
