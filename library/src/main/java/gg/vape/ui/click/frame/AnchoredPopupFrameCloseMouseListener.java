package gg.vape.ui.click.frame;

import gg.vape.module.none.ClientSettings;
import gg.vape.ui.click.GuiMouseListener;
import gg.vape.ui.click.MouseClickButton;
import gg.vape.ui.click.frame.AnchoredPopupFrame;
import java.awt.Point;

class AnchoredPopupFrameCloseMouseListener
implements GuiMouseListener {
    private final AnchoredPopupFrame popupFrame;


    AnchoredPopupFrameCloseMouseListener(AnchoredPopupFrame anchoredPopupFrame) {
        this.popupFrame = anchoredPopupFrame;
    }

    @Override
    public void onMouseClick(Point point, MouseClickButton uA) {
        ClientSettings.removePopup(this.popupFrame);
        Runnable closeCallback = this.popupFrame.getCloseCallback();
        if (closeCallback != null) {
            closeCallback.run();
        }
    }
}

