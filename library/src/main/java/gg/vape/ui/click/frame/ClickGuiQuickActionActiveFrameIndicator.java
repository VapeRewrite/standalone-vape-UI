package gg.vape.ui.click.frame;

import gg.vape.ui.click.frame.Frame;

public class ClickGuiQuickActionActiveFrameIndicator {
    private final String iconName;
    private final Frame frame;
    private final int iconSize;

    public ClickGuiQuickActionActiveFrameIndicator(String iconName, Frame frame, int iconSize) {
        this.iconName = iconName;
        this.frame = frame;
        this.iconSize = iconSize;
    }

    public String getIconName() {
        return this.iconName;
    }

    public Frame getFrame() {
        return this.frame;
    }

    public int getIconSize() {
        return this.iconSize;
    }
}

