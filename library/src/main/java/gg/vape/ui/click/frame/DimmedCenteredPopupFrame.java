package gg.vape.ui.click.frame;

import gg.vape.ui.click.component.GuiComponent;
import gg.vape.ui.click.frame.CenteredPopupFrame;
import gg.vape.utils.render.GuiRenderPrimitives;
import java.awt.Color;

public class DimmedCenteredPopupFrame
extends CenteredPopupFrame {
    public DimmedCenteredPopupFrame(GuiComponent guiComponent, GuiComponent guiComponent2) {
        super(guiComponent, guiComponent2);
    }


    @Override
    public void c() {
        GuiRenderPrimitives.d(this.getRootFrame().getX(), this.getRootFrame().getY(), this.getRootFrame().getComponentWidth(), this.getRootFrame().getRenderedHeight() + (double)(this.hasHeaderBottomPadding() ? 2 : 0), new Color(0, 0, 0, 100));
        super.c();
    }
}

