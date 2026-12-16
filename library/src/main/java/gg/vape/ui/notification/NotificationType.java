package gg.vape.ui.notification;

import java.awt.Color;

public enum NotificationType {
    FRIENDINVITESENT("Friend invite sent", new Color(6, 161, 126), new Color(4, 106, 83)),
    SUCCESS("Success message", new Color(6, 161, 126), new Color(4, 106, 83)),
    WARNING("Warning message", new Color(236, 129, 44), new Color(156, 85, 29)),
    ERROR("Error Message", new Color(240, 100, 100), new Color(165, 33, 37));

    private static boolean initializationState;
    private static final /* synthetic */ NotificationType[] ENUM_VALUES;
    Color outlineColor;
    Color backgroundColor;
    int durationMillis;
    String description;

    public void setDescription(String description) {
        this.description = description;
    }

    public void setOutlineColor(Color color) {
        this.outlineColor = color;
    }

    public static boolean isInitializationStateSet() {
        return initializationState;
    }

    static {
        if (!NotificationType.isInitializationPending()) {
            NotificationType.setInitializationState(true);
        }
        String[] stringArray = new String[]{"Error Message", "SUCCESS", "FRIENDINVITESENT", "ERROR", "Warning message", "Success message", "WARNING", "Friend invite sent"};




        ENUM_VALUES = new NotificationType[]{FRIENDINVITESENT, SUCCESS, WARNING, ERROR};
    }

    private NotificationType(String string2, Color color, Color color2, int n2) {
        this.description = string2;
        this.backgroundColor = color;
        this.outlineColor = color2;
        this.durationMillis = n2;
    }

    private NotificationType(String string2, Color color, Color color2) {
        this.description = string2;
        this.backgroundColor = color;
        this.outlineColor = color2;
        this.durationMillis = 3000;
    }


    public void setDurationMillis(int durationMillis) {
        this.durationMillis = durationMillis;
    }

    public static boolean isInitializationPending() {
        boolean bl = NotificationType.isInitializationStateSet();
        return !bl;
    }

    private NotificationType(Color color, Color color2, int n2) {
        this.description = "";
        this.backgroundColor = color;
        this.outlineColor = color2;
        this.durationMillis = n2;
    }

    private NotificationType(Color color, Color color2) {
        this.description = "";
        this.backgroundColor = color;
        this.outlineColor = color2;
        this.durationMillis = 3000;
    }

    public int getDurationMillis() {
        return this.durationMillis;
    }

    public void setBackgroundColor(Color color) {
        this.backgroundColor = color;
    }

    public Color getOutlineColor() {
        return this.outlineColor;
    }

    private NotificationType(String string2, Color color) {
        this.description = string2;
        this.backgroundColor = color;
        this.outlineColor = color.darker();
        this.durationMillis = 3000;
    }

    public String getDescription() {
        return this.description;
    }

    public Color getBackgroundColor() {
        return this.backgroundColor;
    }

    public static void setInitializationState(boolean initialized) {
        initializationState = initialized;
    }
}

