package gg.vape.ui.click.frame;

import gg.vape.ui.click.GuiMouseEvent;
import gg.vape.ui.click.component.IconButtonComponent;
import gg.vape.ui.click.frame.CollapsibleFrame;
import gg.vape.ui.click.frame.Frame;
import gg.vape.ui.click.frame.FrameHeaderCloseToggleClickHandler;
import gg.vape.ui.click.frame.FrameHeaderComponent;
import gg.vape.ui.font.SmoothFontRenderer;
import gg.vape.utils.render.ImageRenderer;
import java.awt.Color;

public class CloseableFrameHeaderComponent
extends FrameHeaderComponent {
    private String title;
    private static int[] legacyHeaderState;
    private double iconScale;
    private String iconResource;
    private boolean leadingIconVisible = true;
    private boolean frameExpanded;
    private IconButtonComponent expandCollapseButton;

    public CloseableFrameHeaderComponent(Frame frame, String string, String string2) {
        this(frame, string, string2, 1.0);
    }

    @Override
    public void F() {
    }

    @Override
    public void g(GuiMouseEvent guiMouseEvent) {
    }

    static boolean setFrameExpanded(CloseableFrameHeaderComponent header, boolean expanded) {
        header.frameExpanded = expanded;
        return header.frameExpanded;
    }

    @Deprecated
    static boolean c(CloseableFrameHeaderComponent header, boolean expanded) {
        return CloseableFrameHeaderComponent.setFrameExpanded(header, expanded);
    }

    public void setLeadingIconVisible(boolean visible) {
        this.leadingIconVisible = visible;
    }

    @Deprecated
    public void Y(boolean visible) {
        this.setLeadingIconVisible(visible);
    }

    static {
        CloseableFrameHeaderComponent.setLegacyHeaderState(null);
    }

    public static void setLegacyHeaderState(int[] state) {
        legacyHeaderState = state;
    }

    @Deprecated
    public static void o(int[] state) {
        CloseableFrameHeaderComponent.setLegacyHeaderState(state);
    }

    @Override
    public void H() {
        SmoothFontRenderer smoothFontRenderer = this.getFontRenderer(0.9);
        this.getClass();
        float f = 8.0f * (float)this.iconScale * 0.9f;
        Color color = CloseableFrameHeaderComponent.J.A;
        double d = smoothFontRenderer.d(this.title);
        double d2 = this.n() + this.L() / 2.0 - d / 2.0;
        double d3 = this.n() + this.L() / 2.0 - (double)(f / 2.0f);
        double d4 = this.G$src$D$1b2f02a() + 6.0;
        double d5 = 32.0 * ((double)f / (ImageRenderer.getImageWidth(this.iconResource) * this.iconScale));
        smoothFontRenderer.d(this.title, d4 + d5 + 2.0, d2, color);
        if (this.leadingIconVisible) {
            ImageRenderer.drawImage(color, (float)d4, (float)d3, this.iconResource, f, f, false);
        }
        this.expandCollapseButton.setOverrideColor(this.getContainingFrame().y$src$Z$1f55jvh() ? CloseableFrameHeaderComponent.J.f : null);
        double d6 = this.G$src$D$1b2f02a() + this.A() - 7.5;
        this.getClass();
        this.expandCollapseButton.K(d6 - 8.0);
        this.expandCollapseButton.S(this.n());
        this.expandCollapseButton.Y(this.L());
        this.expandCollapseButton.setIconResource(this.frameExpanded ? "downexpand" : "upcollapse");
    }

    public static int[] getLegacyHeaderState() {
        return legacyHeaderState;
    }

    @Deprecated
    public static int[] A$src$AI$cq4488() {
        return CloseableFrameHeaderComponent.getLegacyHeaderState();
    }

    @Override
    public void u() {
    }

    @Override
    public void I() {
    }

    public CloseableFrameHeaderComponent(Frame frame, String string, String string2, double d) {
        super(frame);
        this.iconResource = string;
        this.title = string2;
        this.iconScale = d;
        this.frameExpanded = ((CollapsibleFrame)((Object)frame)).isCollapseStateActive();
        this.expandCollapseButton = new IconButtonComponent(this.frameExpanded ? "downexpand" : "upcollapse", 0.3);
        this.expandCollapseButton.addClickListener(new FrameHeaderCloseToggleClickHandler(this, frame));
        this.addChildren(this.expandCollapseButton);
    }

}
