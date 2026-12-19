package gg.vape.ui.click.frame.impl;

import gg.vape.module.none.ClientSettings;
import gg.vape.ui.click.GuiMouseEvent;
import gg.vape.ui.click.component.GuiComponent;
import gg.vape.ui.click.component.HalfScaleIconButtonComponent;
import gg.vape.ui.click.component.IconButtonComponent;
import gg.vape.ui.click.component.SquareIconButtonComponent;
import gg.vape.ui.click.component.input.ModuleSearchInputComponent;
import gg.vape.ui.click.component.module.ModuleComponent;
import gg.vape.ui.click.frame.FrameHeaderComponent;
import gg.vape.ui.click.frame.impl.ModuleSearchFrame;
import gg.vape.ui.click.frame.impl.ModuleSearchFrameHeaderRefreshListener;
import gg.vape.ui.click.frame.impl.hud.HudModuleListPanel;
import gg.vape.ui.click.frame.impl.hud.HudModuleOverviewListFrame;
import gg.vape.ui.click.frame.impl.hud.HudModuleSelectorFrame;
import gg.vape.unmap.ModeSelection;
import gg.vape.utils.render.GuiRenderPrimitives;
import gg.vape.value.ModuleNameSuggestionProvider;
import java.awt.Color;
import java.util.List;

public class ModuleSearchFrameHeader
extends FrameHeaderComponent {
    private final ModuleSearchFrame searchFrame;
    private final IconButtonComponent legitModeButton;
    private final SquareIconButtonComponent clearButton;
    private final IconButtonComponent searchButton = new IconButtonComponent("newsearch", 0.9);
    private final ModuleSearchInputComponent searchInput;
    private boolean legitModulesOpen;

    public void refreshSearchResults() {
        boolean preserveSearchFocus = ClientSettings.activeComponent == this.searchInput;
        try {
            this.searchFrame.G(null);
            this.searchFrame.searchModules(this.searchInput.getText());
        } finally {
            if (preserveSearchFocus) {
                ClientSettings.activeComponent = this.searchInput;
            }
        }
    }

    @Deprecated
    public void K$src$V$10w6uwu() {
        this.refreshSearchResults();
    }

    @Override
    public double C() {
        return 16.0;
    }

    public void collapseExpandedModules() {
        List<GuiComponent> list = ClientSettings.getFrame(ModuleSearchFrame.class).getChildren();
        for (GuiComponent guiComponent : list) {
            if (!(guiComponent instanceof ModuleComponent)) continue;
            ModuleComponent moduleComponent = (ModuleComponent)guiComponent;
            moduleComponent.collapseValueComponents();
        }
    }

    @Deprecated
    public void l$src$V$11ec2hr() {
        this.collapseExpandedModules();
    }

    @Override
    public void I() {
    }

    private void clearSearch() {
        this.clearSearchInputAndResults();
    }

    @Override
    public void Y(double d) {
        super.Y(d);
    }

    private void focusSearchInput() {
        ClientSettings.activeComponent = this.searchInput;
    }

    @Override
    public void u() {
        this.getContainingFrame().refreshLayoutAfterChildrenChange();
    }


    public IconButtonComponent getLegitModeButton() {
        return this.legitModeButton;
    }

    @Deprecated
    public IconButtonComponent G$src$Lgg_vape_ui_click_component_IconButtonComponent_$1pnwa51() {
        return this.getLegitModeButton();
    }

    public ModuleSearchFrameHeader(ModuleSearchFrame moduleSearchFrame) {
        super(moduleSearchFrame);
        this.legitModeButton = new HalfScaleIconButtonComponent("legit_switch");
        this.clearButton = new SquareIconButtonComponent("newclose");
        this.searchInput = new ModuleSearchInputComponent(this);
        this.searchFrame = moduleSearchFrame;
        this.setPropagateMouseEvents(true);
        this.searchButton.addClickListener(this::focusSearchInput);
        this.clearButton.addClickListener(this::clearSearch);
        this.searchInput.addRefreshListener(new ModuleSearchFrameHeaderRefreshListener(this));
        this.legitModeButton.addClickListener(this::openLegitModules);
        ModuleNameSuggestionProvider moduleNameSuggestionProvider = new ModuleNameSuggestionProvider(true);
        moduleNameSuggestionProvider.setComparator(null);
        this.searchInput.setSuggestionProvider(moduleNameSuggestionProvider);
        this.addChildren(this.searchButton, this.clearButton, this.searchInput, this.legitModeButton);
    }

    public ModuleSearchInputComponent getSearchInput() {
        return this.searchInput;
    }

    @Deprecated
    public ModuleSearchInputComponent A$src$Lgg_vape_ui_click_component_input_ModuleSearchIn$1efzz7n() {
        return this.getSearchInput();
    }

    public void clearSearchInputAndResults() {
        this.collapseExpandedModules();
        this.searchInput.setText("");
        this.refreshSearchResults();
    }

    @Deprecated
    public void s() {
        this.clearSearchInputAndResults();
    }

    @Override
    public void F() {
    }

    @Override
    public void H() {
        this.searchFrame.positionSearchFrame();
        boolean usesFloatingSearchBar = ((ModeSelection)ClientSettings.INSTANCE.searchBarStyle.getValue()).equals(ClientSettings.INSTANCE.floatingSearchBarMode);
        boolean legitMenuActive = this.legitModulesOpen
                || ClientSettings.INSTANCE.getActiveStack() == ClientSettings.hudEditorStack;
        boolean showCenteredLegitButton = this.searchFrame.shouldShowCenteredLegitButton();
        boolean showLegitMode = ClientSettings.INSTANCE.showLegitMode.getEffectiveValue().booleanValue();
        boolean showCompactLegitButton = showCenteredLegitButton || (legitMenuActive && showLegitMode);
        this.searchFrame.setDisabledOverlayColor(showCompactLegitButton ? ModuleSearchFrameHeader.J.i : ModuleSearchFrameHeader.J.r);
        if (usesFloatingSearchBar && !legitMenuActive) {
            if (showLegitMode) {
                this.legitModeButton.setVisible(true);
                this.legitModeButton.setX(this.getX() + 3.0);
                this.legitModeButton.setY(this.getY() + 1.0);
                this.legitModeButton.setComponentWidth(18.0);
                this.legitModeButton.setComponentHeight(this.getRenderedHeight());
                this.legitModeButton.setUseExplicitHeight(true);
                this.legitModeButton.setShowDisabledOverlay(true);
                this.legitModeButton.setDisabledOverlayColor(Color.RED);
                if (this.legitModeButton.isHovered()) {
                    this.legitModeButton.setOverrideColor(J.z().brighter());
                } else {
                    this.legitModeButton.setOverrideColor(J.z());
                }
            } else {
                this.legitModeButton.setVisible(false);
            }
            this.searchInput.setUseExplicitHeight(true);
            double searchInputX = this.getX() + 6.0;
            if (this.legitModeButton.isVisible()) {
                searchInputX = this.legitModeButton.getX() + this.legitModeButton.getComponentWidth() + 4.0;
                GuiRenderPrimitives.d(this.legitModeButton.getX() + this.legitModeButton.getComponentWidth() + 1.0, this.getY() + 6.0, 6.0, 0.75f, new Color(100, 100, 100, 255));
            }
            this.searchInput.setX(searchInputX);
            this.searchInput.setY(this.getY());
            this.searchInput.setComponentWidth(this.legitModeButton.isVisible()
                    ? this.getComponentWidth() - this.legitModeButton.getComponentWidth() - this.clearButton.getComponentWidth() - 4.0
                    : this.getComponentWidth() - this.clearButton.getComponentWidth() - 3.0);
            this.searchInput.setComponentHeight(this.getRenderedHeight());
            if (!this.searchInput.getText().isEmpty()) {
                this.searchButton.setVisible(false);
                this.clearButton.setVisible(true);
                this.clearButton.setX(this.getX() + this.getComponentWidth() - 13.0);
                this.clearButton.setY(this.getY() + 1.0);
                this.clearButton.setComponentWidth(10.0);
                this.clearButton.setComponentHeight(this.getRenderedHeight());
            } else {
                this.clearButton.setVisible(false);
                this.searchButton.setVisible(true);
                this.searchButton.setX(this.getX() + this.getComponentWidth() - 14.0);
                this.searchButton.setY(this.getY() + 0.5);
                this.searchButton.setComponentWidth(10.0);
                this.searchButton.setComponentHeight(this.getRenderedHeight());
            }
            this.searchInput.setVisible(true);
            this.setComponentWidth(110.0);
            this.setExplicitWidth(110.0);
            this.setUseExplicitWidth(true);
            return;
        }
        this.layoutCompactHeader(showCompactLegitButton);
    }

    private void layoutCompactHeader(boolean showLegitButton) {
        this.legitModeButton.setVisible(showLegitButton);
        if (showLegitButton) {
            this.legitModeButton.setX(this.getX() + 3.0);
            this.legitModeButton.setY(this.getY() + 1.0);
            this.legitModeButton.setComponentWidth(18.0);
            this.legitModeButton.setComponentHeight(this.getRenderedHeight());
            this.legitModeButton.setUseExplicitHeight(true);
            this.legitModeButton.setShowDisabledOverlay(true);
            this.legitModeButton.setOverrideColor(this.legitModeButton.isHovered() ? J.z().brighter() : J.z());
        }
        this.searchInput.setUseExplicitHeight(true);
        double searchInputX = this.getX() + 6.0;
        if (this.legitModeButton.isVisible()) {
            // empty if block
        }
        this.searchInput.setX(searchInputX);
        this.searchInput.setY(this.getY());
        this.searchInput.setComponentWidth(this.legitModeButton.isVisible()
                ? this.getComponentWidth() - this.legitModeButton.getComponentWidth() - this.clearButton.getComponentWidth() - 4.0
                : this.getComponentWidth() - this.clearButton.getComponentWidth() - 3.0);
        this.searchInput.setComponentHeight(this.getRenderedHeight());
        if (!this.searchInput.getText().isEmpty()) {
            this.searchButton.setVisible(false);
            this.clearButton.setVisible(true);
            this.clearButton.setX(this.getX() + this.getComponentWidth() - 13.0);
            this.clearButton.setY(this.getY() + 1.0);
            this.clearButton.setComponentWidth(10.0);
            this.clearButton.setComponentHeight(this.getRenderedHeight());
        } else {
            this.clearButton.setVisible(false);
            this.searchButton.setVisible(true);
            this.searchButton.setX(this.getX() + this.getComponentWidth() - 14.0);
            this.searchButton.setY(this.getY() + 0.5);
            this.searchButton.setComponentWidth(10.0);
            this.searchButton.setComponentHeight(this.getRenderedHeight());
        }
        boolean wasSearchInputVisible = this.searchInput.isVisible();
        this.searchInput.setVisible(false);
        this.searchButton.setVisible(false);
        if (wasSearchInputVisible) {
            this.clearSearchInputAndResults();
        }
        this.setComponentWidth(22.0);
        this.setExplicitWidth(22.0);
        this.setUseExplicitWidth(true);
        this.searchFrame.positionSearchFrame();
    }

    @Override
    public void g(GuiMouseEvent guiMouseEvent) {
    }

    public void openLegitModules() {
        this.legitModulesOpen = true;
        this.searchInput.setText("");
        this.refreshSearchResults();
        if (HudModuleSelectorFrame.overviewVisible) {
            ClientSettings.getFrame(HudModuleOverviewListFrame.class).refreshFavorites();
        } else {
            ClientSettings.getFrame(HudModuleListPanel.class).refreshModules();
        }
        ClientSettings.INSTANCE.switchFrameStack(ClientSettings.hudEditorStack);
        this.searchFrame.setDisabledOverlayColor(ModuleSearchFrameHeader.J.i);
        this.layoutCompactHeader(ClientSettings.INSTANCE.showLegitMode.getEffectiveValue().booleanValue());
    }

    public void setLegitModulesOpen(boolean open) {
        this.legitModulesOpen = open;
    }
}
