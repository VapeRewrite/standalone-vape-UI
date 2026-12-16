package gg.vape.ui.click;

import gg.vape.ui.click.MouseClickButton;

public enum MouseButton {
    LEFT_CLICK,
    RIGHT_CLICK,
    MIDDLE_CLICK,
    UNKNOWN;

    private static final MouseButton[] BUTTON_VALUES;


    public static MouseButton fromGlfwButtonCode(int buttonCode) {
        for (MouseButton mouseButton : MouseButton.values()) {
            if (mouseButton.ordinal() != buttonCode) continue;
            return mouseButton;
        }
        return UNKNOWN;
    }

    @Deprecated
    public static MouseButton A(int buttonCode) {
        return fromGlfwButtonCode(buttonCode);
    }

    static {
        String[] stringArray = new String[]{"LEFT_CLICK", "MIDDLE_CLICK", "RIGHT_CLICK", "UNKNOWN"};




        BUTTON_VALUES = new MouseButton[]{LEFT_CLICK, RIGHT_CLICK, MIDDLE_CLICK, UNKNOWN};
    }

    public MouseClickButton toMouseClickButton() {
        return this == LEFT_CLICK ? MouseClickButton.LEFT_CLICK : (this == RIGHT_CLICK ? MouseClickButton.RIGHT_CLICK : (this == MIDDLE_CLICK ? MouseClickButton.MIDDLE_CLICK : null));
    }

    @Deprecated
    public MouseClickButton G() {
        return this.toMouseClickButton();
    }
}

