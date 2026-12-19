package gg.vape.module.blatant;

import gg.vape.Vape;
import gg.vape.event.EventHandler;
import gg.vape.mapping.MappedClasses;
import gg.vape.module.Category;
import gg.vape.module.Mod;
import gg.vape.module.combat.Sprint;
import gg.vape.unmap.ItemLimitData;
import gg.vape.value.BooleanValue;
import gg.vape.value.LimitValue;
import gg.vape.wrapper.impl.EntityPlayerSP;
import gg.vape.wrapper.impl.Minecraft;
import gg.vape.wrapper.impl.Packet;
import gg.vape.wrapper.impl.SPacketEntityVelocity;

public class NoSlowdown
extends Mod {
    private final BooleanValue limitItems = BooleanValue.create(this, "Limit Items", false, "Limits to whitelisted items only.");
    private final LimitValue whitelist = LimitValue.create(this, "noslowdown-whitelist", "Whitelisted", LimitValue.ALLOW_LIST_COLOR, new ItemLimitData("swords"));
    private static final long MOD_ID = -7214429765927550220L;

    public NoSlowdown() {
        super("NoSlowdown", (int)MOD_ID, Category.HIDDEN, "Prevents slowing down when\nblocking or using items.");
        this.limitItems.addDependentValues(this.whitelist);
        this.addValue(this.limitItems, this.whitelist);
    }

}
