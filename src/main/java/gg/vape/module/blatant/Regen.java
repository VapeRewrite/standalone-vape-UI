package gg.vape.module.blatant;

import gg.vape.event.EventHandler;
import gg.vape.module.Category;
import gg.vape.module.Mod;
import gg.vape.value.NumberValue;
import gg.vape.wrapper.impl.C03PacketPlayer;
import gg.vape.wrapper.impl.EntityPlayerSP;
import gg.vape.wrapper.impl.Minecraft;

public class Regen
extends Mod {
    private static final long MOD_ID = 7642067290108205375L;
    private final NumberValue healthThreshold = NumberValue.create(this, "Health", "#.#", "", 0.5, 8.0, 10.0, 0.5, "Minimum health to regen at\nMay not bypass Anti-Cheats");

    public Regen() {
        super("Regen", (int)MOD_ID, Category.OTHER, "Regenerates health quicker.");
    }

}
