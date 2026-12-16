package gg.vape.ui.click.animation;

import gg.vape.ui.click.MousePosition;
import gg.vape.ui.click.animation.Animation;

public class MousePositionAnimation
extends Animation<MousePosition> {
    private MousePosition startPosition;
    private MousePosition endPosition;
    private int deltaX;
    private int deltaY;

    public MousePositionAnimation(double d, MousePosition mousePosition, MousePosition mousePosition2) {
        super(d);
        this.startPosition = mousePosition;
        this.endPosition = mousePosition2;
        this.deltaX = mousePosition2.screenX - mousePosition.screenX;
        this.deltaY = mousePosition2.screenY - mousePosition.screenY;
    }

    public void setStartPosition(MousePosition startPosition) {
        this.startPosition = startPosition;
        this.deltaX = this.endPosition.screenX - startPosition.screenX;
        this.deltaY = this.endPosition.screenY - startPosition.screenY;
    }

    @Deprecated
    public void I(MousePosition startPosition) {
        this.setStartPosition(startPosition);
    }

    public MousePosition getInterpolatedPosition() {
        double progress = this.getProgressPercent();
        if (progress == 0.0) {
            return this.startPosition;
        }
        if (progress == 100.0) {
            return this.endPosition;
        }
        int x = this.startPosition.screenX + (int)(progress * (double)this.deltaX / 100.0);
        int y = this.startPosition.screenY + (int)(progress * (double)this.deltaY / 100.0);
        return new MousePosition(x, y);
    }

    @Deprecated
    public MousePosition k() {
        return this.getInterpolatedPosition();
    }

    @Override
    public MousePosition getInterpolatedValue() {
        return this.getInterpolatedPosition();
    }

    @Deprecated
    public MousePosition R() {
        return this.getInterpolatedValue();
    }

    public MousePosition getEndPosition() {
        return this.endPosition;
    }

    @Deprecated
    public MousePosition Y() {
        return this.getEndPosition();
    }

    public void setEndPosition(MousePosition endPosition) {
        this.endPosition = endPosition;
        this.deltaX = endPosition.screenX - this.startPosition.screenX;
        this.deltaY = endPosition.screenY - this.startPosition.screenY;
    }

    @Deprecated
    public void B(MousePosition endPosition) {
        this.setEndPosition(endPosition);
    }

    public MousePosition getStartPosition() {
        return this.startPosition;
    }

    @Deprecated
    public MousePosition o() {
        return this.getStartPosition();
    }
}
