package gg.vape.ui.click.frame.impl;

import gg.vape.ui.click.component.GuiClickListener;
import gg.vape.ui.click.frame.impl.SessionSpoofFrame;

public class SessionSpoofApplyClickHandler
implements GuiClickListener {
    final SessionSpoofFrame P;


    @Override
    public void onPrimaryClick() {
        if (SessionSpoofFrame.getActiveSession(this.P) != null) {
            this.P.resetSession();
        }
    }

    public SessionSpoofApplyClickHandler(SessionSpoofFrame sw_02) {
        this.P = sw_02;
    }
}

