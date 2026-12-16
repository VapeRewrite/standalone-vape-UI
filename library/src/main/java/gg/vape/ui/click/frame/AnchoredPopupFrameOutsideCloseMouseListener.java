package gg.vape.ui.click.frame;

import gg.vape.module.none.ClientSettings;
import gg.vape.ui.click.GuiMouseListener;
import gg.vape.ui.click.MouseClickButton;
import gg.vape.ui.click.component.GuiComponent;
import gg.vape.ui.click.frame.AnchoredPopupFrame;
import java.awt.Point;

class AnchoredPopupFrameOutsideCloseMouseListener
implements GuiMouseListener {
    private final GuiComponent anchorComponent;
    private final AnchoredPopupFrame popupFrame;

    @Override
    public void onMouseClick(Point point, MouseClickButton mouseClickButton) {
        if (!this.popupFrame.isHovered() && !this.anchorComponent.isHovered()) {
            ClientSettings.removePopup(this.popupFrame);
            Runnable closeCallback = this.popupFrame.getCloseCallback();
            if (closeCallback != null) {
                closeCallback.run();
            }
        }
    }

    AnchoredPopupFrameOutsideCloseMouseListener(AnchoredPopupFrame anchoredPopupFrame, GuiComponent guiComponent) {
        this.popupFrame = anchoredPopupFrame;
        this.anchorComponent = guiComponent;
    }

}

