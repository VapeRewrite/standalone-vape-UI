package gg.vape.ui.click.frame;

import gg.vape.ui.click.component.GuiClickListener;
import gg.vape.ui.click.frame.CollapsibleFrame;
import gg.vape.ui.click.frame.Frame;
import gg.vape.ui.click.frame.SettingsFrameHeaderComponent;

class SettingsFrameHeaderCollapseClickListener
implements GuiClickListener {
    private final SettingsFrameHeaderComponent header;
    private final Frame targetFrame;


    @Override
    public void onPrimaryClick() {
        if (this.targetFrame instanceof CollapsibleFrame) {
            ((CollapsibleFrame)((Object)this.targetFrame)).toggleCollapseState();
        }
    }

    SettingsFrameHeaderCollapseClickListener(SettingsFrameHeaderComponent settingsFrameHeaderComponent, Frame frame) {
        this.header = settingsFrameHeaderComponent;
        this.targetFrame = frame;
    }
}

