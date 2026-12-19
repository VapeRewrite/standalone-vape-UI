package gg.vape.module.combat;

import gg.vape.event.EventHandler;
import gg.vape.mapping.MappedClasses;
import gg.vape.module.Category;
import gg.vape.module.Mod;
import gg.vape.unmap.ItemLimitData;
import gg.vape.value.LimitValue;
import gg.vape.wrapper.impl.CPacketPlayerDigging;
import gg.vape.wrapper.impl.Minecraft;
import gg.vape.wrapper.impl.Packet;

public class BlockHit
extends Mod {
    public final LimitValue allowedItems = LimitValue.create(this, "noitemrelease-alloweditems", "Allowed items", LimitValue.ALLOW_LIST_COLOR, new ItemLimitData("swords"), new ItemLimitData("food"), new ItemLimitData("potions"));
    private static final long MODULE_ID = -2073545794591715018L;


    public BlockHit() {
        super("NoItemRelease", (int)MODULE_ID, Category.OTHER);
        this.addValue(this.allowedItems);
    }
}
