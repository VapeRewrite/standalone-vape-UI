package gg.vape.ui.click.frame;

import gg.vape.ui.click.component.GuiComponent;
import gg.vape.ui.click.frame.PopupFrame;

public class CenteredPopupFrame
extends PopupFrame {
    private double verticalCenterOffset = 0.0;

    public double getVerticalCenterOffset() {
        return this.verticalCenterOffset;
    }

    public void setVerticalCenterOffset(double offset) {
        this.verticalCenterOffset = offset;
    }

    @Deprecated
    public void n(double offset) {
        this.setVerticalCenterOffset(offset);
    }

    @Override
    public void c() {
        double d = this.getAnchorComponent().getX() + this.getAnchorComponent().getComponentWidth() / 2.0;
        double d2 = this.getAnchorComponent().getY() + this.getAnchorComponent().getRenderedHeight() / 2.0 + this.verticalCenterOffset / 2.0;
        double d3 = d - this.A() / 2.0;
        double d4 = d2 - this.L() / 2.0;
        this.K(d3);
        this.S(d4);
        this.refreshLayoutAfterChildrenChange();
        super.c();
    }

    public CenteredPopupFrame(GuiComponent guiComponent, GuiComponent guiComponent2) {
        super(guiComponent, guiComponent2);
    }
}

