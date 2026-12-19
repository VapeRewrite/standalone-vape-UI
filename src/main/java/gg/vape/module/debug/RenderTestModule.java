package gg.vape.module.debug;

import gg.vape.event.EventHandler;
import gg.vape.module.Category;
import gg.vape.module.Mod;
import gg.vape.utils.render.ItemIconRenderer;
import gg.vape.wrapper.impl.Item;
import gg.vape.wrapper.impl.ItemStack;

public class RenderTestModule
extends Mod {
    private static final String MODULE_NAME = "Render Test Module";

    public RenderTestModule() {
        super(MODULE_NAME, -1, Category.UTILITY);
    }
}
