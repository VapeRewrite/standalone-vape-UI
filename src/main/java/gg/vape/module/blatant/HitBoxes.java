package gg.vape.module.blatant;

import gg.vape.event.EventHandler;
import gg.vape.module.Category;
import gg.vape.module.Mod;
import gg.vape.value.NumberValue;
import gg.vape.wrapper.impl.AxisAlignedBB;
import gg.vape.wrapper.impl.Entity;
import gg.vape.wrapper.impl.ForgeVersion;
import gg.vape.wrapper.impl.Minecraft;
import gg.vape.wrapper.impl.UseEntityPacketBridge;
import gg.vape.wrapper.impl.Vec3;
import gg.vape.event.impl.EventPacketSend;

public class HitBoxes
extends Mod {
    private final NumberValue expandAmount = NumberValue.create((Object)this, "Expand amount", "#.##", "", 0.0, 0.35, 1.0, 0.01);
    private static final long MODULE_ID = -170962805321564187L;

    public HitBoxes() {
        super("HitBoxes", (int)MODULE_ID, Category.OTHER, "Expands entities hitboxes");
        this.addValue(this.expandAmount);
    }


    public float getExpansionAmount() { return 0.0f; }
}
