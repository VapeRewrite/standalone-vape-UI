package gg.vape.ui.click.frame;

import gg.vape.Vape;
import gg.vape.module.none.ClientSettings;
import gg.vape.ui.click.component.ColorDividerComponent;
import gg.vape.ui.click.component.GuiComponent;
import gg.vape.ui.click.component.IconButtonComponent;
import gg.vape.ui.click.component.PanelComponent;
import gg.vape.ui.click.component.SpacerComponent;
import gg.vape.ui.click.frame.CenteredPopupFrame;
import gg.vape.ui.click.frame.CollapsibleFrame;
import gg.vape.ui.click.frame.FrameToolbarComponent;
import gg.vape.ui.click.frame.FrameToolbarEntry;
import gg.vape.ui.click.frame.OutlinedFrameBase;
import gg.vape.ui.click.frame.SettingsSectionComponent;
import gg.vape.ui.click.frame.SettingsSectionPopupOpenClickHandler;
import gg.vape.ui.click.frame.SettingsSubpageFrameCollapseClickHandler;
import gg.vape.ui.click.frame.SettingsSubpageFrameRefreshClickHandler;
import gg.vape.ui.click.layout.ComponentLayout;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class SettingsSubpageFrame
extends OutlinedFrameBase
implements CollapsibleFrame {
    private final FrameToolbarComponent toolbarComponent;
    private final IconButtonComponent settingsNavigationButton;
    private boolean collapsed;
    private final String subpageTitle;
    private PanelComponent sectionPopupContent;
    private CenteredPopupFrame activeSectionPopup;
    private final IconButtonComponent collapseToggleButton;
    private final List<GuiComponent> settingsComponents = new ArrayList<GuiComponent>();
    private CenteredPopupFrame settingsNavigationPopup;

    private void closeSettingsNavigationPopup() {
        if (this.settingsNavigationPopup != null) {
            ClientSettings.removePopup(this.settingsNavigationPopup);
            this.settingsNavigationPopup = null;
        }
    }

    public void addSettingsComponents(GuiComponent ... components) {
        this.settingsComponents.addAll(Arrays.asList(components));
        for (GuiComponent component : this.settingsComponents) {
            component.setDisabledOverlayColor(SettingsSubpageFrame.J.t);
            if (component.getBoundValue() == null || component.getBoundValue().getParent() == null) continue;
            component.setDisabledOverlayColor(SettingsSubpageFrame.J.r);
        }
    }

    @Deprecated
    public void n(GuiComponent ... components) {
        this.addSettingsComponents(components);
    }

    public SettingsSubpageFrame(String title, String subpageTitle) {
        this(title, subpageTitle, true, true);
    }

    @Override
    public void toggleCollapseState() {
        this.handleSettingsBackNavigation();
        this.toolbarComponent.restoreDefaultNavigation();
        this.collapsed = !this.collapsed;
        for (GuiComponent guiComponent : this.getChildren()) {
            if (!guiComponent.isRemovable()) continue;
            guiComponent.setVisible(!this.collapsed);
        }
        if (this.collapsed) {
            this.onCollapsed();
        }
        this.collapseToggleButton.setIconResource(this.collapsed ? "downexpand" : "upcollapse");
        this.refreshLayoutAndChildren(true);
    }

    @Deprecated
    @Override
    public void w() {
        this.toggleCollapseState();
    }

    public SettingsSubpageFrame(String title, String subpageTitle, boolean showCollapseButton, boolean showSettingsButton) {
        this.subpageTitle = subpageTitle;
        ComponentLayout componentLayout = this.getComponentLayout();
        componentLayout.setNormalizeRowWidths(false);
        componentLayout.setFitRowsToWidth(false);
        componentLayout.setLayoutChildrenVertically(false);
        componentLayout.setEqualizeRowHeights(false);
        componentLayout.setDefaultConstraints("wrap");
        this.collapseToggleButton = new IconButtonComponent(this.collapsed ? "downexpand" : "upcollapse", 0.25);
        this.collapseToggleButton.addClickListener(new SettingsSubpageFrameRefreshClickHandler(this));
        this.settingsNavigationButton = new IconButtonComponent("newsettings", 0.9);
        this.settingsNavigationButton.addClickListener(new SettingsSubpageFrameCollapseClickHandler(this));
        this.toolbarComponent = new FrameToolbarComponent(this, title, subpageTitle);
        this.Y(this.toolbarComponent);
        if (showCollapseButton) {
            this.toolbarComponent.addEntry(new FrameToolbarEntry(this.collapseToggleButton, false));
        }
        if (showSettingsButton) {
            this.toolbarComponent.addAction(this.settingsNavigationButton);
            this.toolbarComponent.getCloseButton().addClickListener(this::toggleSettingsNavigation);
        }
        this.toolbarComponent.getNavigationButton().addClickListener(this::handleSettingsBackNavigation);
    }

    public FrameToolbarComponent getToolbarComponent() {
        return this.toolbarComponent;
    }

    @Deprecated
    public FrameToolbarComponent i$src$Lgg_vape_ui_click_frame_FrameToolbarComponent_$gnpgc6() {
        return this.getToolbarComponent();
    }

    public IconButtonComponent getSettingsNavigationButton() {
        return this.settingsNavigationButton;
    }

    @Deprecated
    public IconButtonComponent q$src$Lgg_vape_ui_click_component_IconButtonComponent_$1bvowkh() {
        return this.getSettingsNavigationButton();
    }

    public void handleSettingsBackNavigation() {
        if (this.activeSectionPopup != null) {
            ClientSettings.removePopup(this.activeSectionPopup);
            this.activeSectionPopup = null;
            ArrayList arrayList = new ArrayList();
            this.settingsComponents.forEach(arg_0 -> SettingsSubpageFrame.lambda$onSettingsBack$0(arrayList, arg_0));
            if (arrayList.size() == 1 && arrayList.get(0) instanceof SettingsSectionComponent) {
                this.toolbarComponent.restoreDefaultNavigation();
                this.closeSettingsNavigationPopup();
            }
        } else if (this.settingsNavigationPopup != null) {
            this.toggleSettingsNavigation();
        }
    }

    @Deprecated
    public void K$src$V$qg5iru() {
        this.handleSettingsBackNavigation();
    }

    private void setComponentWidthRecursively(GuiComponent component, double width) {
        component.setUseExplicitWidth(true);
        component.setComponentWidth(width);
        component.setExplicitWidth(width);
        for (GuiComponent child : component.getChildren()) {
            this.setComponentWidthRecursively(child, width);
        }
    }

    private static void lambda$onSettingsBack$0(ArrayList arrayList, GuiComponent guiComponent) {
        if (guiComponent.isVisible()) {
            arrayList.add(guiComponent);
        }
    }

    @Override
    public boolean isCollapseStateActive() {
        return this.collapsed;
    }

    @Deprecated
    @Override
    public boolean q() {
        return this.isCollapseStateActive();
    }

    public CenteredPopupFrame getSettingsNavigationPopup() {
        return this.settingsNavigationPopup;
    }

    @Deprecated
    public CenteredPopupFrame H$src$Lgg_vape_ui_click_frame_CenteredPopupFrame_$1qmombx() {
        return this.getSettingsNavigationPopup();
    }

    public void onCollapsed() {
    }

    @Deprecated
    public void h$src$V$q8u99h() {
        this.onCollapsed();
    }

    public SettingsSectionComponent createSettingsSection(String title, GuiComponent ... components) {
        SettingsSectionComponent settingsSectionComponent = new SettingsSectionComponent(title, 0.9, components);
        settingsSectionComponent.addClickListener(new SettingsSectionPopupOpenClickHandler(this, settingsSectionComponent));
        return settingsSectionComponent;
    }

    @Deprecated
    public SettingsSectionComponent s(String title, GuiComponent ... components) {
        return this.createSettingsSection(title, components);
    }

    public CenteredPopupFrame getActiveSectionPopup() {
        return this.activeSectionPopup;
    }

    @Deprecated
    public static CenteredPopupFrame q(SettingsSubpageFrame settingsSubpageFrame) {
        return settingsSubpageFrame.getActiveSectionPopup();
    }

    public List<GuiComponent> getSettingsComponents() {
        return this.settingsComponents;
    }

    @Deprecated
    public List<GuiComponent> h() {
        return this.getSettingsComponents();
    }

    @Override
    public void refreshLayoutAfterChildrenChange() {
        super.refreshLayoutAndChildren(true);
        this.toolbarComponent.updateLayout();
    }

    @Override
    @Deprecated
    public void l$src$V$1mibm4x() {
        this.refreshLayoutAfterChildrenChange();
    }

    @Override
    public void u() {
        super.u();
        if (this.sectionPopupContent != null && this.settingsNavigationPopup != null) {
            this.sectionPopupContent.refreshLayoutAfterChildrenChange();
            this.settingsNavigationPopup.refreshLayoutAfterChildrenChange();
        }
    }

    @Override
    public String getName() {
        return this.subpageTitle;
    }

    public void setActiveSectionPopup(CenteredPopupFrame popup) {
        this.activeSectionPopup = popup;
    }

    @Deprecated
    public static CenteredPopupFrame j(SettingsSubpageFrame settingsSubpageFrame, CenteredPopupFrame centeredPopupFrame) {
        settingsSubpageFrame.setActiveSectionPopup(centeredPopupFrame);
        return settingsSubpageFrame.getActiveSectionPopup();
    }

    public void toggleSettingsNavigation() {
        if (this.settingsNavigationPopup == null) {
            this.toolbarComponent.showSettingsNavigation(true);
            try {
                double popupWidth = this.A();
                this.sectionPopupContent = new PanelComponent(popupWidth, this.L() - this.toolbarComponent.L());
                this.settingsNavigationPopup = ClientSettings.createPopup(this, this.sectionPopupContent, CenteredPopupFrame.class);
                this.settingsNavigationPopup.n(18.0);
                this.settingsNavigationPopup.o(popupWidth);
                this.sectionPopupContent.getComponentLayout().setDefaultConstraints("wrap");
                this.settingsNavigationPopup.refreshLayoutAfterChildrenChange();
                this.sectionPopupContent.h(new ColorDividerComponent(SettingsSubpageFrame.J.l, 0.5, popupWidth), new Object[0]);
                this.sectionPopupContent.h(new SpacerComponent(0.0, 0.5), new Object[0]);
                ArrayList<GuiComponent> visibleSettingsComponents = new ArrayList<GuiComponent>();
                for (GuiComponent component : this.settingsComponents) {
                    this.sectionPopupContent.addChildren(component);
                    component.setDisabledOverlayColor(SettingsSubpageFrame.J.r);
                    if (component.getBoundValue() != null && component.getBoundValue().getParent() != null) {
                        component.setDisabledOverlayColor(SettingsSubpageFrame.J.r);
                    }
                    this.setComponentWidthRecursively(component, popupWidth);
                    if (!component.isVisible()) continue;
                    visibleSettingsComponents.add(component);
                }
                this.settingsNavigationPopup.refreshLayoutAfterChildrenChange();
                if (visibleSettingsComponents.size() == 1 && visibleSettingsComponents.get(0) instanceof SettingsSectionComponent) {
                    SettingsSectionComponent settingsSectionComponent = (SettingsSectionComponent)visibleSettingsComponents.get(0);
                    settingsSectionComponent.dispatchPrimaryClick();
                }
            }
            catch (Exception exception) {
                Vape.logThrowable(exception);
            }
        } else {
            this.toolbarComponent.restoreDefaultNavigation();
            this.closeSettingsNavigationPopup();
            if (this.activeSectionPopup != null) {
                ClientSettings.removePopup(this.activeSectionPopup);
                this.activeSectionPopup = null;
            }
        }
    }

    @Deprecated
    public void p() {
        this.toggleSettingsNavigation();
    }

    public void setSectionVisible(String sectionTitle, boolean visible) {
        for (GuiComponent guiComponent : this.X(new ArrayList<GuiComponent>(Arrays.asList(this)), 0)) {
            if (!(guiComponent instanceof SettingsSectionComponent) || !((SettingsSectionComponent)guiComponent).getTitle().equals(sectionTitle)) continue;
            guiComponent.setVisible(visible);
        }
    }

    @Deprecated
    public void J(String sectionTitle, boolean visible) {
        this.setSectionVisible(sectionTitle, visible);
    }

}
