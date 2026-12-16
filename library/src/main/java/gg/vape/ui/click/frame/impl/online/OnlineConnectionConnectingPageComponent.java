package gg.vape.ui.click.frame.impl.online;

import gg.vape.manager.client.OnlineConnectionManager;
import gg.vape.ui.click.component.gui.UnderlinedTextLabel;
import gg.vape.ui.click.component.layout.PaddedComponent;
import gg.vape.ui.click.frame.impl.online.OnlineConnectionSettingsPageComponent;
import gg.vape.utils.MutableColor;
import gg.vape.utils.TimerUtil;
import gg.vape.utils.render.GuiRenderPrimitives;
import java.awt.Color;

public class OnlineConnectionConnectingPageComponent
extends OnlineConnectionSettingsPageComponent {
    private final float[] dotAnimationProgress;
    private final UnderlinedTextLabel cancelConnectionLabel;
    private int activeDotIndex;
    private final TimerUtil dotAnimationTimer = new TimerUtil();

    @Override
    public void initializePage() {
    }

    public OnlineConnectionConnectingPageComponent() {
        this.dotAnimationProgress = new float[]{0.0f, 0.0f, 0.0f};
        this.cancelConnectionLabel = new UnderlinedTextLabel("Cancel", (double)0.8f, OnlineConnectionConnectingPageComponent.J.A, new Color(255, 255, 255, 255));
        this.cancelConnectionLabel.addClickListener(OnlineConnectionConnectingPageComponent::cancelConnection);
        this.cancelConnectionLabel.setComponentWidth(50.0);
        this.cancelConnectionLabel.setComponentHeight(10.0);
        this.h(new PaddedComponent(125.0, 0.0, 20.0, 0.0, this.cancelConnectionLabel), new Object[0]);
    }

    @Override
    public void c() {
        super.c();
        this.getAlternateFontRenderer(1.0).W("Connecting...", this.G$src$D$1b2f02a() + this.A() / 2.0, this.n() + 52.0, OnlineConnectionConnectingPageComponent.J.A);
        this.cancelConnectionLabel.setExplicitWidth(60.0);
        if (this.dotAnimationTimer.hasTimeElapsed(50L)) {
            int nextDotIndex = (this.activeDotIndex + 1) % 3;
            for (int dotIndex = 0; dotIndex < 3; ++dotIndex) {
                if (dotIndex == this.activeDotIndex) {
                    this.dotAnimationProgress[dotIndex] =
                            (float)((double)this.dotAnimationProgress[dotIndex] - 0.2);
                    if (!((double)this.dotAnimationProgress[dotIndex] <= 0.0)) continue;
                    this.dotAnimationProgress[dotIndex] = 0.0f;
                    continue;
                }
                if (dotIndex == nextDotIndex) {
                    this.dotAnimationProgress[dotIndex] = this.dotAnimationProgress[dotIndex] + 0.3f;
                    if (!(this.dotAnimationProgress[dotIndex] >= 1.0f)) continue;
                    this.dotAnimationProgress[dotIndex] = 1.0f;
                    this.activeDotIndex = nextDotIndex;
                    continue;
                }
                this.dotAnimationProgress[dotIndex] = 0.0f;
            }
            this.dotAnimationTimer.reset();
        }
        double centerX = this.G$src$D$1b2f02a() + this.A() / 2.0;
        double dotCenterY = this.n() + 35.0;
        float baseDotSize = 4.0f;
        float firstDotSize = baseDotSize + this.dotAnimationProgress[0];
        float secondDotSize = baseDotSize + this.dotAnimationProgress[1];
        float thirdDotSize = baseDotSize + this.dotAnimationProgress[2];
        float borderWidth = 1.5f;
        GuiRenderPrimitives.B(centerX - (double)(firstDotSize / 2.0f) - 10.0, dotCenterY - (double)(firstDotSize / 2.0f), firstDotSize, firstDotSize, new MutableColor(OnlineConnectionConnectingPageComponent.J.A).withAlpha(200 + (int)(55.0f * this.dotAnimationProgress[0])), borderWidth);
        GuiRenderPrimitives.B(centerX - (double)(secondDotSize / 2.0f), dotCenterY - (double)(secondDotSize / 2.0f), secondDotSize, secondDotSize, new MutableColor(OnlineConnectionConnectingPageComponent.J.A).withAlpha(200 + (int)(55.0f * this.dotAnimationProgress[1])), borderWidth);
        GuiRenderPrimitives.B(centerX - (double)(thirdDotSize / 2.0f) + 10.0, dotCenterY - (double)(thirdDotSize / 2.0f), thirdDotSize, thirdDotSize, new MutableColor(OnlineConnectionConnectingPageComponent.J.A).withAlpha(200 + (int)(55.0f * this.dotAnimationProgress[2])), borderWidth);
    }

    private static void cancelConnection() {
        OnlineConnectionManager.INSTANCE.cancelConnectionAttempt();
    }

}

