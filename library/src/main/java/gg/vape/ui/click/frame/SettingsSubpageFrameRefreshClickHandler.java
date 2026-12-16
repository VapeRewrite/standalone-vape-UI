package gg.vape.ui.click.frame;

import gg.vape.ui.click.component.GuiClickListener;
import gg.vape.ui.click.frame.SettingsSubpageFrame;

public class SettingsSubpageFrameRefreshClickHandler
implements GuiClickListener {
    private final SettingsSubpageFrame settingsFrame;

    public SettingsSubpageFrameRefreshClickHandler(SettingsSubpageFrame settingsFrame) {
        this.settingsFrame = settingsFrame;
    }

    @Override
    public void onPrimaryClick() {
        this.settingsFrame.toggleCollapseState();
    }
}
