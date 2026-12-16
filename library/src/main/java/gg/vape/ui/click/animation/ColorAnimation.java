package gg.vape.ui.click.animation;

import gg.vape.ui.click.animation.Animation;
import java.awt.Color;
import org.jetbrains.annotations.Nullable;

public class ColorAnimation
extends Animation<Color> {
    private int alphaDelta;
    private Color startColor;
    private static boolean colorAnimationFlag;
    private int greenDelta;
    private int startRed;
    private int startBlue;
    private int blueDelta;
    private int startAlpha;
    private int startGreen;
    private Color endColor;
    private int redDelta;

    public static ColorAnimation constantColor(@Nullable Color color) {
        return new ColorAnimation(0.0, color, color);
    }

    @Deprecated
    public static ColorAnimation Y(@Nullable Color color) {
        return ColorAnimation.constantColor(color);
    }

    static {
        if (!ColorAnimation.shouldInitializeColorAnimationFlag()) {
            ColorAnimation.setColorAnimationFlag(true);
        }
    }

    public static boolean isColorAnimationFlagSet() {
        return colorAnimationFlag;
    }

    @Deprecated
    public static boolean b() {
        return isColorAnimationFlagSet();
    }

    public Color getStartColor() {
        return this.startColor;
    }

    public static void setColorAnimationFlag(boolean enabled) {
        colorAnimationFlag = enabled;
    }

    @Deprecated
    public static void U(boolean enabled) {
        setColorAnimationFlag(enabled);
    }

    public static boolean shouldInitializeColorAnimationFlag() {
        return !ColorAnimation.isColorAnimationFlagSet();
    }

    @Deprecated
    public static boolean k() {
        return shouldInitializeColorAnimationFlag();
    }

    public Color getEndColor() {
        return this.endColor;
    }

    public Color getInterpolatedColor() {
        double progressPercent = this.getProgressPercent();
        if (progressPercent == 0.0) {
            return this.startColor;
        }
        if (progressPercent == 100.0) {
            return this.endColor;
        }
        int red = this.startRed + (int)(progressPercent * (double)this.redDelta / 100.0);
        int green = this.startGreen + (int)(progressPercent * (double)this.greenDelta / 100.0);
        int blue = this.startBlue + (int)(progressPercent * (double)this.blueDelta / 100.0);
        int alpha = this.startAlpha + (int)(progressPercent * (double)this.alphaDelta / 100.0);
        return new Color(red, green, blue, alpha);
    }

    @Override
    public Color getInterpolatedValue() {
        return this.getInterpolatedColor();
    }

    @Deprecated
    public Color R() {
        return this.getInterpolatedColor();
    }


    public void setEndColor(Color color) {
        this.endColor = color;
        this.redDelta = color.getRed() - this.startRed;
        this.greenDelta = color.getGreen() - this.startGreen;
        this.blueDelta = color.getBlue() - this.startBlue;
        this.alphaDelta = color.getAlpha() - this.startAlpha;
    }

    public ColorAnimation(double d, @Nullable Color color, @Nullable Color color2) {
        super(d);
        this.startColor = color != null ? color : new Color(0, 0, 0, 0);
        this.endColor = color2 != null ? color2 : new Color(0, 0, 0, 0);
        this.startRed = this.startColor.getRed();
        this.startGreen = this.startColor.getGreen();
        this.startBlue = this.startColor.getBlue();
        this.startAlpha = this.startColor.getAlpha();
        this.redDelta = this.endColor.getRed() - this.startRed;
        this.greenDelta = this.endColor.getGreen() - this.startGreen;
        this.blueDelta = this.endColor.getBlue() - this.startBlue;
        this.alphaDelta = this.endColor.getAlpha() - this.startAlpha;
    }

    public void setStartColor(Color color) {
        this.startColor = color;
        this.startRed = color.getRed();
        this.startGreen = color.getGreen();
        this.startBlue = color.getBlue();
        this.startAlpha = color.getAlpha();
        this.redDelta = this.endColor.getRed() - this.startRed;
        this.greenDelta = this.endColor.getGreen() - this.startGreen;
        this.blueDelta = this.endColor.getBlue() - this.startBlue;
        this.alphaDelta = this.endColor.getAlpha() - this.startAlpha;
    }
}
