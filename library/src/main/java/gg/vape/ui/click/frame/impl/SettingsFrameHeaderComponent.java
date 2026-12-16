package gg.vape.ui.click.frame.impl;

import gg.vape.ui.click.GuiMouseEvent;
import gg.vape.ui.click.component.GuiClickListener;
import gg.vape.ui.click.component.IconButtonComponent;
import gg.vape.ui.click.component.SquareIconButtonComponent;
import gg.vape.ui.click.frame.Frame;
import gg.vape.ui.click.frame.FrameHeaderComponent;
import gg.vape.ui.click.frame.impl.SettingsFrameHeaderPrimaryButtonClickHandler;
import gg.vape.ui.click.frame.impl.SettingsFrameHeaderSecondaryButtonClickHandler;
import gg.vape.ui.font.SmoothFontRenderer;
import java.awt.Color;

public class SettingsFrameHeaderComponent
extends FrameHeaderComponent {
    private String title;
    private GuiClickListener primaryClickListener;
    private GuiClickListener secondaryClickListener;
    private IconButtonComponent backButton = new IconButtonComponent("moduleback");
    private SquareIconButtonComponent closeButton = new SquareIconButtonComponent("newclose", 1.5);
    private float titleFontScale;

    static GuiClickListener getSecondaryClickListener(SettingsFrameHeaderComponent header) {
        return header.secondaryClickListener;
    }

    @Deprecated
    static GuiClickListener D(SettingsFrameHeaderComponent header) {
        return getSecondaryClickListener(header);
    }

    @Override
    public void u() {
    }

    public SettingsFrameHeaderComponent(Frame frame, String string) {
        this(frame, string, 1.0f);
    }

    static GuiClickListener getPrimaryClickListener(SettingsFrameHeaderComponent header) {
        return header.primaryClickListener;
    }

    @Deprecated
    static GuiClickListener O(SettingsFrameHeaderComponent header) {
        return getPrimaryClickListener(header);
    }

    public SettingsFrameHeaderComponent(Frame frame, String string, float f) {
        super(frame);
        this.title = string;
        this.titleFontScale = f;
        this.backButton.addClickListener(new SettingsFrameHeaderSecondaryButtonClickHandler(this));
        this.addChildren(this.backButton);
        this.closeButton.addClickListener(new SettingsFrameHeaderPrimaryButtonClickHandler(this, frame));
        this.addChildren(this.closeButton);
    }

    public SettingsFrameHeaderComponent setPrimaryClickListener(GuiClickListener guiClickListener) {
        this.primaryClickListener = guiClickListener;
        return this;
    }

    @Deprecated
    public SettingsFrameHeaderComponent n(GuiClickListener guiClickListener) {
        return this.setPrimaryClickListener(guiClickListener);
    }

    @Override
    public void g(GuiMouseEvent guiMouseEvent) {
    }

    @Override
    public void I() {
    }

    @Override
    public void H() {
        SmoothFontRenderer smoothFontRenderer = this.getFontRenderer(0.9);
        Color color = SettingsFrameHeaderComponent.J.A;
        double d = smoothFontRenderer.d(this.title);
        double d2 = this.n() + this.L() / 2.0 - d / 2.0 + 1.0;
        smoothFontRenderer.d(this.title, this.G$src$D$1b2f02a() + 10.0 + 8.0, d2, color);
        this.backButton.K(this.G$src$D$1b2f02a() + 5.0 - 2.0);
        this.backButton.S(this.n() + 1.0);
        this.backButton.Y(this.L());
        this.backButton.setImageDivisor(3.5);
        this.closeButton.K(this.G$src$D$1b2f02a() + this.A() - 13.0);
        this.closeButton.S(this.n() + 1.0);
        this.closeButton.Y(this.L());
        this.closeButton.setIconScale(1.2f);
        this.closeButton.setImageDivisor(3.5);
    }

    public SettingsFrameHeaderComponent setSecondaryClickListener(GuiClickListener guiClickListener) {
        this.secondaryClickListener = guiClickListener;
        return this;
    }

    @Deprecated
    public SettingsFrameHeaderComponent f(GuiClickListener guiClickListener) {
        return this.setSecondaryClickListener(guiClickListener);
    }

    @Override
    public void F() {
    }
}
