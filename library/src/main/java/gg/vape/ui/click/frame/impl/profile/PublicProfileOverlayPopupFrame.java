package gg.vape.ui.click.frame.impl.profile;

import gg.vape.ui.click.component.GuiComponent;
import gg.vape.ui.click.component.PanelComponent;
import gg.vape.ui.click.frame.PopupFrame;
import gg.vape.ui.click.frame.impl.profile.PublicProfileOverlayCloseClickHandler;
import gg.vape.ui.click.frame.impl.profile.PublicProfileOverlayOutsideClickCloseHandler;
import java.awt.Color;

public class PublicProfileOverlayPopupFrame
extends PopupFrame {
    private final GuiComponent overlayContent;
    private int offsetY = 0;
    private int offsetX = 0;
    private final PanelComponent overlayContainer = (PanelComponent)this.getPopupContentComponent();
    private boolean closeOnOutsideClick = false;

    public boolean X$src$Z$n2tvta() {
        return this.closeOnOutsideClick;
    }

    public PublicProfileOverlayPopupFrame(GuiComponent guiComponent, GuiComponent guiComponent2) {
        super(guiComponent, new PanelComponent(0.0, 0.0));
        this.overlayContent = guiComponent2;
        this.overlayContainer.h(guiComponent2, new Object[0]);
        this.overlayContainer.setDisabledOverlayColor(new Color(0, 0, 0, 130));
        this.overlayContainer.setShowDisabledOverlay(true);
        this.overlayContainer.setViewportHeightToContent();
        this.overlayContainer.setExplicitWidth(this.getRootFrame().getComponentWidth());
        this.overlayContainer.setExplicitHeight(this.getRootFrame().getRenderedHeight() + 2.0);
        this.overlayContainer.addMouseListener(new PublicProfileOverlayCloseClickHandler(this));
        this.addGlobalMouseListener(new PublicProfileOverlayOutsideClickCloseHandler(this));
    }

    public void T(int n) {
        this.offsetX = n;
    }

    public void p(boolean bl) {
        this.closeOnOutsideClick = bl;
    }

    static boolean isOutsideClickCloseEnabled(PublicProfileOverlayPopupFrame popupFrame) {
        return popupFrame.closeOnOutsideClick;
    }

    public void Q(int n) {
        this.offsetY = n;
    }

    @Override
    public void c() {
        this.setX(this.getRootFrame().getX());
        this.setY(this.getRootFrame().getY());
        this.overlayContainer.getComponentLayout().z(this.overlayContent, "offsetx " + this.offsetX + ", offsety " + this.offsetY);
        this.refreshLayoutAfterChildrenChange();
        super.c();
    }
}
