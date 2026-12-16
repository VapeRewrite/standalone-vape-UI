package gg.vape.ui.click.frame;

import gg.vape.module.none.ClientSettings;
import gg.vape.ui.click.component.GuiClickListener;
import gg.vape.ui.click.frame.ClickGuiQuickActionsComponent;
import gg.vape.ui.click.frame.impl.ClientSettingsSearchFrame;
import gg.vape.ui.click.frame.impl.quickactions.QuickActionsFrame;

class ClickGuiQuickActionsFrameToggleClickHandler
implements GuiClickListener {
    private final ClickGuiQuickActionsComponent quickActionsComponent;


    @Override
    public void onPrimaryClick() {
        QuickActionsFrame quickActionsFrame = ClientSettings.getFrame(QuickActionsFrame.class);
        ClientSettingsSearchFrame clientSettingsSearchFrame = ClientSettings.getFrame(ClientSettingsSearchFrame.class);
        if (quickActionsFrame == null || clientSettingsSearchFrame == null) {
            return;
        }
        quickActionsFrame.setVisible(!quickActionsFrame.isVisible());
        if (quickActionsFrame.isVisible()) {
            quickActionsFrame.U();
            quickActionsFrame.setTransitionState(1);
        }
        quickActionsFrame.refreshLayoutAfterChildrenChange();
    }

    ClickGuiQuickActionsFrameToggleClickHandler(ClickGuiQuickActionsComponent clickGuiQuickActionsComponent) {
        this.quickActionsComponent = clickGuiQuickActionsComponent;
    }
}

