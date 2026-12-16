package gg.vape.ui.click.frame;

import gg.vape.Vape;
import gg.vape.ui.click.component.GuiComponent;
import gg.vape.ui.click.component.PanelComponent;
import gg.vape.ui.click.frame.AnchoredPopupContentActivityPanel;
import gg.vape.ui.click.frame.AnchoredPopupFrameCloseMouseListener;
import gg.vape.ui.click.frame.AnchoredPopupFrameOutsideCloseMouseListener;
import gg.vape.ui.click.frame.PopupFrame;
import gg.vape.utils.render.GuiRenderPrimitives;
import gg.vape.wrapper.impl.Minecraft;
import java.awt.Color;
import org.jetbrains.annotations.Nullable;

public class AnchoredPopupFrame
extends PopupFrame {
    private boolean customVerticalOffsetEnabled = false;
    private GuiComponent popupContent;
    private boolean popupPlacedAboveAnchor = false;
    private double popupTopY;
    private boolean automaticPlacementEnabled = true;
    private double customVerticalOffset = 0.0;
    @Nullable
    private Runnable closeCallback;
    private PanelComponent popupPanel;
    private double connectorY;

    @Override
    @Nullable
    @Deprecated
    public <T extends GuiComponent> T k(Class<T> clazz) {
        return this.getPopupContent(clazz);
    }

    @Override
    @Nullable
    public <T extends GuiComponent> T getPopupContent(Class<T> componentType) {
        return componentType.isInstance(this.popupContent) ? componentType.cast(this.popupContent) : null;
    }

    @Override
    public boolean t() {
        return super.t() || this.popupContent.isMouseCursorOver();
    }

    private void clampPopupOffsetsToScreen() {
        int n = (int)(this.getAnchorComponent().getX() + this.getAnchorComponent().getComponentWidth() / 2.0 - this.getRootFrame().getX());
        int n2 = (int)(this.getAnchorComponent().getY() + this.getAnchorComponent().getRenderedHeight() / 2.0 - this.getRootFrame().getY());
        int n3 = (int)(this.G$src$D$1b2f02a() + (double)n);
        int n4 = (int)(this.n() + (double)n2);
        int n5 = (int)((double)n3 + this.popupContent.A());
        int n6 = (int)((double)n4 + this.popupContent.L());
        double d = Vape.INSTANCE.getClientSettings().getGuiScaleFactor();
        int n7 = (int)((double)Minecraft.J() / 2.0 / d);
        int n8 = (int)((double)Minecraft.h() / 2.0 / d);
        int n9 = n7 - n5;
        int n10 = n8 - n6;
        if (n9 < 0) {
            n += n9;
        }
        if (n10 < 0) {
            n2 += n10;
        }
        String string = "offsetx " + n + ", offsety " + n2;
        this.popupPanel.getComponentLayout().z(this.popupContent, string);
    }

    public void setVerticalAnchorOffset(double offset) {
        this.customVerticalOffsetEnabled = true;
        this.customVerticalOffset = offset;
    }

    @Nullable
    public Runnable getCloseCallback() {
        return this.closeCallback;
    }

    @Deprecated
    public Runnable M$src$Ljava_lang_Runnable_$1vl47b8() {
        return this.getCloseCallback();
    }

    public void setCloseCallback(@Nullable Runnable callback) {
        this.closeCallback = callback;
    }

    @Deprecated
    public void z(@Nullable Runnable callback) {
        this.setCloseCallback(callback);
    }

    @Deprecated
    public void m(double offset) {
        this.setVerticalAnchorOffset(offset);
    }

    @Override
    public void c() {
        this.setX(this.getRootFrame().getX());
        this.setY(this.getRootFrame().getY());
        if (this.automaticPlacementEnabled) {
            this.updateConnectorPosition();
            this.calculateAndApplyPopupPosition();
            this.refreshLayoutAfterChildrenChange();
            super.c();
            this.renderAnchorConnector();
        } else {
            this.clampPopupOffsetsToScreen();
            this.refreshLayoutAfterChildrenChange();
            super.c();
        }
    }

    @Override
    public boolean G(double d, double d2) {
        return super.G(d, d2) || this.popupContent.isMouseCursorOver();
    }


    private void updatePopupOrientation(double popupBottom, double anchorBottom) {
        if (popupBottom > anchorBottom) {
            this.popupPlacedAboveAnchor = true;
            this.popupTopY = this.getAnchorComponent().getY() - 0.5;
            this.connectorY = this.getAnchorComponent().getY() - 0.5;
        } else {
            this.popupPlacedAboveAnchor = false;
        }
    }

    private int getVerticalOffsetForPlacement(boolean placedAboveAnchor) {
        if (placedAboveAnchor) {
            return (int)(this.getAnchorComponent().getY() - this.popupContent.getRenderedHeight() - this.getRootFrame().getY());
        }
        return (int)(this.popupTopY - this.getRootFrame().getY());
    }

    private void renderAnchorConnector() {
        double d = this.getAnchorComponent().getX() + this.getAnchorComponent().getComponentWidth() / 2.0;
        double d2 = d - 4.0;
        double d3 = this.connectorY;
        double d4 = this.connectorY + (double)(this.popupPlacedAboveAnchor ? 3 : -3);
        double d5 = d + 4.0;
        double d6 = d3;
        GuiRenderPrimitives.U(d2, d3, d, d4, d5, d6, this.popupContent.getDisabledOverlayColor());
    }

    private void updateConnectorPosition() {
        this.connectorY = this.getAnchorComponent().getY() + this.getAnchorComponent().getRenderedHeight() + 4.0;
    }

    private void applyCustomVerticalOffset() {
        if (this.customVerticalOffsetEnabled) {
            double d = this.getAnchorComponent().getY() + this.customVerticalOffset;
            this.popupTopY = d - this.popupContent.L();
            this.connectorY = d;
            this.popupPlacedAboveAnchor = true;
        }
    }

    private void calculateAndApplyPopupPosition() {
        this.popupTopY = this.getAnchorComponent().getY() + this.getAnchorComponent().getRenderedHeight() + 4.0;
        double d = this.popupTopY + this.popupContent.L();
        double d2 = this.getRootFrame().getY() + this.getRootFrame().getRenderedHeight();
        this.updatePopupOrientation(d, d2);
        this.applyCustomVerticalOffset();
        boolean bl = this.popupPlacedAboveAnchor;
        if (this.customVerticalOffsetEnabled) {
            this.popupPlacedAboveAnchor = false;
        }
        int n = this.getVerticalOffsetForPlacement(this.popupPlacedAboveAnchor);
        this.popupPlacedAboveAnchor = bl;
        int n2 = (int)(this.getAnchorComponent().getX() + this.getAnchorComponent().getComponentWidth() / 2.0 - this.getRootFrame().getX() - this.popupContent.getComponentWidth() / 2.0);
        String string = "offsetx " + n2 + ", offsety " + n;
        this.popupPanel.getComponentLayout().z(this.popupContent, string);
    }

    static Runnable getCloseCallback(AnchoredPopupFrame anchoredPopupFrame) {
        return anchoredPopupFrame.getCloseCallback();
    }

    @Deprecated
    static Runnable b(AnchoredPopupFrame anchoredPopupFrame) {
        return AnchoredPopupFrame.getCloseCallback(anchoredPopupFrame);
    }

    public AnchoredPopupFrame(GuiComponent guiComponent, GuiComponent guiComponent2) {
        super(guiComponent, new AnchoredPopupContentActivityPanel(0.0, 0.0, guiComponent2));
        this.popupContent = guiComponent2;
        this.popupPanel = (PanelComponent)this.getPopupContentComponent();
        this.popupPanel.h(guiComponent2, new Object[0]);
        this.popupPanel.setDisabledOverlayColor(new Color(0, 0, 0, 130));
        this.popupPanel.setShowDisabledOverlay(true);
        this.popupPanel.setViewportHeightToContent();
        this.popupPanel.setExplicitWidth(this.getRootFrame().getComponentWidth());
        this.popupPanel.setExplicitHeight(this.getRootFrame().getRenderedHeight() + (double)(this.getRootFrame().hasHeaderBottomPadding() ? 2 : 0));
        this.popupPanel.addMouseListener(new AnchoredPopupFrameCloseMouseListener(this));
        this.addGlobalMouseListener(new AnchoredPopupFrameOutsideCloseMouseListener(this, guiComponent2));
    }

    public void setAutomaticPlacementEnabled(boolean enabled) {
        this.automaticPlacementEnabled = enabled;
    }

    @Deprecated
    public void O(boolean enabled) {
        this.setAutomaticPlacementEnabled(enabled);
    }
}

