package gg.vape.ui.click.layout;

import com.google.common.collect.ImmutableList;
import func.skidline.RectData;
import gg.vape.Vape;
import gg.vape.ui.click.component.GuiComponent;
import gg.vape.ui.click.layout.LayoutAnchor;
import gg.vape.ui.click.layout.LayoutConstraints;
import gg.vape.ui.click.layout.LayoutDock;
import gg.vape.ui.click.layout.LayoutManager;
import gg.vape.ui.click.layout.LayoutParseException;
import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.jetbrains.annotations.UnmodifiableView;

public class ComponentLayout
implements LayoutManager {
    private boolean useExplicitHeights = true;
    private boolean orderedChildrenCacheDirty = true;
    private String defaultConstraints = null;
    private static int[] staticState;
    private boolean normalizeRowWidths = true;
    private GuiComponent topDockedComponent;
    private boolean fitRowsToWidth = true;
    private boolean useExplicitWidths = true;
    private final Map<GuiComponent, RectData> componentBounds;
    private GuiComponent leftDockedComponent;
    private boolean scaleRowsToMatchWidestWidth = true;
    private boolean centerChildrenVertically;
    private double contentHeight;
    private GuiComponent parentComponent;
    private final LinkedHashMap<GuiComponent, LayoutConstraints> constraintsByComponent;
    private ImmutableList<GuiComponent> orderedChildren = ImmutableList.of();
    private GuiComponent bottomDockedComponent;
    private boolean equalizeRowHeights = true;
    private boolean layoutChildrenVertically = true;
    private GuiComponent rightDockedComponent;
    private double contentWidth;

    @Override
    @Deprecated
    public double y() {
        return this.getContentHeight();
    }

    @Override
    public double getContentHeight() {
        return this.contentHeight;
    }

    @Deprecated
    public static void e(int[] nArray) {
        ComponentLayout.setStaticState(nArray);
    }

    public static void setStaticState(int[] staticState) {
        ComponentLayout.staticState = staticState;
    }

    private void layoutRightDockedComponent() {
        if (this.rightDockedComponent == null) {
            return;
        }
        ArrayList<Double> arrayList = new ArrayList<Double>();
        double d = 0.0;
        double d2 = 0.0;
        for (GuiComponent guiComponent : this.getComponents()) {
            if (!guiComponent.isVisible() || this.isDocked(guiComponent)) continue;
            double d3 = guiComponent.getX() + guiComponent.getComponentWidth();
            if (d3 > d2) {
                d2 = d3;
            }
            if (arrayList.contains(guiComponent.getY())) continue;
            d += guiComponent.getRenderedHeight();
            arrayList.add(guiComponent.getY());
        }
        this.rightDockedComponent.setX(d2);
        this.rightDockedComponent.setComponentHeight(d);
        if (this.topDockedComponent != null) {
            this.topDockedComponent.setComponentWidth(this.topDockedComponent.getComponentWidth() + this.rightDockedComponent.getComponentWidth());
        }
        if (this.bottomDockedComponent != null) {
            this.bottomDockedComponent.setComponentWidth(this.bottomDockedComponent.getComponentWidth() + this.rightDockedComponent.getComponentWidth());
        }
    }

    @Deprecated
    public void L() {
        this.resetLayout();
    }

    @Deprecated
    public void U(boolean bl) {
        this.setFitRowsToWidth(bl);
    }

    public void setFitRowsToWidth(boolean fitRowsToWidth) {
        this.fitRowsToWidth = fitRowsToWidth;
    }

    public ComponentLayout(GuiComponent guiComponent) {
        this.constraintsByComponent = new LinkedHashMap();
        this.componentBounds = new LinkedHashMap<GuiComponent, RectData>();
        this.parentComponent = guiComponent;
    }

    @Deprecated
    public void t(boolean bl) {
        this.setNormalizeRowWidths(bl);
    }

    public void setNormalizeRowWidths(boolean normalizeRowWidths) {
        this.normalizeRowWidths = normalizeRowWidths;
    }

    @Override
    public void layoutComponents() {
        this.resetDockedComponents();
        double d = this.parentComponent.getX();
        double d2 = this.parentComponent.getY();
        HashSet<Double> hashSet = new HashSet<Double>();
        double d3 = 0.0;
        List<GuiComponent> list = this.getComponents();
        for (int i = 0; i < list.size(); ++i) {
            boolean bl;
            GuiComponent object = list.get(i);
            if (!object.isVisible()) continue;
            LayoutConstraints layoutConstraints = this.constraintsByComponent.get(object);
            if (layoutConstraints.isAlignedRight()) {
                d = this.parentComponent.getX() + this.parentComponent.getComponentWidth() - object.getComponentWidth();
            }
            object.setX(d);
            object.setY(d2);
            if (layoutConstraints.isFillWidth()) {
                object.setUseExplicitWidth(true);
                object.setComponentWidth(this.parentComponent.getComponentWidth());
            }
            if (layoutConstraints.hasAnchor()) {
                switch (layoutConstraints.getAnchor()) {
                    case BOTTOM_RIGHT: {
                        object.setX(this.parentComponent.getX() + this.parentComponent.getComponentWidth() - object.getComponentWidth());
                        object.setY(this.parentComponent.getY() + this.parentComponent.getRenderedHeight() - object.getRenderedHeight() + 2.0);
                        break;
                    }
                    case TOP_LEFT: {
                        object.setX(this.parentComponent.getX());
                        object.setY(this.parentComponent.getY());
                        break;
                    }
                    case OFFSET: {
                        boolean bl2;
                        bl = layoutConstraints.getHorizontalOffset() != 0;
                        boolean bl3 = bl2 = layoutConstraints.getVerticalOffset() != 0;
                        if (bl2) {
                            object.setY(this.parentComponent.getY() + (double)layoutConstraints.getVerticalOffset());
                        }
                        if (!bl) break;
                        if (layoutConstraints.isAlignedRight()) {
                            object.setX(this.parentComponent.getX() + this.parentComponent.getComponentWidth() - object.getComponentWidth() - (double)layoutConstraints.getHorizontalOffset());
                        } else {
                            object.setX(this.parentComponent.getX() + (double)layoutConstraints.getHorizontalOffset());
                        }
                        if (layoutConstraints.isFillWidth()) {
                            object.setComponentWidth(this.parentComponent.getComponentWidth() - (double)(layoutConstraints.getHorizontalOffset() * 2));
                        }
                        if (!layoutConstraints.wrapsAfter()) break;
                        d2 += object.getVisibleHeight();
                    }
                }
            } else {
                if (!hashSet.contains(d2)) {
                    hashSet.add(d2);
                }
                if (!this.constraintsByComponent.containsKey(object)) {
                    d += object.getComponentWidth();
                    continue;
                }
                bl = layoutConstraints.wrapsAfter();
                if (!layoutConstraints.allowsWrapping() && i < list.size() - 1) {
                    GuiComponent guiComponent = list.get(i + 1);
                    double d4 = d - this.parentComponent.getX();
                    if (d4 + object.getComponentWidth() + guiComponent.getComponentWidth() < this.parentComponent.getComponentWidth()) {
                        bl = false;
                    }
                }
                if (object.getRenderedHeight() > d3) {
                    d3 = object.getRenderedHeight();
                }
                if (bl || layoutConstraints.isAlignedRight()) {
                    d2 += d3;
                    d = this.parentComponent.getX();
                    d3 = 0.0;
                } else {
                    d += object.getComponentWidth();
                }
            }
            if (!this.isDocked(object)) continue;
            try {
                switch (layoutConstraints.getDock()) {
                    case TOP: {
                        if (this.topDockedComponent != null) {
                            throw new LayoutParseException("Top/north node is already defined");
                        }
                        this.topDockedComponent = object;
                        d -= object.getComponentWidth();
                        object.setY(-2.0);
                        object.setX(this.parentComponent.getX());
                        break;
                    }
                    case BOTTOM: {
                        if (this.bottomDockedComponent != null) {
                            throw new LayoutParseException("Bottom/south node is already defined");
                        }
                        this.bottomDockedComponent = object;
                        d -= object.getComponentWidth();
                        object.setY(-1.0);
                        object.setX(this.parentComponent.getX());
                        break;
                    }
                    case LEFT: {
                        if (this.leftDockedComponent != null) {
                            throw new LayoutParseException("Left/west node is already defined");
                        }
                        this.leftDockedComponent = object;
                        d -= object.getComponentWidth();
                        object.setY(-3.0);
                        object.setX(-2.0);
                        break;
                    }
                    case RIGHT: {
                        if (this.rightDockedComponent != null) {
                            throw new LayoutParseException("Right/east node is already defined");
                        }
                        this.rightDockedComponent = object;
                        d -= object.getComponentWidth();
                        object.setY(-4.0);
                        object.setX(-1.0);
                    }
                }
                continue;
            }
            catch (LayoutParseException layoutParseException) {
                layoutParseException.printStackTrace();
            }
        }
        for (Double d4 : hashSet) {
            if (this.fitRowsToWidth) {
                this.fitRowToParentWidth(d4);
            }
            if (!this.equalizeRowHeights) continue;
            this.equalizeRowHeights(d4);
        }
        if (this.normalizeRowWidths) {
            this.normalizeRowWidths();
        }
        if (this.layoutChildrenVertically) {
            this.layoutChildrenVertically();
        }
        if (this.topDockedComponent != null) {
            for (GuiComponent guiComponent : this.getComponents()) {
                guiComponent.setY(guiComponent.getY() + this.topDockedComponent.getRenderedHeight());
            }
            this.topDockedComponent.setX(this.parentComponent.getX());
            this.topDockedComponent.setY(this.parentComponent.getY());
        }
        if (this.leftDockedComponent != null) {
            this.leftDockedComponent.setX(this.parentComponent.getX());
            this.leftDockedComponent.setY(this.topDockedComponent != null ? this.parentComponent.getY() + this.topDockedComponent.getRenderedHeight() : this.parentComponent.getY());
        }
        if (this.scaleRowsToMatchWidestWidth) {
            this.scaleRowsToMatchWidestWidth();
        }
        this.layoutLeftDockedComponent();
        this.layoutRightDockedComponent();
        for (GuiComponent guiComponent : this.getComponents()) {
            this.componentBounds.put(guiComponent, new RectData(guiComponent.getX(), guiComponent.getY(), guiComponent.getComponentWidth(), guiComponent.getRenderedHeight()));
            if (!guiComponent.isVisible()) continue;
            double d5 = this.parentComponent.getX();
            double d6 = this.parentComponent.getY();
            double d7 = guiComponent.getX() + guiComponent.getComponentWidth() - d5;
            double d8 = guiComponent.getY() + guiComponent.getVisibleHeight() - d6;
            if (d7 > this.contentWidth) {
                this.contentWidth = d7;
            }
            if (d8 > this.contentHeight) {
                this.contentHeight = d8;
            }
            guiComponent.refreshState();
        }
        if (this.centerChildrenVertically) {
            this.centerChildrenVertically();
        }
    }

    @Override
    @Deprecated
    public void p() {
        this.layoutComponents();
    }

    public void replaceComponent(GuiComponent guiComponent, GuiComponent guiComponent2) {
        ArrayList<Map.Entry<GuiComponent, LayoutConstraints>> arrayList = new ArrayList<Map.Entry<GuiComponent, LayoutConstraints>>();
        for (Map.Entry<GuiComponent, LayoutConstraints> entry : this.constraintsByComponent.entrySet()) {
            if (entry.getKey().equals(guiComponent)) {
                arrayList.add(new AbstractMap.SimpleEntry<GuiComponent, LayoutConstraints>(guiComponent2, this.constraintsByComponent.get(guiComponent)));
                continue;
            }
            arrayList.add(entry);
        }
        this.constraintsByComponent.clear();
        for (Map.Entry<GuiComponent, LayoutConstraints> entry : arrayList) {
            this.constraintsByComponent.put(entry.getKey(), entry.getValue());
        }
        this.orderedChildrenCacheDirty = true;
    }

    @Deprecated
    public void v(GuiComponent oldComponent, GuiComponent newComponent) {
        this.replaceComponent(oldComponent, newComponent);
    }

    @Override
    @Deprecated
    public void o(GuiComponent guiComponent, Object ... objectArray) {
        this.addComponent(guiComponent, objectArray);
    }

    @Override
    public void addComponent(GuiComponent guiComponent, Object ... objectArray) {
        if (objectArray == null || objectArray.length == 0) {
            if (this.defaultConstraints != null) {
                this.addComponentWithConstraints(guiComponent, this.defaultConstraints);
                return;
            }
            this.addComponentWithConstraints(guiComponent, "");
            return;
        }
        this.addComponentWithConstraints(guiComponent, objectArray[0].toString());
    }

    @Deprecated
    public void v(boolean bl) {
        this.setUseExplicitHeights(bl);
    }

    public void setUseExplicitHeights(boolean useExplicitHeights) {
        this.useExplicitHeights = useExplicitHeights;
    }

    @Override
    @Deprecated
    public List<GuiComponent> c() {
        return this.getComponents();
    }

    @Override
    public List<GuiComponent> getComponents() {
        if (this.orderedChildrenCacheDirty) {
            this.orderedChildren = ImmutableList.copyOf(this.constraintsByComponent.keySet());
            this.orderedChildrenCacheDirty = false;
        }
        return this.orderedChildren;
    }

    public ComponentLayout() {
        this.constraintsByComponent = new LinkedHashMap();
        this.componentBounds = new LinkedHashMap<GuiComponent, RectData>();
    }

    private void normalizeRowWidths() {
        HashMap<Double, Double> hashMap = new HashMap<Double, Double>();
        double d = 0.0;
        for (GuiComponent object : this.getComponents()) {
            if (!object.isVisible() || this.isDocked(object) || !(object.getComponentWidth() > d)) continue;
            d = object.getComponentWidth();
        }
        for (Map.Entry entry : this.constraintsByComponent.entrySet()) {
            if (!((GuiComponent)entry.getKey()).isVisible()) continue;
            double d2 = d;
            if (((LayoutConstraints)entry.getValue()).getSpanX() > 0) {
                d2 *= (double)((LayoutConstraints)entry.getValue()).getSpanX();
            }
            ((GuiComponent)entry.getKey()).setComponentWidth(d2);
            if (!hashMap.containsKey(((GuiComponent)entry.getKey()).getY())) {
                ((GuiComponent)entry.getKey()).setX(this.parentComponent.getX());
            } else {
                ((GuiComponent)entry.getKey()).setX((Double)hashMap.get(((GuiComponent)entry.getKey()).getY()));
            }
            hashMap.put(((GuiComponent)entry.getKey()).getY(), ((GuiComponent)entry.getKey()).getX() + ((GuiComponent)entry.getKey()).getComponentWidth());
        }
    }

    @Deprecated
    public void Q(boolean bl) {
        this.setCenterChildrenVertically(bl);
    }

    public void setCenterChildrenVertically(boolean centerChildrenVertically) {
        this.centerChildrenVertically = centerChildrenVertically;
    }

    public Map<GuiComponent, RectData> getComponentBounds() {
        return this.componentBounds;
    }

    @Deprecated
    public Map<GuiComponent, RectData> m() {
        return this.getComponentBounds();
    }

    static {
        ComponentLayout.setStaticState(null);
    }

    public LayoutConstraints parseConstraints(String string) {
        LayoutConstraints layoutConstraints = new LayoutConstraints();
        string = string.toLowerCase();
        for (String string2 : string.split(",")) {
            try {
                this.parseConstraint(layoutConstraints, string2.trim());
            }
            catch (LayoutParseException layoutParseException) {
                Vape.logThrowable(layoutParseException);
            }
        }
        return layoutConstraints;
    }

    @Deprecated
    public LayoutConstraints b(String string) {
        return this.parseConstraints(string);
    }

    public void setConstraints(GuiComponent guiComponent, LayoutConstraints layoutConstraints) {
        this.constraintsByComponent.put(guiComponent, layoutConstraints);
        this.orderedChildrenCacheDirty = true;
    }

    @Deprecated
    public void j(GuiComponent guiComponent, LayoutConstraints layoutConstraints) {
        this.setConstraints(guiComponent, layoutConstraints);
    }

    public Map<GuiComponent, LayoutConstraints> getConstraintsAtY(double y) {
        LinkedHashMap<GuiComponent, LayoutConstraints> linkedHashMap = new LinkedHashMap<GuiComponent, LayoutConstraints>();
        for (GuiComponent guiComponent : this.getComponents()) {
            if (guiComponent.getY() != y) continue;
            linkedHashMap.put(guiComponent, this.constraintsByComponent.get(guiComponent));
        }
        return linkedHashMap;
    }

    @Deprecated
    public Map<GuiComponent, LayoutConstraints> k(double y) {
        return this.getConstraintsAtY(y);
    }

    public void setContentHeight(double contentHeight) {
        this.contentHeight = contentHeight;
    }

    @Deprecated
    public void B(double contentHeight) {
        this.setContentHeight(contentHeight);
    }

    private void fitRowToParentWidth(double d) {
        double d2 = 0.0;
        Map<GuiComponent, LayoutConstraints> map = this.getConstraintsAtY(d);
        for (GuiComponent object : map.keySet()) {
            if (!object.isVisible() || !(object.getComponentWidth() > d2)) continue;
            d2 = object.getComponentWidth();
        }
        for (Map.Entry entry : map.entrySet()) {
            if (!((GuiComponent)entry.getKey()).isVisible()) continue;
            double d3 = d2;
            if (((LayoutConstraints)entry.getValue()).getSpanX() > 0) {
                d3 *= (double)((LayoutConstraints)entry.getValue()).getSpanX();
            }
            if (!(((GuiComponent)entry.getKey()).getComponentWidth() < d3)) continue;
            ((GuiComponent)entry.getKey()).setComponentWidth(d3);
        }
        double d4 = this.parentComponent.getX();
        for (GuiComponent guiComponent : map.keySet()) {
            guiComponent.setX(d4);
            d4 += guiComponent.getComponentWidth();
        }
    }

    public boolean isDocked(GuiComponent guiComponent) {
        return !this.getDock(guiComponent).equals((Object)LayoutDock.NONE);
    }

    @Deprecated
    public boolean d(GuiComponent guiComponent) {
        return this.isDocked(guiComponent);
    }

    public void resetLayout() {
        this.resetDockedComponents();
        this.contentHeight = 0.0;
        this.contentWidth = 0.0;
        for (GuiComponent guiComponent : this.getComponents()) {
            guiComponent.setX(0.0);
            guiComponent.setY(0.0);
            if (this.useExplicitHeights) {
                guiComponent.setComponentHeight(guiComponent.getExplicitHeight());
            }
            if (!this.useExplicitWidths) continue;
            guiComponent.setComponentWidth(guiComponent.getExplicitWidth());
        }
    }

    public boolean usesExplicitHeights() {
        return this.useExplicitHeights;
    }

    @Deprecated
    public boolean V() {
        return this.usesExplicitHeights();
    }

    public @UnmodifiableView Map<GuiComponent, LayoutConstraints> getConstraintsByComponent() {
        return this.constraintsByComponent;
    }

    @Deprecated
    public @UnmodifiableView Map<GuiComponent, LayoutConstraints> Q() {
        return this.getConstraintsByComponent();
    }

    private void scaleRowsToMatchWidestWidth() {
        HashMap<Double, Double> hashMap = new HashMap<Double, Double>();
        for (GuiComponent guiComponent : this.getComponents()) {
            if (!guiComponent.isVisible() || this.getDock(guiComponent).equals((Object)LayoutDock.LEFT) || this.getDock(guiComponent).equals((Object)LayoutDock.RIGHT)) continue;
            if (!hashMap.containsKey(guiComponent.getY())) {
                hashMap.put(guiComponent.getY(), guiComponent.getComponentWidth());
                continue;
            }
            hashMap.put(guiComponent.getY(), (Double)hashMap.get(guiComponent.getY()) + guiComponent.getComponentWidth());
        }
        double d = 0.0;
        for (Object object : hashMap.values()) {
            if (!((Double)object > d)) continue;
            d = (Double)object;
        }
        HashMap hashMap2 = new HashMap();
        for (Map.Entry object : hashMap.entrySet()) {
            hashMap2.put(object.getKey(), (double)Math.round(d / (Double)object.getValue() * 100.0) / 100.0);
        }
        for (GuiComponent guiComponent : this.getComponents()) {
            if (!guiComponent.isVisible() || this.getDock(guiComponent).equals((Object)LayoutDock.LEFT) || this.getDock(guiComponent).equals((Object)LayoutDock.RIGHT)) continue;
            guiComponent.setComponentWidth(Math.ceil(guiComponent.getComponentWidth() * (Double)hashMap2.get(guiComponent.getY())));
            guiComponent.setX(Math.floor((guiComponent.getX() - this.parentComponent.getX()) * (Double)hashMap2.get(guiComponent.getY()) + this.parentComponent.getX()));
        }
    }

    @Deprecated
    public static int[] b() {
        return ComponentLayout.getStaticState();
    }

    public static int[] getStaticState() {
        return ComponentLayout.staticState;
    }

    private void equalizeRowHeights(double d) {
        double d2 = 0.0;
        GuiComponent guiComponent = null;
        Map<GuiComponent, LayoutConstraints> map = this.getConstraintsAtY(d);
        for (GuiComponent guiComponent2 : map.keySet()) {
            if (!guiComponent2.isVisible() || !(guiComponent2.getRenderedHeight() > d2)) continue;
            d2 = guiComponent2.getRenderedHeight();
        }
        for (GuiComponent guiComponent2 : map.keySet()) {
            if (!guiComponent2.isVisible()) continue;
            if (guiComponent2.getRenderedHeight() < d2) {
                guiComponent2.setComponentHeight(d2);
            }
            if (guiComponent != null && !(guiComponent2.getY() > guiComponent.getY())) continue;
            guiComponent = guiComponent2;
        }
        if (this.bottomDockedComponent != null) {
            if (guiComponent != null) {
                this.bottomDockedComponent.setY(guiComponent.getY() + guiComponent.getRenderedHeight());
            } else {
                this.bottomDockedComponent.setY(this.parentComponent.getY());
            }
            this.bottomDockedComponent.setX(this.parentComponent.getX());
        }
    }

    public void setContentWidth(double contentWidth) {
        this.contentWidth = contentWidth;
    }

    @Deprecated
    public void r(double contentWidth) {
        this.setContentWidth(contentWidth);
    }

    public void centerChildrenVertically() {
        double d = this.parentComponent.getY() + this.parentComponent.getRenderedHeight() / 2.0;
        for (GuiComponent guiComponent : this.getComponents()) {
            if (!guiComponent.isVisible()) continue;
            double d2 = d - guiComponent.getRenderedHeight() / 2.0;
            guiComponent.setY(d2);
        }
    }

    @Deprecated
    public void T() {
        this.centerChildrenVertically();
    }

    public GuiComponent getParentComponent() {
        return this.parentComponent;
    }

    @Deprecated
    public GuiComponent O() {
        return this.getParentComponent();
    }

    public void addComponentWithConstraints(GuiComponent component, String constraints) {
        this.setConstraints(component, this.parseConstraints(constraints));
    }

    @Deprecated
    public void z(GuiComponent component, String constraints) {
        this.addComponentWithConstraints(component, constraints);
    }

    public LayoutDock getDock(GuiComponent component) {
        if (!this.constraintsByComponent.containsKey(component)) {
            return LayoutDock.NONE;
        }
        return this.constraintsByComponent.get(component).getDock();
    }

    @Deprecated
    public LayoutDock P(GuiComponent component) {
        return this.getDock(component);
    }

    @Deprecated
    public boolean C$src$Z$1jglhej() {
        return this.centersChildrenVertically();
    }

    public boolean centersChildrenVertically() {
        return this.centerChildrenVertically;
    }

    public void setScaleRowsToMatchWidestWidth(boolean enabled) {
        this.scaleRowsToMatchWidestWidth = enabled;
    }

    @Deprecated
    public void u(boolean enabled) {
        this.setScaleRowsToMatchWidestWidth(enabled);
    }

    private void layoutLeftDockedComponent() {
        if (this.leftDockedComponent == null) {
            return;
        }
        ArrayList<Double> arrayList = new ArrayList<Double>();
        double d = 0.0;
        for (GuiComponent guiComponent : this.getComponents()) {
            if (!guiComponent.isVisible() || this.isDocked(guiComponent)) continue;
            if (!arrayList.contains(guiComponent.getY())) {
                d += guiComponent.getRenderedHeight();
                arrayList.add(guiComponent.getY());
            }
            guiComponent.setX(guiComponent.getX() + this.leftDockedComponent.getComponentWidth());
        }
        this.leftDockedComponent.setComponentHeight(d);
        if (this.topDockedComponent != null) {
            this.topDockedComponent.setComponentWidth(this.topDockedComponent.getComponentWidth() + this.leftDockedComponent.getComponentWidth());
        }
        if (this.bottomDockedComponent != null) {
            this.bottomDockedComponent.setComponentWidth(this.bottomDockedComponent.getComponentWidth() + this.leftDockedComponent.getComponentWidth());
        }
    }

    public void setDefaultConstraints(String defaultConstraints) {
        this.defaultConstraints = defaultConstraints;
    }

    @Deprecated
    public void M(String defaultConstraints) {
        this.setDefaultConstraints(defaultConstraints);
    }

    public void setEqualizeRowHeights(boolean equalizeRowHeights) {
        this.equalizeRowHeights = equalizeRowHeights;
    }

    @Deprecated
    public void I(boolean equalizeRowHeights) {
        this.setEqualizeRowHeights(equalizeRowHeights);
    }

    public Map<GuiComponent, LayoutConstraints> getConstraintsAtX(double x) {
        LinkedHashMap<GuiComponent, LayoutConstraints> linkedHashMap = new LinkedHashMap<GuiComponent, LayoutConstraints>();
        for (GuiComponent guiComponent : this.getComponents()) {
            if (guiComponent.getX() != x) continue;
            linkedHashMap.put(guiComponent, this.constraintsByComponent.get(guiComponent));
        }
        return linkedHashMap;
    }

    @Deprecated
    public Map<GuiComponent, LayoutConstraints> i(double x) {
        return this.getConstraintsAtX(x);
    }

    @Override
    @Deprecated
    public void g(GuiComponent guiComponent) {
        this.removeComponent(guiComponent);
    }

    @Override
    public void removeComponent(GuiComponent guiComponent) {
        this.constraintsByComponent.remove(guiComponent);
        this.orderedChildrenCacheDirty = true;
    }

    @Override
    @Deprecated
    public double C() {
        return this.getContentWidth();
    }

    @Override
    public double getContentWidth() {
        return this.contentWidth;
    }

    private void layoutChildrenVertically() {
        double d = this.parentComponent.getY();
        double d2 = 0.0;
        GuiComponent guiComponent = null;
        for (GuiComponent object : this.getComponents()) {
            if (!object.isVisible() || !(object.getRenderedHeight() > d2)) continue;
            d2 = object.getRenderedHeight();
        }
        for (Map.Entry entry : this.constraintsByComponent.entrySet()) {
            if (!((GuiComponent)entry.getKey()).isVisible()) continue;
            if (this.layoutChildrenVertically) {
                ((GuiComponent)entry.getKey()).setComponentHeight(d2);
            }
            ((GuiComponent)entry.getKey()).setY(d);
            if (guiComponent == null || ((GuiComponent)entry.getKey()).getY() > guiComponent.getY()) {
                guiComponent = (GuiComponent)entry.getKey();
            }
            if (!((LayoutConstraints)entry.getValue()).wrapsAfter()) continue;
            d += ((GuiComponent)entry.getKey()).getRenderedHeight();
        }
        if (this.bottomDockedComponent != null) {
            if (guiComponent != null) {
                this.bottomDockedComponent.setY(guiComponent.getY() + guiComponent.getRenderedHeight());
            } else {
                this.bottomDockedComponent.setY(this.parentComponent.getY());
            }
            this.bottomDockedComponent.setX(this.parentComponent.getX());
        }
    }

    @Override
    @Deprecated
    public void F(GuiComponent guiComponent) {
        this.setParentComponent(guiComponent);
    }

    @Override
    public void setParentComponent(GuiComponent guiComponent) {
        this.parentComponent = guiComponent;
    }

    public void parseConstraint(LayoutConstraints layoutConstraints, String string) throws LayoutParseException {
        if (string.isEmpty()) {
            return;
        }
        switch (string) {
            case "top": 
            case "north": {
                layoutConstraints.setDock(LayoutDock.TOP);
                break;
            }
            case "bottom": 
            case "south": {
                layoutConstraints.setDock(LayoutDock.BOTTOM);
                break;
            }
            case "left": 
            case "west": {
                layoutConstraints.setDock(LayoutDock.LEFT);
                break;
            }
            case "right": 
            case "east": {
                layoutConstraints.setDock(LayoutDock.RIGHT);
                break;
            }
            case "wrap": {
                layoutConstraints.setWrap(true);
                break;
            }
            case "widthwrap": {
                layoutConstraints.setAllowsWrapping(false);
                break;
            }
            case "bottomright": {
                layoutConstraints.setAnchor(LayoutAnchor.BOTTOM_RIGHT);
                break;
            }
            case "topleft": {
                layoutConstraints.setAnchor(LayoutAnchor.TOP_LEFT);
                break;
            }
            case "spanwidth": {
                layoutConstraints.setFillWidth(true);
                break;
            }
            case "alignright": {
                layoutConstraints.setAlignRight(true);
                break;
            }
            default: {
                if (!string.contains(" ")) {
                    throw new LayoutParseException("Constraint descriptor not recognized: " + string);
                }
                if (string.startsWith("span ") || string.startsWith("spanx")) {
                    layoutConstraints.setSpanX(Integer.parseInt(string.split(" ")[1]));
                    break;
                }
                if (string.startsWith("spany")) {
                    layoutConstraints.setSpanY(Integer.parseInt(string.split(" ")[1]));
                    break;
                }
                if (string.startsWith("offsetx")) {
                    layoutConstraints.setHorizontalOffset(Integer.parseInt(string.split(" ")[1]));
                    break;
                }
                if (string.startsWith("offsety")) {
                    layoutConstraints.setVerticalOffset(Integer.parseInt(string.split(" ")[1]));
                    break;
                }
                if (string.startsWith("weight")) {
                    layoutConstraints.setWeight(Double.parseDouble(string.split(" ")[1]));
                    break;
                }
                throw new LayoutParseException("Constraint descriptor not recognized: " + string);
            }
        }
    }

    @Deprecated
    public void J(LayoutConstraints layoutConstraints, String string) throws LayoutParseException {
        this.parseConstraint(layoutConstraints, string);
    }

    @Deprecated
    public void o(boolean bl) {
        this.setUseExplicitWidths(bl);
    }

    public void setUseExplicitWidths(boolean useExplicitWidths) {
        this.useExplicitWidths = useExplicitWidths;
    }

    public boolean usesExplicitWidths() {
        return this.useExplicitWidths;
    }

    @Deprecated
    public boolean R() {
        return this.usesExplicitWidths();
    }

    public void resetDockedComponents() {
        this.topDockedComponent = null;
        this.bottomDockedComponent = null;
        this.leftDockedComponent = null;
        this.rightDockedComponent = null;
    }

    @Deprecated
    public void M(boolean layoutChildrenVertically) {
        this.setLayoutChildrenVertically(layoutChildrenVertically);
    }

    public void setLayoutChildrenVertically(boolean layoutChildrenVertically) {
        this.layoutChildrenVertically = layoutChildrenVertically;
    }

    @Deprecated
    public void i() {
        this.resetDockedComponents();
    }
}

