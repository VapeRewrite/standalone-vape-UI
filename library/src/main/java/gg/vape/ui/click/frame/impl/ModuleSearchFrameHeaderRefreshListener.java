package gg.vape.ui.click.frame.impl;

import gg.vape.ui.click.component.GuiRefreshListener;
import gg.vape.ui.click.frame.impl.ModuleSearchFrameHeader;

public class ModuleSearchFrameHeaderRefreshListener
implements GuiRefreshListener {
    private final ModuleSearchFrameHeader searchHeader;

    public ModuleSearchFrameHeaderRefreshListener(ModuleSearchFrameHeader moduleSearchFrameHeader) {
        this.searchHeader = moduleSearchFrameHeader;
    }

    @Override
    public void onRefresh() {
        this.searchHeader.collapseExpandedModules();
    }
}
