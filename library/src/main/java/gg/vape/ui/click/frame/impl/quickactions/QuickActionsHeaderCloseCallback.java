package gg.vape.ui.click.frame.impl.quickactions;

import gg.vape.ui.click.component.GuiClickListener;
import gg.vape.ui.click.frame.impl.quickactions.QuickActionsFrame;

public class QuickActionsHeaderCloseCallback
implements GuiClickListener {
    private final QuickActionsFrame quickActionsFrame;

    @Override
    public void onPrimaryClick() {
        this.quickActionsFrame.setTransitionState(3);
    }

    public QuickActionsHeaderCloseCallback(QuickActionsFrame sz_02) {
        this.quickActionsFrame = sz_02;
    }
}
