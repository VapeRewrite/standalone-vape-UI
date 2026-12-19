package gg.vape.module.render;

import gg.vape.module.Category;
import gg.vape.module.Mod;
import gg.vape.value.BooleanValue;
import java.awt.Color;

public class BedPlates
extends Mod {
    private final BooleanValue showDistance = BooleanValue.create(this, "Show distance", true);

    public BedPlates() {
        super("BedPlates", new Color(245, 0, 37).getRGB(), Category.RENDER, "Shows block types around beds");
        this.addValue(this.showDistance);
    }
}
