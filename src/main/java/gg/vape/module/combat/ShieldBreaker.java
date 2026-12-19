package gg.vape.module.combat;

import gg.vape.event.Event;
import gg.vape.event.EventHandler;
import gg.vape.event.EventPriority;
import gg.vape.input.AttackKeyController;
import gg.vape.mapping.MappedClasses;
import gg.vape.module.Category;
import gg.vape.module.Mod;
import gg.vape.rotation.RotationManager;
import gg.vape.utils.ItemStackScoreUtil;
import gg.vape.utils.RotationUtil;
import gg.vape.value.BooleanValue;
import gg.vape.value.NumberValue;
import gg.vape.wrapper.impl.Entity;
import gg.vape.wrapper.impl.EntityOtherPlayerMP;
import gg.vape.wrapper.impl.EntityPlayerSP;
import gg.vape.wrapper.impl.InventoryPlayer;
import gg.vape.wrapper.impl.ItemStack;
import gg.vape.wrapper.impl.Minecraft;
import gg.vape.wrapper.impl.RayTraceResult;

public class ShieldBreaker extends Mod {
    private static final long MODULE_ID = -7666507152973844354L;

    private final NumberValue swapDelay;
    private final BooleanValue autoSwitchBack;
    private final NumberValue swapBackDelay;

    public ShieldBreaker() {
        super("ShieldBreaker", (int)MODULE_ID, Category.COMBAT,
                "Swaps to an axe when attacking a player with a raised shield");
        this.swapDelay = NumberValue.create(
                this, "Swap delay", "#", "tick", 0.0, 5.0, 20.0, 1.0);
        this.autoSwitchBack = BooleanValue.create(this, "Auto swap back", true, "Sweeping back to the original slot");
        this.swapBackDelay = NumberValue.create(
                this, "Swap back delay", "#", "tick", 0.0, 5.0, 20.0, 1.0,
                "Delay between attacking and sweeping back to the original slot");
        this.swapDelay.setMaximumFractionDigits(0);
        this.swapBackDelay.setMaximumFractionDigits(0);
        this.autoSwitchBack.addDependentValues(this.swapBackDelay);
        this.addValue(this.swapDelay, this.autoSwitchBack, this.swapBackDelay);
    }
}
