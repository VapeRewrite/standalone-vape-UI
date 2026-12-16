package gg.vape.ui.click.frame;

import gg.vape.module.none.ClientSettings;
import gg.vape.ui.click.animation.DoubleAnimation;
import gg.vape.ui.click.component.gui.InteractiveComponent;
import gg.vape.ui.click.frame.Frame;
import gg.vape.ui.click.frame.FrameNavigationButtonClickListener;
import gg.vape.ui.font.SmoothFontRenderer;
import gg.vape.unmap.ColorUtil;
import gg.vape.utils.render.GuiRenderPrimitives;
import gg.vape.utils.render.ImageRenderer;
import java.awt.Color;

public class FrameNavigationButtonComponent
extends InteractiveComponent {
    private boolean expanded;
    private String iconName;
    private boolean hoverHighlighted;
    private double fontScale;
    private Color backgroundColor;
    private String frameName;
    private Frame targetFrame;
    private static final String EXPAND_ARROW_ICON = "expandarrow";
    private int iconVerticalOffset;
    private DoubleAnimation expansionAnimation = new DoubleAnimation(0.15, 0.0, 3.0);
    private float iconSize = 4.0f;

    @Override
    public double C() {
        return 20.0;
    }

    public FrameNavigationButtonComponent(String string, String string2) {
        this(string, string2, 0.9);
    }

    public String getFrameName() {
        return this.frameName;
    }

    @Deprecated
    public String N$src$Ljava_lang_String_$wy122q() {
        return this.getFrameName();
    }

    static boolean isExpanded(FrameNavigationButtonComponent frameNavigationButtonComponent) {
        return frameNavigationButtonComponent.expanded;
    }

    @Deprecated
    static boolean K(FrameNavigationButtonComponent frameNavigationButtonComponent) {
        return FrameNavigationButtonComponent.isExpanded(frameNavigationButtonComponent);
    }

    @Override
    public double x() {
        return 110.0;
    }

    @Override
    public void I() {
    }

    public FrameNavigationButtonComponent(String string, String string2, Class clazz) {
        this(string, string2);
        this.targetFrame = ClientSettings.getFrame(clazz);
        this.refreshFrameState();
    }

    public FrameNavigationButtonComponent(String string, String string2, double d) {
        this.backgroundColor = FrameNavigationButtonComponent.J.W;
        this.iconVerticalOffset = 0;
        this.frameName = string;
        this.iconName = string2;
        this.fontScale = d;
        this.targetFrame = ClientSettings.findFrameByName(string);
        this.addClickListener(new FrameNavigationButtonClickListener(this, string));
        this.refreshFrameState();
    }

    public DoubleAnimation getExpansionAnimation() {
        return this.expansionAnimation;
    }

    @Deprecated
    public DoubleAnimation A$src$Lgg_vape_ui_click_animation_DoubleAnimation_$olnbbk() {
        return this.getExpansionAnimation();
    }

    static boolean setExpandedState(FrameNavigationButtonComponent frameNavigationButtonComponent, boolean bl) {
        frameNavigationButtonComponent.expanded = bl;
        return frameNavigationButtonComponent.expanded;
    }

    @Deprecated
    static boolean u(FrameNavigationButtonComponent frameNavigationButtonComponent, boolean bl) {
        return FrameNavigationButtonComponent.setExpandedState(frameNavigationButtonComponent, bl);
    }

    static DoubleAnimation getExpansionAnimation(FrameNavigationButtonComponent frameNavigationButtonComponent) {
        return frameNavigationButtonComponent.expansionAnimation;
    }

    @Deprecated
    static DoubleAnimation d(FrameNavigationButtonComponent frameNavigationButtonComponent) {
        return FrameNavigationButtonComponent.getExpansionAnimation(frameNavigationButtonComponent);
    }

    @Override
    public void refreshState() {
        this.refreshFrameState();
    }

    @Deprecated
    @Override
    public void i$src$V$c9opdk() {
        this.refreshState();
    }

    private void syncExpandedStateWithFrame(Frame frame) {
        if (frame != null) {
            if (frame.isVisible()) {
                if (!this.expansionAnimation.I$src$Z$c48gtw()) {
                    this.expansionAnimation.c();
                    this.expanded = true;
                }
            } else if (this.expansionAnimation.I$src$Z$c48gtw()) {
                this.expansionAnimation.Z();
                this.expanded = false;
            }
        }
    }

    @Override
    public void u() {
        if (this.hoverHighlighted && !this.isHovered()) {
            this.hoverHighlighted = false;
        }
        if (this.targetFrame == null) {
            this.targetFrame = ClientSettings.findFrameByName(this.frameName);
        }
        if (this.targetFrame != null) {
            this.syncExpandedStateWithFrame(this.targetFrame);
        }
    }

    @Override
    public void F() {
        this.hoverHighlighted = true;
    }

    public boolean isExpanded() {
        return this.expanded;
    }

    @Deprecated
    public boolean d$src$Z$16zklae() {
        return this.isExpanded();
    }

    @Override
    public void H() {
        float f = 6.72f;
        SmoothFontRenderer smoothFontRenderer = this.getFontRenderer(this.fontScale);
        double d = smoothFontRenderer.d(this.frameName);
        double d2 = this.n() + this.L() / 2.0 - d / 2.0;
        double d3 = this.n() + this.L() / 2.0 - (double)(this.iconSize / 2.0f);
        Color color = FrameNavigationButtonComponent.J.i;
        Color color2 = FrameNavigationButtonComponent.J.Z;
        if (this.hoverHighlighted) {
            color = FrameNavigationButtonComponent.J.m;
            color2 = FrameNavigationButtonComponent.J.A;
        }
        if (this.expanded) {
            color = FrameNavigationButtonComponent.J.m;
            color2 = J.z();
            if (this.hoverHighlighted) {
                color2 = ColorUtil.offsetRgb(color2, 30.0);
            }
        }
        GuiRenderPrimitives.C(this.G$src$D$1b2f02a(), this.n(), this.A(), this.L(), color);
        ImageRenderer.drawImage(this.backgroundColor, (float)this.G$src$D$1b2f02a() + (float)this.A() - 5.0f - 5.0f + this.expansionAnimation.getInterpolatedValue().floatValue(), (float)d3, EXPAND_ARROW_ICON, this.iconSize, this.iconSize, false);
        if (this.iconName != null) {
            smoothFontRenderer.d(this.frameName, this.G$src$D$1b2f02a() + 8.0 + (double)f + 5.0, (int)d2, color2);
            int n = (int)(ImageRenderer.getImageWidth(this.iconName) / (double)3.1f);
            int n2 = (int)(ImageRenderer.getImageHeight(this.iconName) / (double)3.1f);
            int n3 = (int)(d2 + smoothFontRenderer.d(this.frameName) / 2.0 - (double)((float)n2 / 2.0f));
            ImageRenderer.drawImage(color2, (int)this.G$src$D$1b2f02a() + 8, n3 += this.iconVerticalOffset, this.iconName, n, n2, false);
        } else {
            smoothFontRenderer.d(this.frameName, this.G$src$D$1b2f02a() + 8.0, d2, color2);
        }
    }

    public FrameNavigationButtonComponent setIconVerticalOffset(int n) {
        this.iconVerticalOffset = n;
        return this;
    }

    @Deprecated
    public FrameNavigationButtonComponent Q(int n) {
        return this.setIconVerticalOffset(n);
    }

    public void refreshFrameState() {
        if (this.targetFrame != null) {
            if (this.targetFrame.isVisible()) {
                this.expansionAnimation.C();
                this.expanded = true;
            } else if (this.expansionAnimation.I$src$Z$c48gtw()) {
                this.expansionAnimation.O();
                this.expanded = false;
            }
        } else {
            this.targetFrame = ClientSettings.findFrameByName(this.frameName);
        }
    }

    @Deprecated
    public void D$src$V$16hz67e() {
        this.refreshFrameState();
    }
}

