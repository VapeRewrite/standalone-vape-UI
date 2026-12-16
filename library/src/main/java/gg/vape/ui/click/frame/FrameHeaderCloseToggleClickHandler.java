package gg.vape.ui.click.frame;

import gg.vape.ui.click.component.GuiClickListener;
import gg.vape.ui.click.frame.CloseableFrameHeaderComponent;
import gg.vape.ui.click.frame.CollapsibleFrame;
import gg.vape.ui.click.frame.Frame;

class FrameHeaderCloseToggleClickHandler
implements GuiClickListener {
    private final Frame targetFrame;
    private final CloseableFrameHeaderComponent header;

    FrameHeaderCloseToggleClickHandler(CloseableFrameHeaderComponent closeableFrameHeaderComponent, Frame frame) {
        this.header = closeableFrameHeaderComponent;
        this.targetFrame = frame;
    }

    @Override
    public void onPrimaryClick() {
        if (this.targetFrame instanceof CollapsibleFrame) {
            ((CollapsibleFrame)((Object)this.targetFrame)).toggleCollapseState();
            CloseableFrameHeaderComponent.setFrameExpanded(this.header, ((CollapsibleFrame)((Object)this.targetFrame)).isCollapseStateActive());
        }
    }

}

