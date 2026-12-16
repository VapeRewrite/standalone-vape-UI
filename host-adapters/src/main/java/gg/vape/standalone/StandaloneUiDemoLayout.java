package gg.vape.standalone;

import gg.vape.module.Category;
import gg.vape.ui.click.component.GuiComponent;
import gg.vape.ui.click.component.module.ModuleComponent;
import gg.vape.ui.click.frame.impl.ModuleCategoryFrame;

public final class StandaloneUiDemoLayout {
    private StandaloneUiDemoLayout() {
    }

    public static ModuleComponent compactSampleModuleRow(ModuleCategoryFrame frame) {
        for (GuiComponent component : frame.getChildren()) {
            if (component instanceof ModuleComponent) {
                ModuleComponent module = (ModuleComponent)component;
                if (module.getModule().getCategory() == Category.RENDER
                        && "Sample Toggle".equals(module.getModule().getName())) {
                    if (module.getModule() instanceof InertSampleMod) {
                        ((InertSampleMod)module.getModule()).addSampleSetting();
                        module.buildValueComponents();
                    }
                    module.setExplicitHeight(16.0);
                    module.setUseExplicitHeight(true);
                    return module;
                }
            }
        }
        return null;
    }
}
