package gg.vape.ui.click.frame;

public interface CollapsibleFrame {
    @Deprecated
    public void w();

    @Deprecated
    public boolean q();

    default public void toggleCollapseState() {
        this.w();
    }

    default public boolean isCollapseStateActive() {
        return this.q();
    }
}

