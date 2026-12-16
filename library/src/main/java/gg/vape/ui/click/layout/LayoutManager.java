package gg.vape.ui.click.layout;

import gg.vape.ui.click.component.GuiComponent;
import java.util.List;

public interface LayoutManager {
    double getContentHeight();

    void setParentComponent(GuiComponent parent);

    void layoutComponents();

    void addComponent(GuiComponent component, Object ... constraints);

    double getContentWidth();

    void removeComponent(GuiComponent component);

    List<GuiComponent> getComponents();

    @Deprecated
    default double y() {
        return this.getContentHeight();
    }

    @Deprecated
    default void F(GuiComponent parent) {
        this.setParentComponent(parent);
    }

    @Deprecated
    default void p() {
        this.layoutComponents();
    }

    @Deprecated
    default void o(GuiComponent component, Object ... constraints) {
        this.addComponent(component, constraints);
    }

    @Deprecated
    default double C() {
        return this.getContentWidth();
    }

    @Deprecated
    default void g(GuiComponent component) {
        this.removeComponent(component);
    }

    @Deprecated
    default List<GuiComponent> c() {
        return this.getComponents();
    }
}

