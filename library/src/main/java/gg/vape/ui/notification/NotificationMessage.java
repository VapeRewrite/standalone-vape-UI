package gg.vape.ui.notification;

import gg.vape.ui.notification.NotificationType;
import java.awt.Color;

public class NotificationMessage {
    int durationMillis;
    Color backgroundColor;
    Color outlineColor;
    String message;

    public Color getBackgroundColor() {
        return this.backgroundColor;
    }

    public void setBackgroundColor(Color color) {
        this.backgroundColor = color;
    }

    public void setOutlineColor(Color color) {
        this.outlineColor = color;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public void setDurationMillis(int durationMillis) {
        this.durationMillis = durationMillis;
    }

    public String getMessage() {
        return this.message;
    }

    public Color getOutlineColor() {
        return this.outlineColor;
    }

    public NotificationMessage(NotificationType yh_02, String string) {
        this(yh_02);
        this.setMessage(string);
    }

    public NotificationMessage(String string, Color color, Color color2, int n) {
        this.message = string;
        this.backgroundColor = color;
        this.outlineColor = color2;
        this.durationMillis = n;
    }

    public int getDurationMillis() {
        return this.durationMillis;
    }

    public NotificationMessage(NotificationType yh_02) {
        this(yh_02.getDescription(), yh_02.getBackgroundColor(), yh_02.getOutlineColor(), yh_02.getDurationMillis());
    }
}

