package gg.vape.module.utility;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import gg.vape.Vape;
import gg.vape.config.ClientSettings;
import gg.vape.event.EventHandler;
import gg.vape.input.KeyBindingHelper;
import gg.vape.mapping.MappedClasses;
import gg.vape.module.Category;
import gg.vape.module.Mod;
import gg.vape.module.utility.inventory.InventoryActionModule;
import gg.vape.unmap.ModeOption;
import gg.vape.utils.ItemStackScoreUtil;
import gg.vape.utils.TimerUtil;
import gg.vape.value.BooleanValue;
import gg.vape.value.LimitValue;
import gg.vape.value.ModeValue;
import gg.vape.value.RandomValue;
import gg.vape.wrapper.impl.DamageSource;
import gg.vape.wrapper.impl.EnchantmentHelper;
import gg.vape.wrapper.impl.EntityPlayerSP;
import gg.vape.wrapper.impl.ForgeVersion;
import gg.vape.wrapper.impl.Item;
import gg.vape.wrapper.impl.ItemSplashPotion;
import gg.vape.wrapper.impl.ItemStack;
import gg.vape.wrapper.impl.KeyBinding;
import gg.vape.wrapper.impl.Minecraft;
import gg.vape.wrapper.impl.PotionEffect;
import gg.vape.wrapper.impl.PotionEntry;
import gg.vape.wrapper.impl.PotionRegistry;
import gg.vape.wrapper.impl.Slot;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Queue;

public class InvCleaner
extends Mod {
    private final RandomValue delay;
    private final LimitValue blacklisted;
    private final BooleanValue removeFood;
    private final BooleanValue openInventory;
    private final ModeValue activation;
    private final ModeOption toggleOption;
    private final BooleanValue bestItems;
    private final BooleanValue inventoryOnly;
    private final BooleanValue removeNegativePotions;
    private final ModeOption onKeyOption;
    private static final long MAGIC_ID = -3117147329120510770L;

    public InvCleaner() {
        super("InvCleaner", (int)MAGIC_ID, Category.INVENTORY, "Cleans blacklisted items from your inventory");
        this.delay = RandomValue.createWithIncrement(this, "Delay", "#", "", 1.0, 100.0, 120.0, 200.0, 1.0);
        this.bestItems = BooleanValue.create(this, "Best Items", true, "Keeps the best set of armor, sword, axe, pickaxe and bow");
        this.removeNegativePotions = BooleanValue.create(this, "Remove Negative Potions", true, "Will always throw out negative potions");
        this.removeFood = BooleanValue.create(this, "Remove Food", true, "Remove Food except for Golden Apples");
        this.openInventory = BooleanValue.create(this, "Open Inventory", true, "Opens your inventory when cleaning.");
        this.inventoryOnly = BooleanValue.create(this, "Inventory Only", true, "Only cleans while your inventory is open.");
        this.blacklisted = LimitValue.create(this, "invcleaner-blacklisted", "Blacklisted", LimitValue.BLOCK_LIST_COLOR, Collections.emptyList());
        this.onKeyOption = new ModeOption("On Key");
        this.toggleOption = new ModeOption("Toggle");
        this.activation = ModeValue.create((Object)this, "Activation", this.onKeyOption, this.onKeyOption, this.toggleOption);
        this.activation.addDependentValues(this.openInventory, this.inventoryOnly);
        this.activation.addActiveMode(this.openInventory, this.onKeyOption);
        this.activation.addActiveMode(this.inventoryOnly, this.toggleOption);
        this.addValue(this.activation, this.delay, this.openInventory, this.inventoryOnly, this.bestItems, this.removeNegativePotions, this.removeFood, this.blacklisted);
    }
}
