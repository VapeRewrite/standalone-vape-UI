package gg.vape.module.render.hud;

import gg.vape.event.EventHandler;
import gg.vape.module.render.hud.HudModule;
import gg.vape.module.render.hud.HudModuleGroup;
import gg.vape.utils.MutableColor;
import gg.vape.value.ColorValue;
import java.awt.Color;

public class BlockRenderColorOverrideHudModule
extends HudModule {
    private final ColorValue colorValue = ColorValue.create(this, "Color", new Color(255, 0, 0, 127));

    public BlockRenderColorOverrideHudModule() {
        super("Hit Color", HudModuleGroup.GAME, "hit_color_mod");
        this.setSuffix("Changes the color of damaged entities");
        this.addValue(this.colorValue);
    }
}
