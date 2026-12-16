package gg.vape.ui.click.frame.impl;

import gg.vape.Vape;
import gg.vape.module.Category;
import gg.vape.module.Mod;
import gg.vape.module.none.ClientSettings;
import gg.vape.ui.click.component.module.ModuleComponent;
import gg.vape.ui.click.frame.impl.ModuleCategoryFrame;
import gg.vape.ui.click.frame.impl.ModuleSearchFrameHeader;
import gg.vape.unmap.ModeSelection;
import gg.vape.utils.StringUtils;
import gg.vape.wrapper.impl.Minecraft;

public class ModuleSearchFrame
extends ModuleCategoryFrame {
    private ModuleSearchFrameHeader header;

    public void searchModules(String searchQuery) {
        this.removeMarkedChildren();
        ClientSettings.activeTooltips = null;
        if (searchQuery == null || searchQuery.length() < 1) {
            return;
        }
        for (Mod mod : Vape.INSTANCE.getModManager().collectMods()) {
            if (mod.getCategory().equals(Category.NONE)) continue;
            String normalizedModuleName = StringUtils.y(mod.getName());
            String normalizedQuery = StringUtils.y(searchQuery);
            if (mod.getCategory().equals(Category.OTHER)
                    ? !normalizedModuleName.equals(normalizedQuery)
                    : !normalizedModuleName.contains(normalizedQuery)) continue;
            ModuleComponent moduleComponent = new ModuleComponent(this, mod);
            this.h(moduleComponent, new Object[0]);
            moduleComponent.buildValueComponents();
        }
    }

    @Deprecated
    public void D(String searchQuery) {
        this.searchModules(searchQuery);
    }

    @Override
    public boolean isVisible() {
        return ((ModeSelection)ClientSettings.INSTANCE.searchBarStyle.getValue())
                .equals(ClientSettings.INSTANCE.floatingSearchBarMode)
                || this.shouldShowCenteredLegitButton();
    }

    public boolean shouldShowCenteredLegitButton() {
        if (!ClientSettings.INSTANCE.showLegitMode.getEffectiveValue().booleanValue()) {
            return false;
        }
        ModeSelection searchBarStyle = (ModeSelection)ClientSettings.INSTANCE.searchBarStyle.getValue();
        return searchBarStyle.equals(ClientSettings.INSTANCE.noSearchBarMode)
                || searchBarStyle.equals(ClientSettings.INSTANCE.integratedSearchBarMode);
    }

    @Override
    public void w() {
    }

    @Override
    public String getName() {
        return "ModuleSearch";
    }

    public ModuleSearchFrame() {
        super(Category.NONE);
        this.setDisabledOverlayColor(ModuleSearchFrame.J.r);
        this.getComponentLayout().setLayoutChildrenVertically(false);
        this.getComponentLayout().setDefaultConstraints("wrap");
        this.movable = false;
        this.header = new ModuleSearchFrameHeader(this);
        this.Y(this.header);
    }

    public ModuleSearchFrameHeader getHeader() {
        return this.header;
    }

    @Deprecated
    public ModuleSearchFrameHeader n$src$Lgg_vape_ui_click_frame_impl_ModuleSearchFrameHe$xia8v2() {
        return this.getHeader();
    }

    public void positionSearchFrame() {
        double centerX = (double)Minecraft.J() / (4.0 * Vape.INSTANCE.getClientSettings().getGuiScaleFactor());
        double frameWidth = this.shouldShowCenteredLegitButton() ? 22.0 : this.A();
        this.M(centerX - frameWidth / 2.0, 7.0);
    }

    @Deprecated
    public void p() {
        this.positionSearchFrame();
    }

    @Override
    public void v() {
    }

    @Override
    public void Y() {
        if (this.n() != 7.0) {
            this.positionSearchFrame();
        }
    }

}

