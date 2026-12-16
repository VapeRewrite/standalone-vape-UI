package gg.vape.ui.click.frame;

import func.skidline.RectData;
import gg.vape.ui.click.frame.Frame;
import gg.vape.utils.render.GuiRenderPrimitives;

public abstract class InsetFrameBase
extends Frame {
    @Override
    public void M() {
        this.scrollbarThumbBounds = new RectData(this.scrollbarThumbBounds.o() + 5.0, this.scrollbarThumbBounds.W(), this.scrollbarThumbBounds.e(), this.scrollbarThumbBounds.R());
        super.M();
    }

    @Override
    public void renderFrameBackground(boolean useViewportHeight) {
        GuiRenderPrimitives.d(this.G$src$D$1b2f02a() - 5.0, this.n(), this.A() + 10.0, useViewportHeight ? this.getViewportHeight() + 2.0 : this.L() + 2.0, this.getDisabledOverlayColor());
    }

    @Override
    public RectData getBounds() {
        if (this.isScrollable()) {
            return new RectData(this.G$src$D$1b2f02a() - 5.0, this.n(), this.A() + 10.0, this.getViewportHeight());
        }
        return new RectData(this.G$src$D$1b2f02a() - 5.0, this.n(), this.A() + 10.0, this.L());
    }

    @Override
    public void o(double d) {
        super.o(d - 10.0);
    }


    @Override
    public void K(double d) {
        super.K(d + 5.0);
    }
}

