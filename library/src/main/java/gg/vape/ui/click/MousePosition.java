package gg.vape.ui.click;

public class MousePosition {
    public int screenY;
    public int screenX;
    @Deprecated
    public int H;
    @Deprecated
    public int O;
    private static final String TO_STRING_FORMAT = "[%s, %s]";

    public String toString() {
        return String.format(TO_STRING_FORMAT, this.screenX, this.screenY);
    }

    public MousePosition(int n, int n2) {
        this.screenX = n;
        this.screenY = n2;
        this.O = n;
        this.H = n2;
    }
}

