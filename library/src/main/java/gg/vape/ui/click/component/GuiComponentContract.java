package gg.vape.ui.click.component;

import gg.vape.ui.click.GuiMouseEvent;
import gg.vape.ui.theme.ThemeColors;

public interface GuiComponentContract {
    public static final double t = 110.0;
    public static final ThemeColors J = ThemeColors.J;
    public static final double p = 20.0;

    default public double getX() {
        return this.G$src$D$1b2f02a();
    }

    default public void setX(double x) {
        this.K(x);
    }

    default public double getY() {
        return this.n();
    }

    default public void setY(double y) {
        this.S(y);
    }

    default public double getComponentWidth() {
        return this.A();
    }

    default public void setComponentWidth(double width) {
        this.o(width);
    }

    default public double getRenderedHeight() {
        return this.L();
    }

    default public void setComponentHeight(double height) {
        this.Y(height);
    }

    default public boolean isVisible() {
        return this.V$src$Z$1xhop3l();
    }

    public void setVisible(boolean visible);

    @Deprecated
    default public void F() {
    }

    default public double getIntrinsicWidth() {
        return this.x();
    }

    @Deprecated
    default public double x() {
        return 0.0;
    }

    default public void onEnable() {
    }

    default public void H() {
    }

    @Deprecated
    public void K(double var1);

    @Deprecated
    public double G$src$D$1b2f02a();

    @Deprecated
    public double n();

    @Deprecated
    public boolean V$src$Z$1xhop3l();

    @Deprecated
    public double L();

    default public double getIntrinsicHeight() {
        return this.C();
    }

    @Deprecated
    default public double C() {
        return 0.0;
    }

    default public void g(GuiMouseEvent guiMouseEvent) {
    }

    @Deprecated
    public double A();

    default public void prepareForRender() {
        this.I();
    }

    @Deprecated
    default public void I() {
    }

    @Deprecated
    public void S(double var1);

    default public void renderSelf() {
        this.u();
    }

    @Deprecated
    default public void u() {
    }

    @Deprecated
    public void Y(double var1);

    @Deprecated
    public void o(double var1);

    default public void U(GuiMouseEvent guiMouseEvent) {
    }
}

