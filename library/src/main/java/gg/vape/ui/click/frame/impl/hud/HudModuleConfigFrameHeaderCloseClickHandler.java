package gg.vape.ui.click.frame.impl.hud;

import gg.vape.ui.click.component.GuiClickListener;
import gg.vape.ui.click.frame.impl.hud.HudModuleConfigFrame;
import gg.vape.ui.click.frame.impl.hud.HudModuleConfigFrameHeaderComponent;

class HudModuleConfigFrameHeaderCloseClickHandler
implements GuiClickListener {
    private final HudModuleConfigFrame configFrame;

    @Override
    public void onPrimaryClick() {
        if (this.configFrame.isClosing()) {
            return;
        }
        if (this.configFrame.isVisible()) {
            this.configFrame.beginClosing();
            this.configFrame.U();
        }
    }

    HudModuleConfigFrameHeaderCloseClickHandler(HudModuleConfigFrameHeaderComponent hudModuleConfigFrameHeaderComponent, HudModuleConfigFrame hudModuleConfigFrame) {
        this.configFrame = hudModuleConfigFrame;
    }

}

