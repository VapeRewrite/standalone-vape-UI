package gg.vape.ui.click.animation;

import gg.vape.ui.click.animation.Animation;

public class DoubleAnimation
extends Animation<Double> {
    private double startValue;
    private double valueDelta;
    private double endValue;

    public Double getInterpolatedValue() {
        if (this.getDurationMillis() == 0L) {
            return this.endValue;
        }
        double d = this.getProgressPercent();
        if (d == 0.0) {
            return this.startValue;
        }
        if (d == 100.0) {
            return this.endValue;
        }
        return this.startValue + this.getProgressPercent() * this.valueDelta / 100.0;
    }

    @Deprecated
    public Double R() {
        return this.getInterpolatedValue();
    }

    public double getEndValue() {
        return this.endValue;
    }

    public DoubleAnimation(double d, double d2, double d3, double d4) {
        super(d, d2);
        this.startValue = d3;
        this.endValue = d4;
        this.valueDelta = d4 - d3;
    }

    public DoubleAnimation(double d, double d2, double d3) {
        super(d);
        this.startValue = d2;
        this.endValue = d3;
        this.valueDelta = d3 - d2;
    }

    public DoubleAnimation(double d, double d2, double d3, double d4, double d5) {
        super(d, d2, d3);
        this.startValue = d4;
        this.endValue = d5;
        this.valueDelta = d5 - d4;
    }

    public void setEndValue(double d) {
        this.endValue = d;
        this.valueDelta = d - this.startValue;
    }

    public double getStartValue() {
        return this.startValue;
    }

}
