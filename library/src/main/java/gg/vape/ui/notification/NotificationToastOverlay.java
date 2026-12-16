package gg.vape.ui.notification;

import func.skidline.RectData;
import gg.vape.ui.click.GuiMouseEvent;
import gg.vape.ui.click.animation.DoubleAnimation;
import gg.vape.ui.click.component.GuiComponent;
import gg.vape.ui.click.component.gui.WrappedTextComponent;
import gg.vape.ui.click.frame.FrameComponent;
import gg.vape.ui.notification.NotificationMessage;
import gg.vape.utils.MutableColor;
import gg.vape.utils.TimerUtil;
import gg.vape.utils.render.GuiRenderPrimitives;
import gg.vape.utils.render.RenderUtils;
import java.awt.Color;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;

public class NotificationToastOverlay
extends GuiComponent {
    TimerUtil updateTimer;
    private long displayStartTimeMillis;
    WrappedTextComponent messageComponent;
    NotificationMessage currentNotification;
    Queue<NotificationMessage> queuedNotifications = new ConcurrentLinkedQueue<NotificationMessage>();
    private boolean dismissing;
    private final DoubleAnimation heightAnimation;
    FrameComponent parentFrame;

    private void beginDismissAnimation() {
        this.heightAnimation.Z();
        this.dismissing = true;
    }

    @Override
    public double C() {
        return 0.0;
    }

    public void showNotificationImmediately(NotificationMessage notificationMessage) {
        this.clearCurrentNotification();
        this.setCurrentNotification(notificationMessage);
    }

    private void renderCurrentNotification() {
        if (this.currentNotification == null) {
            return;
        }
        this.heightAnimation.setEndValue(Math.max(14.5, this.messageComponent.C() + 8.0));
        int n = (int)(255.0 * this.heightAnimation.X());
        int n2 = this.heightAnimation.l() ? n : (!this.heightAnimation.n() ? n : (int)(255.0 * this.heightAnimation.X() / 4.0));
        RectData rectData = this.getBounds();
        MutableColor mutableColor = new MutableColor(this.currentNotification.getBackgroundColor().getRed(), this.currentNotification.getBackgroundColor().getGreen(), this.currentNotification.getBackgroundColor().getBlue(), n);
        MutableColor mutableColor2 = new MutableColor(this.currentNotification.getOutlineColor().getRed(), this.currentNotification.getOutlineColor().getGreen(), this.currentNotification.getOutlineColor().getBlue(), n);
        double d = 6.0;
        GuiRenderPrimitives.d(rectData.o(), rectData.W(), rectData.e(), rectData.R(), (Color)mutableColor);
        GuiRenderPrimitives.P(rectData.o() - 0.5, rectData.W() - 0.5, rectData.e() + 1.0, rectData.R() + 1.0, mutableColor2, 2.0f, 1.0f, 1.0f);
        this.messageComponent.K(rectData.o() + d);
        this.messageComponent.S(Math.min(rectData.W() + 4.0, this.parentFrame.n() + this.parentFrame.L() - 6.0));
        MutableColor mutableColor3 = new MutableColor(this.currentNotification.getOutlineColor().darker().getRGB(), n2);
        this.messageComponent.setTextColor(mutableColor3);
        RenderUtils.m(rectData.o(), rectData.W(), rectData.e(), rectData.R());
        this.messageComponent.c();
        RenderUtils.T();
    }

    private void setCurrentNotification(NotificationMessage notificationMessage) {
        this.currentNotification = notificationMessage;
        this.messageComponent = new WrappedTextComponent(this.currentNotification.getMessage(), 0.8f);
        this.messageComponent.setWrapWidth(this.parentFrame.A() - 14.0);
        this.heightAnimation.c();
    }

    @Override
    public double x() {
        return 0.0;
    }

    private boolean shouldDismissForQueuedNotification() {
        if (this.getHeightAnimation().l()) {
            return false;
        }
        return !this.queuedNotifications.isEmpty();
    }

    private boolean isCurrentNotificationExpired() {
        return this.displayStartTimeMillis == Long.MAX_VALUE || this.displayStartTimeMillis + (long)this.currentNotification.getDurationMillis() < System.currentTimeMillis();
    }

    public NotificationToastOverlay(FrameComponent frameComponent) {
        this.displayStartTimeMillis = Long.MAX_VALUE;
        this.updateTimer = new TimerUtil();
        this.heightAnimation = new DoubleAnimation(0.3, 0.0, 14.5);
        this.parentFrame = frameComponent;
        this.Y(0.0);
    }

    private void setDisplayStartTimeMillis(long timestamp) {
        this.displayStartTimeMillis = timestamp;
    }

    @Override
    public void H() {
        this.renderCurrentNotification();
    }

    @Override
    public void c() {
        this.Y(0.0);
        super.c();
    }

    @Override
    public void I() {
    }

    public int enqueueNotification(NotificationMessage notificationMessage) {
        this.queuedNotifications.add(notificationMessage);
        return this.queuedNotifications.size() - 1;
    }

    @Deprecated
    public int C(NotificationMessage notificationMessage) {
        return this.enqueueNotification(notificationMessage);
    }

    @Override
    public void u() {
        if (!this.updateTimer.hasTimeElapsed(0L)) {
            return;
        }
        if (this.dismissing && !this.heightAnimation.l()) {
            this.updateTimer.reset();
            this.currentNotification = null;
            this.setDisplayStartTimeMillis(Long.MAX_VALUE);
            this.dismissing = false;
            return;
        }
        if (this.currentNotification == null) {
            if (!this.queuedNotifications.isEmpty()) {
                this.setCurrentNotification(this.queuedNotifications.remove());
            }
            return;
        }
        if (this.getDisplayStartTimeMillis() == Long.MAX_VALUE) {
            if (this.getHeightAnimation().N()) {
                this.markCurrentNotificationShown();
            }
            return;
        }
        if (!this.dismissing && (this.isCurrentNotificationExpired() || this.shouldDismissForQueuedNotification())) {
            this.beginDismissAnimation();
        }
    }

    public Queue<NotificationMessage> getQueuedNotifications() {
        return this.queuedNotifications;
    }


    public long getDisplayStartTimeMillis() {
        return this.displayStartTimeMillis;
    }

    @Override
    public void g(GuiMouseEvent guiMouseEvent) {
    }

    public void clearCurrentNotification() {
        this.currentNotification = null;
        this.setDisplayStartTimeMillis(Long.MAX_VALUE);
        this.dismissing = false;
    }

    @Deprecated
    public void R() {
        this.clearCurrentNotification();
    }

    @Override
    public void F() {
    }

    private void markCurrentNotificationShown() {
        this.displayStartTimeMillis = System.currentTimeMillis();
    }

    @Override
    public RectData getBounds() {
        return new RectData(this.parentFrame.G$src$D$1b2f02a() + 2.5, this.parentFrame.n() + this.parentFrame.L() - this.heightAnimation.getInterpolatedValue(), this.parentFrame.A() - 5.0, Math.max(Math.max(this.heightAnimation.getInterpolatedValue() - 0.5, 4.0), 0.0));
    }

    public DoubleAnimation getHeightAnimation() {
        return this.heightAnimation;
    }

    public boolean isShowingNotification() {
        return this.currentNotification != null;
    }
}

