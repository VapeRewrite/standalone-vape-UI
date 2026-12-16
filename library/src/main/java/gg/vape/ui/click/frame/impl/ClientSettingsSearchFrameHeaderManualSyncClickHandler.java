package gg.vape.ui.click.frame.impl;

import gg.vape.Vape;
import gg.vape.ui.click.component.GuiClickListener;
import gg.vape.ui.click.frame.impl.ClientSettingsSearchFrameHeader;

class ClientSettingsSearchFrameHeaderManualSyncClickHandler
implements GuiClickListener {
    private final ClientSettingsSearchFrameHeader searchHeader;

    @Override
    public void onPrimaryClick() {
        Vape.INSTANCE.getSyncThread().requestSave();
        this.searchHeader.getManualSyncButton().setVisible(false);
    }

    ClientSettingsSearchFrameHeaderManualSyncClickHandler(ClientSettingsSearchFrameHeader clientSettingsSearchFrameHeader) {
        this.searchHeader = clientSettingsSearchFrameHeader;
    }
}
