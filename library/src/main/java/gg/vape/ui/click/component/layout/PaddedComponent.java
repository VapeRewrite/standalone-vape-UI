package gg.vape.ui.click.component.layout;

import gg.vape.ui.click.GuiMouseEvent;
import gg.vape.ui.click.component.GuiComponent;
import gg.vape.ui.click.component.PanelComponent;
import gg.vape.ui.click.component.SpacerComponent;
import gg.vape.ui.click.frame.FrameComponent;
import gg.vape.ui.click.layout.ComponentLayout;
import java.awt.Color;
import org.jetbrains.annotations.Nullable;

public class PaddedComponent
extends FrameComponent {
    private final double leftPadding;
    private static final String WRAP_LAYOUT = "wrap";
    private final double bottomPadding;
    private double topPadding;
    private final SpacerComponent leftSpacer;
    private final FrameComponent contentPanel = new PanelComponent(0.0, 0.0);
    private final double rightPadding;
    private final SpacerComponent topSpacer;
    private final GuiComponent content;

    public FrameComponent getContentPanel() {
        return this.contentPanel;
    }

    @Deprecated
    public FrameComponent z$src$Lgg_vape_ui_click_frame_FrameComponent_$s47o9d() {
        return this.getContentPanel();
    }

    @Override
    public double x() {
        return this.contentPanel.getComponentLayout().getContentWidth() + this.rightPadding;
    }

    @Override
    public void setViewportHeightToContent() {
        super.setViewportHeightToContent();
        this.contentPanel.setViewportHeightToContent();
    }

    @Deprecated
    @Override
    public void C$src$V$nadrmg() {
        this.setViewportHeightToContent();
    }

    public GuiComponent getContent() {
        return this.content;
    }

    @Deprecated
    public GuiComponent H$src$Lgg_vape_ui_click_component_GuiComponent_$kfnvup() {
        return this.getContent();
    }

    @Override
    public double C() {
        this.contentPanel.Y(this.contentPanel.getComponentLayout().getContentHeight());
        this.contentPanel.o(this.contentPanel.getComponentLayout().getContentWidth());
        return this.contentPanel.L() + this.topPadding + this.bottomPadding;
    }

    @Override
    public void v() {
    }

    @Override
    public void g(GuiMouseEvent guiMouseEvent) {
    }

    public PaddedComponent(double d, double d2, double d3, double d4, GuiComponent guiComponent) {
        this.topPadding = d;
        this.bottomPadding = d2;
        this.leftPadding = d3;
        this.rightPadding = d4;
        this.content = guiComponent;
        ComponentLayout componentLayout = this.getComponentLayout();
        componentLayout.setNormalizeRowWidths(false);
        componentLayout.setLayoutChildrenVertically(false);
        componentLayout.setFitRowsToWidth(false);
        componentLayout.setEqualizeRowHeights(false);
        componentLayout.setScaleRowsToMatchWidestWidth(false);
        componentLayout.setDefaultConstraints(WRAP_LAYOUT);
        this.topSpacer = new SpacerComponent(0.0, d);
        this.leftSpacer = new SpacerComponent(d3, 0.0);
        this.contentPanel.addChildren(this.leftSpacer, guiComponent);
        this.addChildren(this.topSpacer, this.contentPanel);
        this.contentPanel.setShowDisabledOverlay(false);
        this.setShowDisabledOverlay(false);
    }

    public double getRightPadding() {
        return this.rightPadding;
    }

    @Deprecated
    public double o$src$D$1nnrfcl() {
        return this.getRightPadding();
    }

    public double h() {
        return this.bottomPadding;
    }

    @Override
    public void Y() {
    }

    public void N(double d) {
        this.topPadding = d;
        this.topSpacer.Y(d);
        this.topSpacer.setShowDisabledOverlay(true);
        this.topSpacer.setDisabledOverlayColor(Color.magenta);
    }

    public double getLeftPadding() {
        return this.leftPadding;
    }

    @Deprecated
    public double c$src$D$1nh5w89() {
        return this.getLeftPadding();
    }


    public PaddedComponent(double d, GuiComponent guiComponent) {
        this(d, d, guiComponent);
    }

    @Nullable
    public <T extends GuiComponent> T t(Class<T> clazz) {
        return (T)(clazz.isInstance(this.content) ? (GuiComponent)clazz.cast(this.content) : null);
    }

    public PaddedComponent(double d, double d2, GuiComponent guiComponent) {
        this(d2, d2, d, d, guiComponent);
    }
}

