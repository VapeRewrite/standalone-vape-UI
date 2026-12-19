package gg.vape.module.render.hud;

public class InventoryBlurHudModule
extends HudModule {
    public InventoryBlurHudModule() {
        super("Inventory Blur", HudModuleGroup.GAME, "inventory_blur");
        this.setSuffix("Blurs the background while in an inventory");
    }
}
