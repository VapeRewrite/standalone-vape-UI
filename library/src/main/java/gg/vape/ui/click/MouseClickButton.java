package gg.vape.ui.click;


public enum MouseClickButton {
    LEFT_CLICK,
    MIDDLE_CLICK,
    RIGHT_CLICK;

    private static final MouseClickButton[] BUTTON_VALUES;
    private static boolean mouseClickEnabled;

    public static boolean isMouseClickSupported() {
        boolean bl = MouseClickButton.isMouseClickEnabled();
        return true;
    }

    static {
        if (MouseClickButton.isMouseClickEnabled()) {
            MouseClickButton.setMouseClickEnabled(true);
        }
        String[] stringArray = new String[]{"RIGHT_CLICK", "MIDDLE_CLICK", "LEFT_CLICK"};



        BUTTON_VALUES = new MouseClickButton[]{LEFT_CLICK, MIDDLE_CLICK, RIGHT_CLICK};
    }

    public static boolean isMouseClickEnabled() {
        return mouseClickEnabled;
    }

    public static void setMouseClickEnabled(boolean enabled) {
        mouseClickEnabled = enabled;
    }

}

