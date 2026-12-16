package gg.vape.ui.click.frame.impl;

import gg.vape.module.none.ClientSettings;
import gg.vape.ui.click.component.GuiKeyTypedListener;
import gg.vape.ui.click.frame.impl.ClientSettingsSearchFrame;
import gg.vape.ui.click.frame.impl.ClientSettingsSearchFrameHeader;

public class ClientSettingsSearchFrameHeaderInputChangeListener
implements GuiKeyTypedListener {
    private final ClientSettingsSearchFrameHeader searchHeader;
    private final ClientSettingsSearchFrame searchFrame;


    @Override
    public void onKeyTyped(char c, int n) {
        if (this.searchHeader.getPreviousQueryLength() != this.searchHeader.getSearchInput().getText().length()) {
            this.searchFrame.rebuildContent();
            ClientSettings.activeTooltips = null;
        }
        this.searchHeader.setPreviousQueryLength(this.searchHeader.getSearchInput().getText().length());
    }

    public ClientSettingsSearchFrameHeaderInputChangeListener(ClientSettingsSearchFrameHeader clientSettingsSearchFrameHeader, ClientSettingsSearchFrame clientSettingsSearchFrame) {
        this.searchHeader = clientSettingsSearchFrameHeader;
        this.searchFrame = clientSettingsSearchFrame;
    }
}
