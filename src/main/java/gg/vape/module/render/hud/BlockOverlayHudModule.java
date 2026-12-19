package gg.vape.module.render.hud;

import gg.vape.value.ColorValue;
import java.awt.Color;

public class BlockOverlayHudModule
extends HudModule {
    private final ColorValue overlayColor = ColorValue.create(this, "Overlay Color", new Color(255, 0, 0, 95));
    private final ColorValue outlineColor = ColorValue.create(this, "Outline Color", new Color(255, 0, 0, 200));

    public BlockOverlayHudModule() {
        super("Block Overlay", HudModuleGroup.GAME, "block_overlay");
        this.setSuffix("Highlights the block you're hovering by the specified color");
        this.addValue(this.overlayColor, this.outlineColor);
    }
}
