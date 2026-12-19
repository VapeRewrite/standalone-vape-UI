package gg.vape.standalone;

import gg.vape.module.Category;
import gg.vape.module.Mod;
import gg.vape.ui.click.component.GuiComponent;
import gg.vape.ui.click.component.module.ModuleComponent;
import gg.vape.ui.click.frame.impl.ModuleCategoryFrame;

public final class StandaloneUiDemoLayout {
    private StandaloneUiDemoLayout() {
    }

    public static ModuleComponent compactModuleRow(ModuleCategoryFrame frame, Class<? extends Mod> moduleType) {
        for (GuiComponent component : frame.getChildren()) {
            if (component instanceof ModuleComponent) {
                ModuleComponent module = (ModuleComponent)component;
                if (module.getModule().getCategory() == Category.RENDER
                        && module.getModule().getClass().equals(moduleType)) {
                    module.setExplicitHeight(16.0);
                    module.setUseExplicitHeight(true);
                    return module;
                }
            }
        }
        return null;
    }
}
