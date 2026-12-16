package gg.vape.ui.click.frame.impl;

import gg.vape.ui.click.component.GuiClickListener;
import gg.vape.ui.click.frame.impl.ClientSettingsFrame;

public class ClientSettingsFrameSortGuiClickHandler
implements GuiClickListener {
    private final ClientSettingsFrame settingsFrame;

    public ClientSettingsFrameSortGuiClickHandler(ClientSettingsFrame settingsFrame) {
        this.settingsFrame = settingsFrame;
    }

    @Override
    public void onPrimaryClick() {
        ClientSettingsFrame.sortActiveFrames(this.settingsFrame);
    }
}
