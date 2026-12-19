package gg.vape.module.blatant;

import gg.vape.Vape;
import gg.vape.event.EventHandler;
import gg.vape.module.Category;
import gg.vape.module.Mod;
import gg.vape.value.BooleanValue;
import gg.vape.value.NumberValue;
import gg.vape.wrapper.impl.BlockPos;
import gg.vape.wrapper.impl.EntityPlayerSP;
import gg.vape.wrapper.impl.GameSettings;
import gg.vape.wrapper.impl.Material;
import gg.vape.wrapper.impl.Minecraft;
import gg.vape.wrapper.impl.PotionRegistry;

public class LongJump
extends Mod {
    private static final long MODULE_ID = 3997974486500807233L;
    private final BooleanValue autoDisable;
    private final NumberValue boost = NumberValue.create(this, "Boost", "#.#", "", 3.0, 4.1, 5.0);

    public LongJump() {
        super("LongJump", (int)MODULE_ID, Category.OTHER, "Does not work on a advanced anti-cheat servers.");
        this.autoDisable = BooleanValue.create(this, "Toggle", true, "Toggles off after touching the ground.");
        this.addValue(this.boost, this.autoDisable);
    }
}
