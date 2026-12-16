package gg.vape.ui.click.frame;

import gg.vape.friend.ui.OnlineCombatStatsSettingsFrame;
import gg.vape.ui.click.GuiMouseEvent;
import gg.vape.ui.click.component.IconButtonComponent;
import gg.vape.ui.click.frame.CollapsibleFrame;
import gg.vape.ui.click.frame.Frame;
import gg.vape.ui.click.frame.FrameHeaderComponent;
import gg.vape.ui.click.frame.SettingsFrameHeaderCollapseClickListener;
import gg.vape.ui.click.frame.SettingsFrameHeaderToggleClickListener;
import gg.vape.ui.font.SmoothFontRenderer;
import gg.vape.utils.render.ImageRenderer;
import java.awt.Color;

public class SettingsFrameHeaderComponent
extends FrameHeaderComponent {
    private String title;
    private IconButtonComponent pinButton;
    private String iconResource;
    private IconButtonComponent collapseButton = new IconButtonComponent("settingdots");

    @Override
    public void u() {
    }

    @Override
    public void F() {
    }

    public IconButtonComponent getCollapseButton() {
        return this.collapseButton;
    }

    @Deprecated
    public IconButtonComponent x$src$Lgg_vape_ui_click_component_IconButtonComponent_$x1h5th() {
        return this.getCollapseButton();
    }

    private void renderHeader() {
        SmoothFontRenderer smoothFontRenderer = this.getFontRenderer(0.9);
        Color color = SettingsFrameHeaderComponent.J.A;
        double d = smoothFontRenderer.d(this.title);
        float f = (float)ImageRenderer.getImageWidth(this.iconResource) / 3.5f;
        float f2 = (float)ImageRenderer.getImageHeight(this.iconResource) / 3.5f;
        double d2 = this.n() + this.L() / 2.0 - d / 2.0 + 1.0;
        double d3 = this.n() + this.L() / 2.0 - (double)(f2 / 2.0f) + 1.0;
        double d4 = this.G$src$D$1b2f02a() + 6.0;
        this.pinButton.setImageDivisor(3.5);
        this.collapseButton.setImageDivisor(3.2);
        smoothFontRenderer.d(this.title, d4 + (double)f + 4.0, d2, color);
        ImageRenderer.drawImage(color, (float)d4, (float)d3, this.iconResource, f, f2, false);
        this.pinButton.setOverrideColor(this.getContainingFrame().isPinned() ? SettingsFrameHeaderComponent.J.f : SettingsFrameHeaderComponent.J.W.darker());
        this.pinButton.K(this.G$src$D$1b2f02a() + this.A() - 20.0);
        this.pinButton.S(this.n() + 1.0);
        this.pinButton.Y(this.L());
        this.pinButton.o(10.0);
        this.collapseButton.setOverrideColor(this.getContainingFrame() instanceof CollapsibleFrame && !((CollapsibleFrame)((Object)this.getContainingFrame())).isCollapseStateActive() ? SettingsFrameHeaderComponent.J.f : null);
        this.collapseButton.K(this.G$src$D$1b2f02a() + this.A() - 12.0);
        this.collapseButton.S(this.n() + 1.0);
        this.collapseButton.Y(this.L());
    }

    @Override
    public void H() {
        this.renderHeader();
    }

    @Override
    public void g(GuiMouseEvent guiMouseEvent) {
    }

    public SettingsFrameHeaderComponent(Frame frame, String string, String string2) {
        super(frame);
        this.pinButton = new IconButtonComponent("newpin");
        this.iconResource = string;
        this.title = string2;
        this.pinButton.addClickListener(new SettingsFrameHeaderToggleClickListener(this));
        this.collapseButton.addClickListener(new SettingsFrameHeaderCollapseClickListener(this, frame));
        this.addChildren(this.collapseButton, this.pinButton);
        this.pinButton.setImageDivisor(3.5);
    }

    @Override
    public void I() {
        if (this.getContainingFrame() instanceof CollapsibleFrame && !((CollapsibleFrame)((Object)this.getContainingFrame())).isCollapseStateActive() && !(this.getContainingFrame() instanceof OnlineCombatStatsSettingsFrame)) {
            ((CollapsibleFrame)((Object)this.getContainingFrame())).toggleCollapseState();
        }
    }

}

