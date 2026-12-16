package gg.vape.ui.click.frame.impl;

import gg.vape.module.Mod;
import gg.vape.ui.click.component.GuiClickListener;
import gg.vape.ui.click.frame.impl.ModuleCategoryFrameHeader;

public class ModuleCategoryFrameHeaderNextModuleClickHandler
implements GuiClickListener {
    private final Mod module;
    private final ModuleCategoryFrameHeader header;

    public ModuleCategoryFrameHeaderNextModuleClickHandler(ModuleCategoryFrameHeader moduleCategoryFrameHeader, Mod mod) {
        this.header = moduleCategoryFrameHeader;
        this.module = mod;
    }

    @Override
    public void onPrimaryClick() {
        ModuleCategoryFrame categoryFrame = ModuleCategoryFrameHeader.getCategoryFrame(this.header);
        categoryFrame.onModuleSelectionChanged(this.module);
        categoryFrame.getModuleComponent(this.module).expandValueComponents();
        categoryFrame.refreshLayoutAfterChildrenChange();
    }
}
