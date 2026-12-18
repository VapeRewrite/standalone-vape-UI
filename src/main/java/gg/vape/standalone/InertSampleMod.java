package gg.vape.standalone;

import gg.vape.module.Category;
import gg.vape.module.Mod;
import gg.vape.value.BooleanValue;

public final class InertSampleMod extends Mod {
    private BooleanValue sampleSetting;

    public InertSampleMod() {
        super("Sample Toggle", 0, Category.RENDER, "Standalone UI sample data");
    }

    public void addSampleSetting() {
        if (this.sampleSetting != null) {
            return;
        }
        this.sampleSetting = BooleanValue.create(this, "Sample setting", true);
        this.addValue(this.sampleSetting);
    }
}
