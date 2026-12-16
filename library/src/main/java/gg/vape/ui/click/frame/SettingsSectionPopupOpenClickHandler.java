package gg.vape.ui.click.frame;

import gg.vape.module.none.ClientSettings;
import gg.vape.ui.click.component.ColorDividerComponent;
import gg.vape.ui.click.component.GuiClickListener;
import gg.vape.ui.click.component.GuiComponent;
import gg.vape.ui.click.component.GuiComponentContract;
import gg.vape.ui.click.component.PanelComponent;
import gg.vape.ui.click.component.SpacerComponent;
import gg.vape.ui.click.frame.CenteredPopupFrame;
import gg.vape.ui.click.frame.SettingsSectionComponent;
import gg.vape.ui.click.frame.SettingsSubpageFrame;

public class SettingsSectionPopupOpenClickHandler
implements GuiClickListener {
    private final SettingsSectionComponent settingsSection;
    private final SettingsSubpageFrame settingsFrame;
    private static final String WRAP_CONSTRAINT = "wrap";


    @Override
    public void onPrimaryClick() {
        double popupWidth = this.settingsFrame.A();
        PanelComponent panelComponent = new PanelComponent(
                popupWidth,
                this.settingsFrame.L() - this.settingsFrame.getToolbarComponent().L());
        CenteredPopupFrame sectionPopup =
                ClientSettings.createPopup(this.settingsFrame, panelComponent, CenteredPopupFrame.class);
        this.settingsFrame.setActiveSectionPopup(sectionPopup);
        sectionPopup.setHeaderBackgroundEnabled(false);
        sectionPopup.n(18.0);
        sectionPopup.o(popupWidth);
        panelComponent.t(this.settingsFrame.L() - this.settingsFrame.getToolbarComponent().L());
        panelComponent.getComponentLayout().setDefaultConstraints(WRAP_CONSTRAINT);
        panelComponent.h(new ColorDividerComponent(GuiComponentContract.J.l, 0.5, popupWidth), new Object[0]);
        panelComponent.h(new SpacerComponent(0.0, 0.5), new Object[0]);
        for (GuiComponent guiComponent : this.settingsSection.getComponents()) {
            panelComponent.addChildren(guiComponent);
            guiComponent.setDisabledOverlayColor(GuiComponentContract.J.r);
            if (guiComponent.getBoundValue() != null && guiComponent.getBoundValue().getParent() != null) {
                guiComponent.setDisabledOverlayColor(GuiComponentContract.J.i);
            }
            this.setComponentWidthRecursively(guiComponent, popupWidth);
        }
        panelComponent.setDisabledOverlayColor(GuiComponentContract.J.r);
    }

    public SettingsSectionPopupOpenClickHandler(SettingsSubpageFrame settingsFrame, SettingsSectionComponent settingsSectionComponent) {
        this.settingsFrame = settingsFrame;
        this.settingsSection = settingsSectionComponent;
    }

    private void setComponentWidthRecursively(GuiComponent component, double width) {
        component.setUseExplicitWidth(true);
        component.setComponentWidth(width);
        component.setExplicitWidth(width);
        for (GuiComponent child : component.getChildren()) {
            this.setComponentWidthRecursively(child, width);
        }
    }
}

