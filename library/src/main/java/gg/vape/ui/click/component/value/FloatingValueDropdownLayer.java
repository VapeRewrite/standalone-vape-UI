package gg.vape.ui.click.component.value;

import gg.vape.module.none.ClientSettings;
import gg.vape.ui.click.component.GuiComponent;
import gg.vape.ui.click.component.value.AbstractListValueComponent;
import gg.vape.ui.click.frame.Frame;
import gg.vape.ui.click.frame.FrameComponent;
import gg.vape.wrapper.impl.Minecraft;

public abstract class FloatingValueDropdownLayer<T extends AbstractListValueComponent>
extends Frame {
    private double lastSourceX;
    private boolean visibleLastTick;
    private T sourceComponent;
    private double lastSourceY;

    @Override
    public boolean isVisible() {
        return this.sourceComponent != null && ((GuiComponent)this.sourceComponent).isVisible() && ((GuiComponent)this.sourceComponent).getParentFrameComponent() != null && ((GuiComponent)this.sourceComponent).getParentFrameComponent().isVisible() && ((AbstractListValueComponent)this.sourceComponent).isExpanded();
    }

    @Override
    public void u() {
        super.u();
        boolean visible = this.isVisible();
        if (visible && !this.visibleLastTick) {
            this.refreshContents();
        }
        this.visibleLastTick = visible;
    }

    @Override
    public void v() {
    }

    public void updatePosition() {
        if (this.sourceComponent == null || ((GuiComponent)this.sourceComponent).getParentFrameComponent() == null) {
            return;
        }
        double preferredX = ((GuiComponent)this.sourceComponent).getContainingFrame().G$src$D$1b2f02a() + ((GuiComponent)this.sourceComponent).getContainingFrame().A() + 1.0;
        if (preferredX != this.lastSourceX || ((GuiComponent)this.sourceComponent).n() != this.lastSourceY) {
            double targetY = ((GuiComponent)this.sourceComponent).n();
            FrameComponent frameComponent = ((GuiComponent)this.sourceComponent).getParentFrameComponent();
            if (frameComponent.k$src$Z$if6xeb()) {
                targetY = Math.min(targetY, frameComponent.n() + frameComponent.getViewportHeight() - ((GuiComponent)this.sourceComponent).L());
                targetY = Math.max(targetY, frameComponent.n() + (frameComponent.getHeaderComponent() != null ? frameComponent.getHeaderComponent().L() : 0.0));
            }
            double screenCenterX = Minecraft.J() / 2;
            if (preferredX + this.A() / 2.0 > screenCenterX) {
                this.M(preferredX - ((GuiComponent)this.sourceComponent).getContainingFrame().A() - this.A() - 2.0, targetY);
            } else {
                this.M(preferredX, targetY);
            }
            this.lastSourceX = ((GuiComponent)this.sourceComponent).G$src$D$1b2f02a();
            this.lastSourceY = ((GuiComponent)this.sourceComponent).n();
        }
    }

    @Override
    public void Y() {
        if (this.sourceComponent == null || ((GuiComponent)this.sourceComponent).getParentFrameComponent() == null) {
            return;
        }
        ClientSettings.INSTANCE.replaceFrame(((GuiComponent)this.sourceComponent).getParentFrameComponent().getContainingFrame(), this);
    }


    public abstract void refreshContents();

    public T getSourceComponent() {
        return this.sourceComponent;
    }

    @Override
    public String getName() {
        if (this.sourceComponent == null) {
            return "sidecar_" + this.hashCode();
        }
        return "sidecar_" + this.sourceComponent.hashCode();
    }

    public FloatingValueDropdownLayer(T sourceComponent) {
        this.setDisabledOverlayColor(FloatingValueDropdownLayer.J.i);
        this.getComponentLayout().setLayoutChildrenVertically(false);
        this.getComponentLayout().setDefaultConstraints("wrap");
        this.K(300.0);
        this.S(100.0);
        this.sourceComponent = sourceComponent;
        this.Y(false);
        this.L(false, false);
    }
}

