package gg.vape.ui.click.frame.impl;

import gg.vape.ui.click.component.GuiClickListener;
import gg.vape.ui.click.frame.impl.ModuleCategoryFrame;
import gg.vape.ui.click.frame.impl.ModuleCategoryFrameHeader;

public class ModuleCategoryFrameHeaderCollapseToggleClickHandler
implements GuiClickListener {
    private final ModuleCategoryFrame categoryFrame;
    private final ModuleCategoryFrameHeader header;

    @Override
    public void onPrimaryClick() {
        this.categoryFrame.toggleCollapseState();
    }

    public ModuleCategoryFrameHeaderCollapseToggleClickHandler(ModuleCategoryFrameHeader moduleCategoryFrameHeader, ModuleCategoryFrame moduleCategoryFrame) {
        this.header = moduleCategoryFrameHeader;
        this.categoryFrame = moduleCategoryFrame;
    }
}
