package gg.vape.ui.click.frame;

import gg.vape.ui.click.component.GuiComponent;
import gg.vape.ui.click.component.IconButtonComponent;
import gg.vape.ui.click.frame.CloseableFrameHeaderComponent;
import gg.vape.ui.click.frame.Frame;
import gg.vape.ui.click.frame.ToggleableFrameHeaderToggleClickHandler;
import gg.vape.value.Value;
import java.awt.Color;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class ToggleableFrameHeaderComponent
extends CloseableFrameHeaderComponent {
    private List<GuiComponent> toggleableChildren;
    private static final String SETTINGS_ICON = "newsettings";
    private boolean expanded;
    private IconButtonComponent settingsButton = new IconButtonComponent(SETTINGS_ICON);

    public void addToggleableChildren(GuiComponent ... guiComponentArray) {
        this.getContainingFrame().addChildren(guiComponentArray);
        this.toggleableChildren.addAll(Arrays.asList(guiComponentArray));
        for (GuiComponent guiComponent : this.toggleableChildren) {
            guiComponent.setDisabledOverlayColor(ToggleableFrameHeaderComponent.J.r);
            guiComponent.setRemovable(false);
            guiComponent.setVisible(false);
            guiComponent.setDisabledOverlayColor(ToggleableFrameHeaderComponent.J.r);
            Value value = guiComponent.getBoundValue();
            if (value == null || value.getParent() == null) continue;
            Color color = value.getOverrideColor() == null ? ToggleableFrameHeaderComponent.J.r.darker() : value.getOverrideColor();
            guiComponent.setDisabledOverlayColor(color);
        }
    }

    @Deprecated
    public void q(GuiComponent ... components) {
        this.addToggleableChildren(components);
    }

    public boolean isExpanded() {
        return this.expanded;
    }

    @Deprecated
    public boolean I$src$Z$f74e2a() {
        return this.isExpanded();
    }

    public IconButtonComponent getSettingsButton() {
        return this.settingsButton;
    }

    @Deprecated
    public IconButtonComponent L$src$Lgg_vape_ui_click_component_IconButtonComponent_$1i7gwfq() {
        return this.getSettingsButton();
    }

    public void refreshToggleableChildrenVisibility() {
        for (GuiComponent guiComponent : this.toggleableChildren) {
            guiComponent.setVisible(this.expanded);
        }
        this.getContainingFrame().refreshLayoutAfterChildrenChange();
    }

    @Deprecated
    public void R() {
        this.refreshToggleableChildrenVisibility();
    }

    public ToggleableFrameHeaderComponent(Frame frame, String string, String string2) {
        this(frame, string, string2, 1.0);
    }

    @Override
    public void H() {
        super.H();
        this.settingsButton.setOverrideColor(this.expanded ? ToggleableFrameHeaderComponent.J.f : null);
        double d = this.G$src$D$1b2f02a() + this.A() - 12.5;
        this.getClass();
        this.settingsButton.K(d - (double)(8.0f * 2.0f));
        this.settingsButton.S(this.n());
        this.settingsButton.Y(this.L());
    }


    public ToggleableFrameHeaderComponent(Frame frame, String string, String string2, double d) {
        super(frame, string, string2, d);
        this.toggleableChildren = new ArrayList<GuiComponent>();
        this.settingsButton.addClickListener(new ToggleableFrameHeaderToggleClickHandler(this));
        this.addChildren(this.settingsButton);
    }

    static boolean isExpanded(ToggleableFrameHeaderComponent toggleableFrameHeaderComponent) {
        return toggleableFrameHeaderComponent.expanded;
    }

    static boolean setExpanded(ToggleableFrameHeaderComponent toggleableFrameHeaderComponent, boolean bl) {
        toggleableFrameHeaderComponent.expanded = bl;
        return toggleableFrameHeaderComponent.expanded;
    }

    @Deprecated
    static boolean i(ToggleableFrameHeaderComponent toggleableFrameHeaderComponent) {
        return ToggleableFrameHeaderComponent.isExpanded(toggleableFrameHeaderComponent);
    }

    @Deprecated
    static boolean a(ToggleableFrameHeaderComponent toggleableFrameHeaderComponent, boolean bl) {
        return ToggleableFrameHeaderComponent.setExpanded(toggleableFrameHeaderComponent, bl);
    }

    @Deprecated
    public void L(boolean bl) {
        this.setExpanded(bl);
    }

    public void setExpanded(boolean expanded) {
        this.expanded = expanded;
        this.refreshToggleableChildrenVisibility();
    }
}

