package gg.vape.ui.click.frame.impl;

import gg.vape.ui.click.component.gui.InteractiveComponent;
import gg.vape.ui.font.SmoothFontRenderer;
import gg.vape.utils.render.GuiRenderPrimitives;
import gg.vape.utils.render.ImageRenderer;
import java.awt.Color;

public class ClientSettingsFrameSectionLabelComponent
extends InteractiveComponent {
    private final String label;
    private boolean highlighted;
    private final Color arrowColor;
    private final double fontScale;
    private float arrowIconSize = 4.0f;
    private static final String EXPAND_ARROW_ICON = "expandarrow";

    @Override
    public double C() {
        return 20.0;
    }

    @Override
    public void I() {
    }


    public ClientSettingsFrameSectionLabelComponent(String label) {
        this(label, 0.9);
    }

    @Override
    public double x() {
        return 110.0;
    }

    @Override
    public void F() {
        this.highlighted = true;
    }

    @Override
    public void H() {
        SmoothFontRenderer fontRenderer = this.getFontRenderer(this.fontScale);
        double labelTextHeight = fontRenderer.d(this.label);
        double labelY = this.getY() + this.getRenderedHeight() / 2.0 - labelTextHeight / 2.0;
        double arrowIconY = this.getY() + this.getRenderedHeight() / 2.0 - (double)(this.arrowIconSize / 2.0f);
        Color backgroundColor = ClientSettingsFrameSectionLabelComponent.J.i;
        Color labelColor = ClientSettingsFrameSectionLabelComponent.J.Z;
        if (this.highlighted) {
            backgroundColor = ClientSettingsFrameSectionLabelComponent.J.m;
            labelColor = ClientSettingsFrameSectionLabelComponent.J.A;
        }
        GuiRenderPrimitives.C(this.getX(), this.getY(), this.getComponentWidth(), this.getRenderedHeight(), backgroundColor);
        ImageRenderer.drawImage(this.arrowColor, (float)this.getX() + (float)this.getComponentWidth() - 5.0f - 5.0f, (float)arrowIconY, EXPAND_ARROW_ICON, this.arrowIconSize, this.arrowIconSize, false);
        fontRenderer.d(this.label, this.getX() + 5.0, labelY, labelColor);
    }

    public ClientSettingsFrameSectionLabelComponent(String label, double fontScale) {
        this.arrowColor = ClientSettingsFrameSectionLabelComponent.J.W;
        this.label = label;
        this.fontScale = fontScale;
    }

    @Override
    public void u() {
        if (this.highlighted && !this.isHovered()) {
            this.highlighted = false;
        }
    }
}

