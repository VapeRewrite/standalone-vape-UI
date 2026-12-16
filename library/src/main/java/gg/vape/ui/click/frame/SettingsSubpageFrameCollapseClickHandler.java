package gg.vape.ui.click.frame;

import gg.vape.ui.click.component.GuiClickListener;
import gg.vape.ui.click.frame.SettingsSubpageFrame;

public class SettingsSubpageFrameCollapseClickHandler
implements GuiClickListener {
    private final SettingsSubpageFrame settingsFrame;

    @Override
    public void onPrimaryClick() {
        this.settingsFrame.toggleSettingsNavigation();
    }

    public SettingsSubpageFrameCollapseClickHandler(SettingsSubpageFrame settingsFrame) {
        this.settingsFrame = settingsFrame;
    }
}
