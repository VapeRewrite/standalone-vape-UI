package gg.vape.module.render;

import gg.vape.module.Category;
import gg.vape.module.Mod;
import gg.vape.unmap.ModeOption;
import gg.vape.value.BooleanValue;
import gg.vape.value.ModeValue;

public class Fullbright
extends Mod {
    private final BooleanValue fade;
    private final ModeOption gammaMode;
    private final ModeValue mode;
    private final ModeOption nightVisionMode = new ModeOption("Night Vision");

    public Fullbright() {
        super("Fullbright", -256, Category.RENDER);
        this.gammaMode = new ModeOption("Gamma");
        this.mode = ModeValue.create((Object)this, "Mode", this.nightVisionMode, this.nightVisionMode, this.gammaMode);
        this.fade = BooleanValue.create(this, "Fade", false, "Brightness changes will fade in or out");
        this.mode.addActiveMode(this.fade, this.gammaMode);
        this.addValue(this.mode, this.fade);
    }

}
