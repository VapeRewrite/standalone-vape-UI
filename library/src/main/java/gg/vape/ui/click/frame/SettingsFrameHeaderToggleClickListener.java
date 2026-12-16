package gg.vape.ui.click.frame;

import gg.vape.ui.click.component.GuiClickListener;
import gg.vape.ui.click.frame.SettingsFrameHeaderComponent;

class SettingsFrameHeaderToggleClickListener
implements GuiClickListener {
    private final SettingsFrameHeaderComponent header;

    SettingsFrameHeaderToggleClickListener(SettingsFrameHeaderComponent settingsFrameHeaderComponent) {
        this.header = settingsFrameHeaderComponent;
    }

    @Override
    public void onPrimaryClick() {
        this.header.getContainingFrame().setPinned(!this.header.getContainingFrame().isPinned());
    }

}

