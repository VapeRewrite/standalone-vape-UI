package gg.vape.ui.click;

import gg.vape.ui.click.MouseClickButton;
import java.awt.Point;

public interface GuiMouseListener {
    default public void onMouseClick(Point point, MouseClickButton uA) {
    }

    @Deprecated
    default public void g(Point point, MouseClickButton button) {
        this.onMouseClick(point, button);
    }

    default public boolean shouldBlockMouseEvent(Point point) {
        return false;
    }

    @Deprecated
    default public boolean Q(Point point) {
        return this.shouldBlockMouseEvent(point);
    }

    default public void onMouseMove(Point point) {
    }

    @Deprecated
    default public void I(Point point) {
        this.onMouseMove(point);
    }
}

