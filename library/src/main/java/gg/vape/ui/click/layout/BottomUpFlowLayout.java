package gg.vape.ui.click.layout;

import func.skidline.RectData;
import gg.vape.ui.click.component.GuiComponent;
import gg.vape.ui.click.layout.ComponentLayout;
import gg.vape.ui.click.layout.LayoutConstraints;
import java.util.ArrayList;
import java.util.List;

public class BottomUpFlowLayout
extends ComponentLayout {
    public BottomUpFlowLayout(GuiComponent guiComponent) {
        super(guiComponent);
    }


    @Override
    public void layoutComponents() {
        this.resetDockedComponents();
        double d = this.getParentComponent().getX();
        double d2 = this.getParentComponent().getY() + this.getParentComponent().getRenderedHeight();
        ArrayList<Double> arrayList = new ArrayList<Double>();
        double d3 = 0.0;
        List<GuiComponent> list = this.getComponents();
        for (int i = list.size() - 1; i >= 0; --i) {
            GuiComponent guiComponent = list.get(i);
            if (!guiComponent.isVisible()) continue;
            LayoutConstraints layoutConstraints = this.getConstraintsByComponent().get(guiComponent);
            if (layoutConstraints.isAlignedRight()) {
                d = this.getParentComponent().getX() + this.getParentComponent().getComponentWidth() - guiComponent.getComponentWidth();
            }
            guiComponent.setX(d);
            guiComponent.setY(d2 - guiComponent.getVisibleHeight());
            if (!arrayList.contains(d2)) {
                arrayList.add(d2);
            }
            if (!this.getConstraintsByComponent().containsKey(guiComponent)) {
                d += guiComponent.getComponentWidth();
                continue;
            }
            boolean bl = layoutConstraints.wrapsAfter();
            if (guiComponent.getRenderedHeight() > d3) {
                d3 = guiComponent.getVisibleHeight();
            }
            if (bl || layoutConstraints.isAlignedRight()) {
                d2 -= d3;
                d = this.getParentComponent().getX();
                d3 = 0.0;
                continue;
            }
            d += guiComponent.getComponentWidth();
        }
        for (GuiComponent guiComponent : this.getComponents()) {
            this.getComponentBounds().put(guiComponent, new RectData(guiComponent.getX(), guiComponent.getY(), guiComponent.getComponentWidth(), guiComponent.getRenderedHeight()));
            if (!guiComponent.isVisible()) continue;
            double d4 = this.getParentComponent().getX();
            double d5 = this.getParentComponent().getY() + this.getParentComponent().getRenderedHeight();
            double d6 = guiComponent.getX() + guiComponent.getComponentWidth() - d4;
            double d7 = d5 - guiComponent.getY();
            if (d6 > this.getContentWidth()) {
                this.setContentWidth(d6);
            }
            if (d7 > this.getContentHeight()) {
                this.setContentHeight(d7);
            }
            guiComponent.refreshState();
        }
    }

    @Override
    @Deprecated
    public void p() {
        this.layoutComponents();
    }
}

