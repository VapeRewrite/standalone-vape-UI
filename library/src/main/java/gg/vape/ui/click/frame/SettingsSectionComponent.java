package gg.vape.ui.click.frame;

import gg.vape.ui.click.component.GuiComponent;
import gg.vape.ui.click.component.gui.InteractiveComponent;
import gg.vape.ui.font.SmoothFontRenderer;
import gg.vape.utils.render.GuiRenderPrimitives;
import gg.vape.utils.render.ImageRenderer;
import java.awt.Color;

public class SettingsSectionComponent
extends InteractiveComponent {
    private Color iconColor;
    private float Ah = 4.0f;
    private String title;
    private final GuiComponent[] components;
    private static final String cb = "expandarrow";
    private double titleFontScale;
    private boolean hoverHighlighted;

    @Override
    public void I() {
    }

    @Override
    public void F() {
        this.hoverHighlighted = true;
    }

    @Override
    public void u() {
        if (this.hoverHighlighted && !this.isHovered()) {
            this.hoverHighlighted = false;
        }
    }

    @Override
    public void H() {
        float f = 6.88f;
        SmoothFontRenderer smoothFontRenderer = this.getFontRenderer(this.titleFontScale);
        double d = smoothFontRenderer.d(this.title);
        double d2 = this.n() + this.L() / 2.0 - d / 2.0;
        double d3 = this.n() + this.L() / 2.0 - (double)(f / 2.0f);
        double d4 = this.n() + this.L() / 2.0 - (double)(this.Ah / 2.0f);
        Color color = SettingsSectionComponent.J.t;
        Color color2 = SettingsSectionComponent.J.Z;
        if (this.hoverHighlighted) {
            color = SettingsSectionComponent.J.m;
            color2 = SettingsSectionComponent.J.A;
        }
        GuiRenderPrimitives.C(this.G$src$D$1b2f02a(), this.n(), this.A(), this.L(), color);
        ImageRenderer.drawImage(this.iconColor, (float)this.G$src$D$1b2f02a() + (float)this.A() - 5.0f - 5.0f, (float)d4, cb, this.Ah, this.Ah, false);
        smoothFontRenderer.d(this.title, this.G$src$D$1b2f02a() + 5.0, d2, color2);
    }

    public SettingsSectionComponent(String string, double d, GuiComponent ... guiComponentArray) {
        this.iconColor = SettingsSectionComponent.J.W;
        this.title = string;
        this.titleFontScale = d;
        this.components = guiComponentArray;
    }

    @Override
    public double x() {
        return 110.0;
    }

    public String getTitle() {
        return this.title;
    }

    @Deprecated
    public String A$src$Ljava_lang_String_$9tmd4u() {
        return this.getTitle();
    }

    public GuiComponent[] getComponents() {
        return this.components;
    }

    @Deprecated
    public GuiComponent[] n$src$ALgg_vape_ui_click_component_GuiComponent_$ay9kg5() {
        return this.getComponents();
    }


    @Override
    public double C() {
        return 20.0;
    }
}

