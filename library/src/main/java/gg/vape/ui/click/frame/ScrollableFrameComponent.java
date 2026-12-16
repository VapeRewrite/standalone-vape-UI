package gg.vape.ui.click.frame;

import gg.vape.ui.click.frame.FrameComponent;
import gg.vape.ui.click.layout.WrappingFlowLayout;
import org.jetbrains.annotations.Nullable;

public class ScrollableFrameComponent
extends FrameComponent {
    private static final String DEFAULT_LAYOUT_CONSTRAINTS = "wrap, widthwrap";
    @Nullable
    private Double minimumContentWidth;
    @Nullable
    private Double minimumContentHeight;
    private final WrappingFlowLayout contentFlowLayout = new WrappingFlowLayout(this);

    @Nullable
    public Double getMinimumContentWidth() {
        return this.minimumContentWidth;
    }

    @Deprecated
    @Nullable
    public Double d$src$Ljava_lang_Double_$1rarrr3() {
        return this.getMinimumContentWidth();
    }


    public ScrollableFrameComponent setMinimumContentWidth(@Nullable Double minimumContentWidth) {
        this.minimumContentWidth = minimumContentWidth;
        return this;
    }

    @Nullable
    public Double getMinimumContentHeight() {
        return this.minimumContentHeight;
    }

    @Deprecated
    @Nullable
    public Double o$src$Ljava_lang_Double_$1bov8d0() {
        return this.getMinimumContentHeight();
    }

    @Override
    public double x() {
        double d = this.getComponentLayout().getContentWidth();
        Double d2 = this.minimumContentWidth;
        if (d2 != null) {
            return Math.min(this.getMaximumContentWidth(), Math.max(d2, d));
        }
        return Math.min(this.getMaximumContentWidth(), d);
    }

    public ScrollableFrameComponent setMinimumContentHeight(@Nullable Double minimumContentHeight) {
        this.minimumContentHeight = minimumContentHeight;
        return this;
    }

    public ScrollableFrameComponent(double d) {
        this.contentFlowLayout.setWrapWidth(d);
        this.N(this.contentFlowLayout);
        this.getComponentLayout().setDefaultConstraints(DEFAULT_LAYOUT_CONSTRAINTS);
    }

    @Deprecated
    public ScrollableFrameComponent v(@Nullable Double minimumContentWidth) {
        return this.setMinimumContentWidth(minimumContentWidth);
    }

    @Deprecated
    public ScrollableFrameComponent h(@Nullable Double minimumContentHeight) {
        return this.setMinimumContentHeight(minimumContentHeight);
    }

    public double getMaximumContentWidth() {
        return this.contentFlowLayout == null ? 0.0 : this.contentFlowLayout.getWrapWidth();
    }

    @Deprecated
    public double u$src$D$ba5a9m() {
        return this.getMaximumContentWidth();
    }

    public ScrollableFrameComponent(double d, double d2) {
        this(d);
        this.minimumContentWidth = d;
        this.minimumContentHeight = d2;
    }

    private double getUnclippedContentHeight() {
        double d = this.getComponentLayout().getContentHeight();
        Double d2 = this.minimumContentHeight;
        if (d2 != null) {
            return Math.max(d2, d);
        }
        return d;
    }

    @Override
    public double C() {
        double d = this.getUnclippedContentHeight();
        return this.isScrollable() ? Math.min(d, this.getViewportHeight()) : d;
    }
}

