package gg.vape.module.blatant;

import gg.vape.event.EventHandler;
import gg.vape.input.KeyboardInput;
import gg.vape.mapping.MappedClasses;
import gg.vape.module.Category;
import gg.vape.module.Mod;
import gg.vape.module.blatant.invwalk.InvWalkSettingsState;
import gg.vape.module.none.ClientSettings;
import gg.vape.utils.MathUtil;
import gg.vape.value.BooleanValue;
import gg.vape.wrapper.impl.EntityPlayerSP;
import gg.vape.wrapper.impl.GameSettings;
import gg.vape.wrapper.impl.Minecraft;
import java.awt.Color;
import gg.vape.event.impl.EventPreEntityUpdate;
import gg.vape.event.impl.EventPreMotion;

public class InvWalk
extends Mod {
    private final BooleanValue rotate;
    private final BooleanValue sneak;
    private final BooleanValue inventoryOnly = BooleanValue.create(this, "Inventory Only", false, "Only moves you when in inventory/pause screen.\nIgnores any chests/containers.");

    public InvWalk() {
        super("InvWalk", new Color(193, 113, 0).getRGB(), Category.OTHER, "Walk and look around in UI's\nUse arrow keys to look around\nDoes not bypass some anti-cheats!");
        this.sneak = BooleanValue.create(this, "Sneak", false, "Takes sneaking input");
        this.rotate = BooleanValue.create(this, "Rotate", false, "Rotates your head with the arrow keys.");
        this.addValue(this.inventoryOnly);
        this.addValue(this.sneak);
        this.addValue(this.rotate);
    }


    public boolean shouldHandleCurrentScreen() { return false; }
}
