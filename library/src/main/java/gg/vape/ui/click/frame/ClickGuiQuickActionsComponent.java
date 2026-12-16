package gg.vape.ui.click.frame;

import gg.vape.friend.ui.OnlineCombatStatsSettingsFrame;
import gg.vape.friend.ui.OnlinePlayerPreviewSettingsFrame;
import gg.vape.friend.ui.OnlineRadarSettingsFrame;
import gg.vape.module.none.ClientSettings;
import gg.vape.module.none.TextGuiSettingsFrame;
import gg.vape.ui.click.GuiMouseEvent;
import gg.vape.ui.click.component.GuiComponent;
import gg.vape.ui.click.component.IconButtonComponent;
import gg.vape.ui.click.frame.ClickGuiQuickActionActiveFrameIndicator;
import gg.vape.ui.click.frame.ClickGuiQuickActionsFrameButton;
import gg.vape.ui.click.frame.ClickGuiQuickActionsFrameToggleClickHandler;
import gg.vape.ui.click.frame.ClickGuiQuickActionsOnlineSettingsButton;
import gg.vape.ui.click.frame.ClickGuiQuickActionsVisibleModulesClickHandler;
import gg.vape.ui.click.frame.impl.VisibleModuleListFrame;
import gg.vape.ui.click.frame.impl.online.OnlineConnectionSettingsFrame;
import gg.vape.ui.click.frame.impl.target.TargetInfoSettingsFrame;
import gg.vape.unmap.ColorUtil;
import gg.vape.utils.render.GuiRenderPrimitives;
import java.util.ArrayList;
import java.util.List;

public class ClickGuiQuickActionsComponent
extends GuiComponent {
    private final IconButtonComponent onlineSettingsButton;
    private final List<ClickGuiQuickActionActiveFrameIndicator> activeOverlayIndicators;
    private final IconButtonComponent overlaysButton;
    private final IconButtonComponent favoritesButton = new IconButtonComponent("newfavorites", 0.8);

    @Override
    public double C() {
        return 18.0;
    }

    @Override
    public double x() {
        return 110.0;
    }

    private static void openOnlineSettings() {
        OnlineConnectionSettingsFrame.getInstance().openSettings(false);
    }

    public ClickGuiQuickActionsComponent() {
        this.activeOverlayIndicators = new ArrayList<ClickGuiQuickActionActiveFrameIndicator>();
        this.setDisabledOverlayColor(ClickGuiQuickActionsComponent.J.i);
        this.onlineSettingsButton = new ClickGuiQuickActionsOnlineSettingsButton(this, "vape_online", 0.75);
        this.overlaysButton = new ClickGuiQuickActionsFrameButton(this, "newoverlays", 0.6);
        this.overlaysButton.addClickListener(new ClickGuiQuickActionsFrameToggleClickHandler(this));
        this.overlaysButton.setToolTipText("Open overlays menu");
        this.onlineSettingsButton.addClickListener(ClickGuiQuickActionsComponent::openOnlineSettings);
        this.favoritesButton.addClickListener(new ClickGuiQuickActionsVisibleModulesClickHandler(this));
        this.favoritesButton.setToolTipText("Favorites");
        this.addChildren(this.onlineSettingsButton, this.favoritesButton, this.overlaysButton);
        this.activeOverlayIndicators.add(new ClickGuiQuickActionActiveFrameIndicator("newtextgui", ClientSettings.getFrame(TextGuiSettingsFrame.class), 5));
        this.activeOverlayIndicators.add(new ClickGuiQuickActionActiveFrameIndicator("newrearview", ClientSettings.getFrame(OnlinePlayerPreviewSettingsFrame.class), 6));
        this.activeOverlayIndicators.add(new ClickGuiQuickActionActiveFrameIndicator("newduelinfo", ClientSettings.getFrame(OnlineCombatStatsSettingsFrame.class), 6));
        this.activeOverlayIndicators.add(new ClickGuiQuickActionActiveFrameIndicator("newtargetinfo", ClientSettings.getFrame(TargetInfoSettingsFrame.class), 7));
        this.activeOverlayIndicators.add(new ClickGuiQuickActionActiveFrameIndicator("newradar", ClientSettings.getFrame(OnlineRadarSettingsFrame.class), 7));
    }


    @Override
    public void g(GuiMouseEvent guiMouseEvent) {
    }

    @Override
    public void H() {
        GuiRenderPrimitives.C(this.G$src$D$1b2f02a(), this.n(), this.A(), this.L(), this.getDisabledOverlayColor());
        this.onlineSettingsButton.setX(this.getX() + 3.0);
        this.onlineSettingsButton.setY(this.getY());
        this.onlineSettingsButton.setComponentHeight(this.getRenderedHeight());
        this.favoritesButton.setX(this.getX() + this.getComponentWidth() - 32.0);
        this.favoritesButton.setY(this.getY());
        this.favoritesButton.setComponentHeight(this.getRenderedHeight());
        this.favoritesButton.setOverrideColor(ClientSettings.getFrame(VisibleModuleListFrame.class).isVisible() ? (this.favoritesButton.isHovered() ? ClickGuiQuickActionsComponent.J.Y : ClickGuiQuickActionsComponent.J.I) : null);
        this.overlaysButton.setX(this.getX() + this.getComponentWidth() - 18.0);
        this.overlaysButton.setY(this.getY());
        this.overlaysButton.setComponentHeight(this.getRenderedHeight());
        boolean hasActiveOverlay = false;
        double iconCenterY = this.getY() + this.getRenderedHeight() / 2.0;
        double iconX = (float)(this.getX() + this.getComponentWidth() - 17.5 - 8.0);
        for (ClickGuiQuickActionActiveFrameIndicator clickGuiQuickActionActiveFrameIndicator : this.activeOverlayIndicators) {
            if (clickGuiQuickActionActiveFrameIndicator.getFrame() == null || !clickGuiQuickActionActiveFrameIndicator.getFrame().isVisible()) continue;
            GuiRenderPrimitives.F(clickGuiQuickActionActiveFrameIndicator.getIconName(), iconX, iconCenterY, (double)clickGuiQuickActionActiveFrameIndicator.getIconSize(), clickGuiQuickActionActiveFrameIndicator.getIconSize(), ClickGuiQuickActionsComponent.J.W);
            hasActiveOverlay = true;
            iconX -= (double)(5.0f + (float)clickGuiQuickActionActiveFrameIndicator.getIconSize());
        }
        this.overlaysButton.setOverrideColor(hasActiveOverlay ? (this.overlaysButton.isHovered() ? ColorUtil.offsetRgb(J.z(), 10.0) : J.z()) : null);
    }

    public IconButtonComponent getOverlaysButton() {
        return this.overlaysButton;
    }

    @Deprecated
    public IconButtonComponent b$src$Lgg_vape_ui_click_component_IconButtonComponent_$1sg98rj() {
        return this.getOverlaysButton();
    }

    @Override
    public void u() {
    }

    @Override
    public void I() {
    }

    @Override
    public void F() {
    }
}

