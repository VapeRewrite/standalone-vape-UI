package gg.vape.module.utility;

import gg.vape.Vape;
import gg.vape.config.ClientSettings;
import gg.vape.event.EventHandler;
import gg.vape.input.KeyBindingHelper;
import gg.vape.inventory.InventoryClick;
import gg.vape.mapping.ItemMappingEntry;
import gg.vape.mapping.MappedClasses;
import gg.vape.module.Category;
import gg.vape.module.Mod;
import gg.vape.module.utility.inventory.InventoryActionGuard;
import gg.vape.module.utility.inventory.InventoryActionModule;
import gg.vape.utils.ItemStackScoreUtil;
import gg.vape.utils.TimerUtil;
import gg.vape.value.BooleanValue;
import gg.vape.value.RandomValue;
import gg.vape.wrapper.impl.EntityPlayerSP;
import gg.vape.wrapper.impl.ForgeVersion;
import gg.vape.wrapper.impl.Item;
import gg.vape.wrapper.impl.ItemStack;
import gg.vape.wrapper.impl.KeyBinding;
import gg.vape.wrapper.impl.Minecraft;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;

public class AutoArmor
extends Mod {
    private final BooleanValue inventoryOnly;
    private final BooleanValue dropEquipped;
    private final RandomValue delay;
    private final BooleanValue checkDurability;
    private final BooleanValue combatCheck;
    private static final long MAGIC_ID = -516952979702363148L;
    private final BooleanValue openInventory = BooleanValue.create(this, "Open inventory", true, "Opens your inventory when you can equip armor");

    public AutoArmor() {
        super("AutoArmor", (int)MAGIC_ID, Category.INVENTORY, "Automatically equips armor when needed.");
        this.inventoryOnly = BooleanValue.create(this, "Inventory only", true, "Only equip armor when in inventory");
        this.checkDurability = BooleanValue.create(this, "Check durability", true, "Always puts on the armor with the highest durability");
        this.dropEquipped = BooleanValue.create(this, "Drop equipped", false, "Drops worse equipped armor for better armor when active");
        this.combatCheck = BooleanValue.create(this, "Combat check", false, "Won't equip armor while in combat");
        this.delay = RandomValue.createWithIncrement(this, "Delay", "#", "", 1.0, 100.0, 120.0, 200.0, 1.0);
        this.addValue(this.openInventory, this.inventoryOnly, this.checkDurability, this.dropEquipped, this.combatCheck, this.delay);
    }
}
