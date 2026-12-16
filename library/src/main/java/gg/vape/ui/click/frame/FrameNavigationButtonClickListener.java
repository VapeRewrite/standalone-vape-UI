package gg.vape.ui.click.frame;

import gg.vape.module.none.ClientSettings;
import gg.vape.ui.click.component.GuiClickListener;
import gg.vape.ui.click.frame.FrameNavigationButtonComponent;

class FrameNavigationButtonClickListener
implements GuiClickListener {
    private final String frameName;
    private final FrameNavigationButtonComponent navigationButton;

    FrameNavigationButtonClickListener(FrameNavigationButtonComponent frameNavigationButtonComponent, String string) {
        this.navigationButton = frameNavigationButtonComponent;
        this.frameName = string;
    }


    @Override
    public void onPrimaryClick() {
        boolean expanded = !FrameNavigationButtonComponent.isExpanded(this.navigationButton);
        FrameNavigationButtonComponent.setExpandedState(this.navigationButton, expanded);
        FrameNavigationButtonComponent.getExpansionAnimation(this.navigationButton).J();
        ClientSettings.toggleCategoryFrame(this.frameName);
    }
}

