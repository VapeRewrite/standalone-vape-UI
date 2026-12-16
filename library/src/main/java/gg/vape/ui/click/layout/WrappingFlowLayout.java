package gg.vape.ui.click.layout;

import func.skidline.RectData;
import gg.vape.ui.click.component.GuiComponent;
import gg.vape.ui.click.layout.ComponentLayout;
import gg.vape.ui.click.layout.LayoutConstraints;
import java.util.ArrayList;
import java.util.List;

public class WrappingFlowLayout
extends ComponentLayout {
    private double wrapWidth;
    private double parentWidth;

    @Override
    public void layoutComponents() {
        this.resetDockedComponents();
        double d = this.getParentComponent().getX();
        double d2 = this.getParentComponent().getY();
        ArrayList<Double> arrayList = new ArrayList<Double>();
        double d3 = 0.0;
        double d4 = 0.0;
        List<GuiComponent> list = this.getComponents();
        for (int i = 0; i < list.size(); ++i) {
            GuiComponent guiComponent = list.get(i);
            if (!guiComponent.isVisible()) continue;
            LayoutConstraints layoutConstraints = this.getConstraintsByComponent().get(guiComponent);
            if (layoutConstraints.isAlignedRight()) {
                d = this.getParentComponent().getX() + this.parentWidth - guiComponent.getComponentWidth();
            }
            guiComponent.setX(d);
            guiComponent.setY(d2);
            if (!arrayList.contains(d2)) {
                arrayList.add(d2);
            }
            if (!this.getConstraintsByComponent().containsKey(guiComponent)) {
                d += guiComponent.getComponentWidth();
                continue;
            }
            boolean bl = layoutConstraints.wrapsAfter();
            if (!layoutConstraints.allowsWrapping() && i < list.size() - 1) {
                GuiComponent guiComponent2 = list.get(i + 1);
                double d5 = d - this.getParentComponent().getX();
                if (d5 + guiComponent.getComponentWidth() + guiComponent2.getComponentWidth() < this.wrapWidth) {
                    bl = false;
                }
            }
            if (guiComponent.getVisibleHeight() > d3) {
                d3 = guiComponent.getVisibleHeight();
            }
            if (bl) {
                double d6 = d - this.getParentComponent().getX();
                if (d6 > d4) {
                    d4 = d6;
                }
                d2 += d3;
                d = this.getParentComponent().getX();
                d3 = 0.0;
                continue;
            }
            d += guiComponent.getComponentWidth();
        }
        for (GuiComponent guiComponent : this.getComponents()) {
            this.getComponentBounds().put(guiComponent, new RectData(guiComponent.getX(), guiComponent.getY(), guiComponent.getComponentWidth(), guiComponent.getVisibleHeight()));
            if (!guiComponent.isVisible()) continue;
            double d7 = this.getParentComponent().getX();
            double d8 = this.getParentComponent().getY();
            double d9 = guiComponent.getX() + guiComponent.getComponentWidth() - d7;
            double d10 = guiComponent.getY() + guiComponent.getVisibleHeight() - d8;
            if (d9 > this.getContentWidth()) {
                this.setContentWidth(d9);
            }
            if (d10 > this.getContentHeight()) {
                this.setContentHeight(d10);
            }
            guiComponent.refreshState();
        }
        this.parentWidth = this.getParentComponent().getComponentWidth();
        if (this.centersChildrenVertically()) {
            this.centerChildrenVertically();
        }
    }

    @Override
    @Deprecated
    public void p() {
        this.layoutComponents();
    }

    public void setWrapWidth(double wrapWidth) {
        this.wrapWidth = wrapWidth;
    }

    @Deprecated
    public void o(double wrapWidth) {
        this.setWrapWidth(wrapWidth);
    }

    public WrappingFlowLayout(GuiComponent guiComponent) {
        super(guiComponent);
        this.wrapWidth = guiComponent.getComponentWidth();
    }

    public double getWrapWidth() {
        return this.wrapWidth;
    }

    @Deprecated
    public double B() {
        return this.getWrapWidth();
    }

}

