package gg.vape.ui.click.layout;

import gg.vape.ui.click.component.GuiComponent;
import gg.vape.ui.click.component.layout.PaddedComponent;
import gg.vape.ui.click.layout.ComponentLayout;
import gg.vape.ui.click.layout.LayoutConstraints;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class ClickGuiContentLayout
extends ComponentLayout {
    private double measuredRowWeight = -1.0;
    private boolean requireExplicitWeights;
    private final Map<GuiComponent, Double> responsiveWidthRatios = new HashMap<GuiComponent, Double>();
    private boolean responsiveWidthEnabled;
    private double cachedIntrinsicRowWidth = -1.0;
    private double previousParentWidth = -1.0;
    private static final double DEFAULT_COMPONENT_WEIGHT = 1.0;

    public void setPreviousParentWidth(double previousParentWidth) {
        this.previousParentWidth = previousParentWidth;
    }

    @Deprecated
    public void G(double previousParentWidth) {
        this.setPreviousParentWidth(previousParentWidth);
    }

    public Map<GuiComponent, Double> getResponsiveWidthRatios() {
        return this.responsiveWidthRatios;
    }

    @Deprecated
    public Map<GuiComponent, Double> f() {
        return this.getResponsiveWidthRatios();
    }

    public void setResponsiveWidthEnabled(boolean enabled) {
        this.responsiveWidthEnabled = enabled;
    }

    @Deprecated
    public void C(boolean enabled) {
        this.setResponsiveWidthEnabled(enabled);
    }

    public double getCachedIntrinsicRowWidth() {
        return this.cachedIntrinsicRowWidth;
    }

    @Deprecated
    public double B() {
        return this.getCachedIntrinsicRowWidth();
    }

    @Override
    public void layoutComponents() {
        super.layoutComponents();
        this.updateResponsiveLayout();
    }

    @Override
    @Deprecated
    public void p() {
        this.layoutComponents();
    }

    private boolean isResizableComponent(GuiComponent component) {
        return component.isVisible() && !this.isDocked(component);
    }

    public void resetResponsiveWidthMetrics() {
        this.clearResponsiveWidthMetrics();
    }

    @Deprecated
    public void n() {
        this.resetResponsiveWidthMetrics();
    }

    private static List lambda$groupComponentsByRow(Double d) {
        return new ArrayList();
    }

    private void clearResponsiveWidthMetrics() {
        this.cachedIntrinsicRowWidth = -1.0;
        this.measuredRowWeight = -1.0;
        this.previousParentWidth = -1.0;
    }

    public void setRequireExplicitWeights(boolean requireExplicitWeights) {
        this.requireExplicitWeights = requireExplicitWeights;
    }

    @Deprecated
    public void h(boolean requireExplicitWeights) {
        this.setRequireExplicitWeights(requireExplicitWeights);
    }

    private void measureRowMetrics(List<GuiComponent> components) {
        double d = 0.0;
        double d2 = 0.0;
        for (GuiComponent guiComponent : components) {
            d += guiComponent.getComponentWidth();
            LayoutConstraints layoutConstraints = this.getConstraintsByComponent().get(guiComponent);
            if (layoutConstraints != null && layoutConstraints.hasWeight()) {
                d2 += layoutConstraints.getWeight();
                continue;
            }
            d2 += 1.0;
        }
        this.cachedIntrinsicRowWidth = d;
        this.measuredRowWeight = d2;
        GuiComponent guiComponent = this.getParentComponent();
        if (guiComponent != null) {
            this.previousParentWidth = guiComponent.getComponentWidth();
        }
    }

    private void distributeRowWidth(List<GuiComponent> components, double availableWidth, double weightOverride) {
        Object object;
        if (components.isEmpty()) {
            return;
        }
        double d3 = 0.0;
        int n = 0;
        for (GuiComponent guiComponent : components) {
            object = this.getConstraintsByComponent().get(guiComponent);
            if (object == null || !((LayoutConstraints)object).hasWeight()) continue;
            d3 += ((LayoutConstraints)object).getWeight();
            ++n;
        }
        if (this.requireExplicitWeights && n == 0) {
            return;
        }
        for (GuiComponent guiComponent : components) {
            object = this.getConstraintsByComponent().get(guiComponent);
            if (object != null && ((LayoutConstraints)object).hasWeight()) continue;
            d3 += 1.0;
        }
        if (this.responsiveWidthEnabled && weightOverride > 0.0) {
            d3 = weightOverride;
        }
        double d4 = this.getParentComponent().getX();
        for (GuiComponent guiComponent : components) {
            if (this.responsiveWidthRatios.containsKey(guiComponent)) {
                guiComponent.setX(d4);
                d4 += guiComponent.getComponentWidth();
                continue;
            }
            LayoutConstraints layoutConstraints = this.getConstraintsByComponent().get(guiComponent);
            double d5 = layoutConstraints != null && layoutConstraints.hasWeight() ? layoutConstraints.getWeight() : DEFAULT_COMPONENT_WEIGHT;
            double d6 = d5 / d3 * availableWidth;
            guiComponent.setX(d4);
            guiComponent.setUseExplicitWidth(true);
            this.setComponentWidth(guiComponent, d6);
            d4 += d6;
        }
    }

    private Map<Double, List<GuiComponent>> groupComponentsByRow() {
        LinkedHashMap<Double, List<GuiComponent>> linkedHashMap = new LinkedHashMap<Double, List<GuiComponent>>();
        for (GuiComponent guiComponent : this.getComponents()) {
            if (!guiComponent.isVisible() || this.isDocked(guiComponent)) continue;
            double d = guiComponent.getY();
            linkedHashMap.computeIfAbsent(d, ClickGuiContentLayout::lambda$groupComponentsByRow).add(guiComponent);
        }
        return linkedHashMap;
    }

    public ClickGuiContentLayout() {
    }

    private void updateResponsiveLayout() {
        GuiComponent guiComponent = this.getParentComponent();
        if (guiComponent == null) {
            return;
        }
        double d = guiComponent.getComponentWidth();
        if (this.responsiveWidthEnabled && d > 0.0) {
            this.captureResponsiveWidthRatios(d);
        }
        if (this.responsiveWidthEnabled && !this.responsiveWidthRatios.isEmpty()) {
            this.applyResponsiveWidthRatios(d);
        }
        this.captureRowWeights();
        Map<Double, List<GuiComponent>> map = this.groupComponentsByRow();
        this.refreshCachedRowMetrics(guiComponent, map);
        double d2 = guiComponent.getComponentWidth();
        double d3 = -1.0;
        if (this.responsiveWidthEnabled && this.cachedIntrinsicRowWidth > 0.0) {
            d2 = this.cachedIntrinsicRowWidth;
            d3 = this.measuredRowWeight;
        }
        for (List<GuiComponent> list : map.values()) {
            this.distributeRowWidth(list, d2, d3);
        }
    }

    private void applyResponsiveWidthRatios(double parentWidth) {
        for (GuiComponent guiComponent : this.getComponents()) {
            Double d2;
            if (!this.isResizableComponent(guiComponent) || (d2 = this.responsiveWidthRatios.get(guiComponent)) == null || !(parentWidth > 0.0)) continue;
            double d3 = parentWidth * d2;
            this.setComponentWidth(guiComponent, d3);
        }
    }

    private void captureResponsiveWidthRatios(double parentWidth) {
        for (GuiComponent guiComponent : this.getComponents()) {
            if (!this.isResizableComponent(guiComponent) || this.responsiveWidthRatios.containsKey(guiComponent)) continue;
            double d2 = guiComponent.getComponentWidth() / parentWidth;
            this.responsiveWidthRatios.put(guiComponent, d2);
        }
    }

    private void captureRowWeights() {
        Map<Double, List<GuiComponent>> map = this.groupComponentsByRow();
        for (Map.Entry<Double, List<GuiComponent>> entry : map.entrySet()) {
            List<GuiComponent> list = entry.getValue();
            this.assignRelativeWeights(list);
        }
    }

    private void assignRelativeWeights(List<GuiComponent> components) {
        if (components.isEmpty()) {
            return;
        }
        double d = 0.0;
        int n = 0;
        for (GuiComponent guiComponent : components) {
            if (!guiComponent.isVisible()) continue;
            d += guiComponent.getComponentWidth();
            ++n;
        }
        if (n == 0) {
            return;
        }
        double d2 = d / (double)n;
        for (GuiComponent guiComponent : components) {
            LayoutConstraints layoutConstraints;
            if (!guiComponent.isVisible() || (layoutConstraints = this.getConstraintsByComponent().get(guiComponent)) == null || layoutConstraints.hasWeight()) continue;
            double d3 = guiComponent.getComponentWidth();
            if (d2 > 0.0) {
                double d4 = d3 / d2;
                layoutConstraints.setWeight(d4);
                continue;
            }
            layoutConstraints.setWeight(1.0);
        }
    }

    public void clearResponsiveWidthRatios() {
        this.responsiveWidthRatios.clear();
    }

    @Deprecated
    public void E() {
        this.clearResponsiveWidthRatios();
    }

    public double getMeasuredRowWeight() {
        return this.measuredRowWeight;
    }

    @Deprecated
    public double u() {
        return this.getMeasuredRowWeight();
    }

    public ClickGuiContentLayout(GuiComponent guiComponent) {
        super(guiComponent);
    }

    public void setCachedIntrinsicRowWidth(double width) {
        this.cachedIntrinsicRowWidth = width;
    }

    @Deprecated
    public void a(double width) {
        this.setCachedIntrinsicRowWidth(width);
    }

    public double getPreviousParentWidth() {
        return this.previousParentWidth;
    }

    @Deprecated
    public double g() {
        return this.getPreviousParentWidth();
    }

    public void setMeasuredRowWeight(double measuredRowWeight) {
        this.measuredRowWeight = measuredRowWeight;
    }

    @Deprecated
    public void X(double measuredRowWeight) {
        this.setMeasuredRowWeight(measuredRowWeight);
    }

    private void refreshCachedRowMetrics(GuiComponent guiComponent, Map<Double, List<GuiComponent>> rows) {
        double d;
        if (!this.responsiveWidthEnabled) {
            return;
        }
        boolean bl = false;
        if (this.previousParentWidth > 0.0 && Math.abs((d = guiComponent.getComponentWidth()) - this.previousParentWidth) > 1.0) {
            bl = true;
        }
        if (bl) {
            this.clearResponsiveWidthMetrics();
        }
        if (this.cachedIntrinsicRowWidth < 0.0 && !rows.isEmpty()) {
            List<GuiComponent> list = rows.values().iterator().next();
            this.measureRowMetrics(list);
        }
    }

    public boolean isResponsiveWidthEnabled() {
        return this.responsiveWidthEnabled;
    }

    @Deprecated
    public boolean K() {
        return this.isResponsiveWidthEnabled();
    }

    public boolean requiresExplicitWeights() {
        return this.requireExplicitWeights;
    }

    @Deprecated
    public boolean g$src$Z$1u4opm0() {
        return this.requiresExplicitWeights();
    }

    private void setComponentWidth(GuiComponent guiComponent, double width) {
        PaddedComponent paddedComponent;
        GuiComponent guiComponent2;
        guiComponent.setComponentWidth(width);
        guiComponent.setExplicitWidth(width);
        if (guiComponent instanceof PaddedComponent && (guiComponent2 = (paddedComponent = (PaddedComponent)guiComponent).t(GuiComponent.class)) != null) {
            double d2 = width - paddedComponent.getLeftPadding() - paddedComponent.getRightPadding();
            guiComponent2.setComponentWidth(d2);
            guiComponent2.setExplicitWidth(d2);
        }
    }
}

