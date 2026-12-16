package gg.vape.ui.click.frame;

import gg.vape.ui.click.component.GuiClickListener;
import gg.vape.ui.click.frame.ToggleableFrameHeaderComponent;

class ToggleableFrameHeaderToggleClickHandler
implements GuiClickListener {
    private final ToggleableFrameHeaderComponent header;

    @Override
    public void onPrimaryClick() {
        boolean bl = !ToggleableFrameHeaderComponent.isExpanded(this.header);
        this.header.setExpanded(bl);
    }


    ToggleableFrameHeaderToggleClickHandler(ToggleableFrameHeaderComponent toggleableFrameHeaderComponent) {
        this.header = toggleableFrameHeaderComponent;
    }
}

