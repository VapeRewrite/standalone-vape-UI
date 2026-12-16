package gg.vape.ui.click.frame.impl;

import gg.vape.ui.click.component.GuiClickListener;
import gg.vape.ui.click.frame.impl.ClientSettingsFrame;

public class ClientSettingsFrameResetGuiLayoutClickHandler
implements GuiClickListener {
    private final ClientSettingsFrame settingsFrame;

    @Override
    public void onPrimaryClick() {
        this.settingsFrame.resetGuiPositions();
    }

    public ClientSettingsFrameResetGuiLayoutClickHandler(ClientSettingsFrame settingsFrame) {
        this.settingsFrame = settingsFrame;
    }
}
