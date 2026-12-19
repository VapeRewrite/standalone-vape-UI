package gg.vape.module.blatant;

import gg.vape.Vape;
import gg.vape.event.EventHandler;
import gg.vape.manager.ModManager;
import gg.vape.mapping.MappedClasses;
import gg.vape.module.Category;
import gg.vape.module.Mod;
import gg.vape.module.render.Freecam;
import gg.vape.utils.TimerUtil;
import gg.vape.value.BooleanValue;
import gg.vape.value.NumberValue;
import gg.vape.wrapper.impl.Block;
import gg.vape.wrapper.impl.Blocks;
import gg.vape.wrapper.impl.EntityPlayerSP;
import gg.vape.wrapper.impl.Minecraft;
import gg.vape.wrapper.impl.MovementInput;
import gg.vape.wrapper.impl.World;

public class AntiFall
extends Mod {
    private final BooleanValue ignoreWhileSpeedEnabled = BooleanValue.create(this, "Speed Check", false, "Ignore falling when Speed is enabled.");
    private final NumberValue fallDistance = NumberValue.createWithDescription(this, "Fall Dist", "#.#", "m", 0.1, 2.0, 5.0, "The amount of blocks to fall before attempting to lag back.");

    public AntiFall() {
        super("AntiFall", 16028225, Category.OTHER, "Helps you with your Parkinson's\nPrevents you from falling into the void.");
        this.addValue(this.ignoreWhileSpeedEnabled, this.fallDistance);
    }
}
