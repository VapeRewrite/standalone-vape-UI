package gg.vape.module.blatant;

import gg.vape.event.EventHandler;
import gg.vape.mapping.MappedClasses;
import gg.vape.module.Category;
import gg.vape.module.Mod;
import gg.vape.unmap.ColorUtil;
import gg.vape.wrapper.impl.EntityPlayerSP;
import gg.vape.wrapper.impl.Minecraft;

public class PotionSaver
extends Mod {

    public PotionSaver() {
        super("PotionSaver", -256, Category.OTHER, "Saves your potion effect(s) duration when standing still");
    }
}
