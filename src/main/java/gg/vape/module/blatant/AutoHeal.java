package gg.vape.module.blatant;

import gg.vape.Vape;
import gg.vape.config.ClientSettings;
import gg.vape.event.EventHandler;
import gg.vape.input.KeyBindingHelper;
import gg.vape.inventory.InventoryClick;
import gg.vape.mapping.MappedClasses;
import gg.vape.module.Category;
import gg.vape.module.Mod;
import gg.vape.unmap.ItemLimitData;
import gg.vape.unmap.ModeOption;
import gg.vape.utils.TimerUtil;
import gg.vape.value.BooleanValue;
import gg.vape.value.LimitValue;
import gg.vape.value.ModeValue;
import gg.vape.value.NumberValue;
import gg.vape.value.RandomValue;
import gg.vape.wrapper.impl.CPacketHeldItemChange;
import gg.vape.wrapper.impl.EntityPlayerSP;
import gg.vape.wrapper.impl.ForgeVersion;
import gg.vape.wrapper.impl.Item;
import gg.vape.wrapper.impl.ItemSplashPotion;
import gg.vape.wrapper.impl.ItemStack;
import gg.vape.wrapper.impl.KeyBinding;
import gg.vape.wrapper.impl.Minecraft;
import gg.vape.wrapper.impl.PlayerControllerMP;
import gg.vape.wrapper.impl.PotionEffect;
import gg.vape.wrapper.impl.PotionRegistry;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;

public class AutoHeal
extends Mod {
    private final ModeOption legitMode;
    private final BooleanValue replaceItems;
    private final NumberValue healthThreshold;
    private final ModeOption discardBowlsMode;
    private final ModeOption stackBowlsMode;
    private final LimitValue customHealingItems;
    private final BooleanValue useCustomItems;
    private final NumberValue useDelay;
    private final ModeOption throwBowlsMode;
    private final BooleanValue useResistancePotions;
    private final ModeValue useMode;
    private final BooleanValue inventoryOnly;
    private final ModeOption silentMode;
    private final NumberValue refillHotbarSlot;
    private final ModeValue bowlMode;
    private final BooleanValue useSoup = BooleanValue.create(this, "Soup", false, "Uses soups to heal.");
    private final RandomValue swapBackDelay;
    private final BooleanValue useRegenerationPotions;
    private final BooleanValue useSpeedPotions;
    private final BooleanValue usePotions;

    public AutoHeal() {
        super("AutoHeal", 0, 16711819, Category.HIDDEN, "Automatically heals for you when health is under threshold.");
        this.replaceItems = BooleanValue.create(this, "Replace", false, "Refills empty slots with healing items.");
        this.inventoryOnly = BooleanValue.create(this, "Inventory Only", false, "Only refills/crafts when your inventory is open.");
        this.usePotions = BooleanValue.create(this, "Potions", false, "Uses splash healing potions to heal.");
        this.useRegenerationPotions = BooleanValue.create(this, "Regen", true, "Uses regeneration potions when available.");
        this.useSpeedPotions = BooleanValue.create(this, "Speed", false, "Uses speed potions when available.");
        this.useResistancePotions = BooleanValue.create(this, "Resistance", false, "Uses resistance potions when available.");
        this.useCustomItems = BooleanValue.create(this, "Use Custom Items", false, "Uses other custom healing items.\nUses the same delay as soup/potion.");
        this.customHealingItems = LimitValue.create(this, "autoheal-customitems", "Healing Items", LimitValue.ALLOW_LIST_COLOR, new ItemLimitData("397:3"));
        this.throwBowlsMode = new ModeOption("Throw");
        this.stackBowlsMode = new ModeOption("Stack");
        this.discardBowlsMode = new ModeOption("None");
        this.bowlMode = ModeValue.create((Object)this, "Bowl Mode", this.stackBowlsMode,
                this.stackBowlsMode, this.throwBowlsMode, this.discardBowlsMode);
        this.silentMode = new ModeOption("Silent");
        this.legitMode = new ModeOption("Legit");
        this.useMode = ModeValue.create((Object)this, "Mode", this.legitMode, this.silentMode, this.legitMode);
        this.swapBackDelay = RandomValue.createWithDescription(this, "Swap Delay", "#", "ms", 0.0, 75.0, 125.0, 200.0, 5.0, "The delay between using the item and swapping back.");
        this.useDelay = NumberValue.create(this, "Delay", "#", "ms", 50.0, 500.0, 1000.0, 50.0, "The delay to wait before healing again.");
        this.healthThreshold = NumberValue.create((Object)this, "Health", "#", "HP", 1.0, 17.0, 20.0, 1.0);
        this.refillHotbarSlot = NumberValue.create(this, "Slot", "#", "", 1.0, 6.0, 9.0, 1.0, "The slot to fill a potion for autopot.");
        this.useMode.addModeDependentValues(this.silentMode, this.usePotions, this.bowlMode);
        this.useMode.addModeDependentValues(this.legitMode, this.swapBackDelay);
        this.useCustomItems.addDependentValues(this.customHealingItems);
        this.useSoup.addDependentValues(this.bowlMode);
        this.usePotions.addDependentValues(this.useRegenerationPotions, this.useSpeedPotions,
                this.useResistancePotions, this.refillHotbarSlot);
        this.addValue(this.useMode, this.useSoup, this.bowlMode, this.usePotions,
                this.useRegenerationPotions, this.useSpeedPotions, this.useResistancePotions,
                this.refillHotbarSlot, this.useCustomItems, this.customHealingItems,
                this.replaceItems, this.healthThreshold, this.useDelay, this.swapBackDelay);
    }
}
