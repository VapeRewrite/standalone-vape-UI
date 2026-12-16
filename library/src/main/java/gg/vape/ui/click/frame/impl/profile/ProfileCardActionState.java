package gg.vape.ui.click.frame.impl.profile;

import gg.vape.ui.click.animation.DoubleAnimation;
import java.awt.Color;

public class ProfileCardActionState {

    public static Color applyAnimatedAlpha(Color baseColor, DoubleAnimation alphaAnimation, boolean alphaEnabled) {
        if (baseColor == null) {
            return null;
        }
        double animationProgress = Math.min(1.0, Math.max(0.0, alphaAnimation.getInterpolatedValue()));
        if (alphaEnabled || animationProgress > 0.0) {
            float alphaScale = (float)(1.0 - 0.8 * animationProgress);
            int alpha = Math.max(0, Math.round((float)baseColor.getAlpha() * alphaScale));
            return new Color(baseColor.getRed(), baseColor.getGreen(), baseColor.getBlue(), alpha);
        }
        return baseColor;
    }

    @Deprecated
    public static Color t(Color color, DoubleAnimation doubleAnimation, boolean bl) {
        return applyAnimatedAlpha(color, doubleAnimation, bl);
    }
}

