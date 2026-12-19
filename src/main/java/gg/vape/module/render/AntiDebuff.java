package gg.vape.module.render;

import gg.vape.event.EventHandler;
import gg.vape.module.Category;
import gg.vape.module.Mod;
import gg.vape.value.BooleanValue;
import gg.vape.wrapper.impl.EntityPlayerSP;
import gg.vape.wrapper.impl.ForgeVersion;
import gg.vape.wrapper.impl.Potion;
import gg.vape.wrapper.impl.PotionEffect;
import gg.vape.wrapper.impl.PotionEntry;
import gg.vape.wrapper.impl.PotionRegistry;

public class AntiDebuff
extends Mod {
    private final BooleanValue removeEffects;
    private final BooleanValue removeNausea = BooleanValue.create(this, "Remove Nausea", true);
    private final BooleanValue removeBlindness = BooleanValue.create(this, "Remove Blindness", true);
    private final BooleanValue removeSlowness = BooleanValue.create(this, "Remove Slowness", true);

    public AntiDebuff() {
        super("AntiDebuff", -256, Category.RENDER, "Removes negative visual potion effects");
        this.removeEffects = BooleanValue.create(this, "Remove Effects", false, "Removes non-visual effects\nCan be detected by anti-cheat");
        this.addValue(this.removeNausea, this.removeBlindness, this.removeSlowness, this.removeEffects);
    }
}
