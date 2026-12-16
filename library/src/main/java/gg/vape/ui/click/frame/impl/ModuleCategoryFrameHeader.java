package gg.vape.ui.click.frame.impl;

import gg.vape.module.Mod;
import gg.vape.module.none.ClientSettings;
import gg.vape.ui.click.GuiMouseEvent;
import gg.vape.ui.click.component.GuiComponent;
import gg.vape.ui.click.component.IconButtonComponent;
import gg.vape.ui.click.component.gui.TextLabel;
import gg.vape.ui.click.component.module.ModuleComponent;
import gg.vape.ui.click.frame.FrameHeaderComponent;
import gg.vape.ui.font.SmoothFontRenderer;
import gg.vape.utils.render.ImageRenderer;
import gg.vape.utils.render.RenderUtils;

public class ModuleCategoryFrameHeader
extends FrameHeaderComponent {
    private TextLabel selectedModuleLabel = new TextLabel("", 0.75);
    private int hiddenModuleCount = 0;
    private IconButtonComponent collapseButton;
    private TextLabel searchModeButton;
    private String categoryName;
    private String iconResource;
    private IconButtonComponent backButton;
    private IconButtonComponent moduleVisibilityButton;
    private TextLabel nextModuleLabel = new TextLabel("", 0.75);
    private ModuleCategoryFrame categoryFrame;

    @Override
    public double C() {
        return 18.0;
    }

    @Override
    public void I() {
    }

    @Override
    public void F() {
    }

    public void setHiddenModuleCount(int count) {
        this.hiddenModuleCount = count;
    }

    @Deprecated
    public void y(int count) {
        this.setHiddenModuleCount(count);
    }

    public static ModuleCategoryFrame getCategoryFrame(ModuleCategoryFrameHeader header) {
        return header.categoryFrame;
    }

    @Deprecated
    public static ModuleCategoryFrame e(ModuleCategoryFrameHeader header) {
        return ModuleCategoryFrameHeader.getCategoryFrame(header);
    }

    public void refreshCategoryContent() {
        if (ClientSettings.moduleSearchActive) {
            ClientSettings.moduleSearchActive = false;
            ClientSettings.refreshModuleCategoryHeaders();
        }
        if (this.categoryFrame.getSelectedModule() != null) {
            this.categoryFrame.onModuleSelectionChanged(null);
        }
        ClientSettings.refreshCategoryHeader(this.categoryFrame.getCategory());
        for (GuiComponent guiComponent : this.getContainingFrame().getChildren()) {
            if (guiComponent instanceof FrameHeaderComponent) continue;
            if (!(guiComponent instanceof ModuleComponent)) {
                guiComponent.setVisible(false);
                continue;
            }
            guiComponent.setVisible(!this.categoryFrame.isCollapseStateActive() && ((ModuleComponent)guiComponent).getModule().isVisible());
        }
        this.getContainingFrame().refreshLayoutAfterChildrenChange();
    }

    @Deprecated
    public void h() {
        this.refreshCategoryContent();
    }

    @Override
    public void g(GuiMouseEvent guiMouseEvent) {
    }


    public ModuleCategoryFrameHeader(ModuleCategoryFrame moduleCategoryFrame, String string, String string2) {
        super(moduleCategoryFrame);
        this.searchModeButton = new TextLabel("Edit");
        this.moduleVisibilityButton = new IconButtonComponent("newhide", 0.7);
        this.backButton = new IconButtonComponent("moduleback");
        this.collapseButton = new IconButtonComponent("upcollapse", 0.3);
        this.categoryFrame = moduleCategoryFrame;
        this.iconResource = string;
        this.categoryName = string2;
        this.moduleVisibilityButton.addClickListener(new ModuleCategoryFrameHeaderSearchIconClickHandler(this));
        this.moduleVisibilityButton.setToolTipText("Edit hidden modules");
        this.backButton.addClickListener(new ModuleCategoryFrameHeaderClearModuleSelectionClickHandler(this));
        this.searchModeButton.addClickListener(new ModuleCategoryFrameHeaderSearchLabelClickHandler(this));
        this.collapseButton.addClickListener(new ModuleCategoryFrameHeaderCollapseToggleClickHandler(this, moduleCategoryFrame));
        this.addChildren(this.searchModeButton, this.backButton, this.moduleVisibilityButton, this.collapseButton, this.nextModuleLabel, this.selectedModuleLabel);
    }

    @Override
    public void u() {
        if (this.categoryFrame.getSelectedModule() != null && ClientSettings.moduleSearchActive) {
            this.categoryFrame.onModuleSelectionChanged(null);
        }
    }

    public void setSelectedModule(Mod mod) {
        if (mod == null) {
            this.selectedModuleLabel.setLabelText("");
            return;
        }
        this.selectedModuleLabel.setLabelText("< " + mod.getName().toUpperCase().substring(0, 3));
        this.selectedModuleLabel.setClickListener(new ModuleCategoryFrameHeaderActionClickHandler(this, mod));
    }

    @Deprecated
    public void s(Mod mod) {
        this.setSelectedModule(mod);
    }

    @Override
    public void H() {
        SmoothFontRenderer smoothFontRenderer = this.getFontRenderer(0.9);
        double d = smoothFontRenderer.d(this.categoryName);
        double d2 = this.n() + this.L() / 2.0 - d / 2.0 + 1.0;
        float f = (float)ImageRenderer.getImageWidth(this.iconResource) / 3.5f;
        float f2 = (float)ImageRenderer.getImageHeight(this.iconResource) / 3.5f;
        double d3 = (float)this.getX() + 6.0f;
        double d4 = this.n() + this.L() / 2.0 - (double)(f2 / 2.0f) + 1.0;
        smoothFontRenderer.d(this.categoryName, d3 + (double)f + 4.0, d2, ModuleCategoryFrameHeader.J.A);
        if (this.categoryFrame.getSelectedModule() != null && !ClientSettings.moduleSearchActive) {
            this.moduleVisibilityButton.setVisible(false);
            this.searchModeButton.setVisible(false);
            this.backButton.setOverrideColor(ModuleCategoryFrameHeader.J.A);
            this.backButton.setVisible(true);
            this.backButton.setX(this.getX() + 5.0);
            this.backButton.setY(this.getY());
            this.backButton.setComponentHeight(this.getRenderedHeight());
            this.collapseButton.setVisible(false);
            this.selectedModuleLabel.setVisible(true);
            this.nextModuleLabel.setVisible(true);
            this.nextModuleLabel.setX(this.getX() + this.getComponentWidth() - 5.0 - this.nextModuleLabel.getComponentWidth());
            this.nextModuleLabel.setY(this.getY());
            this.nextModuleLabel.setComponentHeight(this.getRenderedHeight());
            this.selectedModuleLabel.setX(this.getX() + this.getComponentWidth() - 10.0 - this.nextModuleLabel.getComponentWidth() - this.selectedModuleLabel.getComponentWidth());
            this.selectedModuleLabel.setY(this.getY());
            this.selectedModuleLabel.setComponentHeight(this.getRenderedHeight());
        } else {
            this.selectedModuleLabel.setVisible(false);
            this.nextModuleLabel.setVisible(false);
            this.collapseButton.setVisible(true);
            ImageRenderer.drawImage(ModuleCategoryFrameHeader.J.A, (float)d3, (float)d4, this.iconResource, f, f2, false);
            this.backButton.setVisible(false);
            if (ClientSettings.moduleSearchActive) {
                this.moduleVisibilityButton.setVisible(false);
                this.searchModeButton.setFontScale(0.75);
                this.searchModeButton.setVisible(true);
                this.searchModeButton.setLabelText("Done");
                this.searchModeButton.setX(this.getX() + this.getComponentWidth() - 10.0 - 16.0 - smoothFontRenderer.N(this.searchModeButton.getText()) / 2.0);
                this.searchModeButton.setY(this.getY());
                this.searchModeButton.setComponentHeight(this.getRenderedHeight());
            } else {
                boolean bl = this.getContainingFrame().getBounds().Z(RenderUtils.h());
                if (((ModuleCategoryFrameHeader)this.getParentFrameComponent().getHeaderComponent()).getHiddenModuleCount() > 0) {
                    double d5 = smoothFontRenderer.N("" + this.hiddenModuleCount);
                    if (bl) {
                        smoothFontRenderer.d("" + this.hiddenModuleCount, this.getX() + this.A() - 5.0 - 16.0 - 3.0 - d5, d2, ModuleCategoryFrameHeader.J.Z);
                    }
                    this.moduleVisibilityButton.setIconResource("newhide");
                } else {
                    this.moduleVisibilityButton.setIconResource("newedit");
                }
                this.moduleVisibilityButton.setVisible(bl);
                this.searchModeButton.setVisible(false);
                this.moduleVisibilityButton.setOverrideColor(ClientSettings.moduleSearchActive ? ModuleCategoryFrameHeader.J.f : null);
                this.moduleVisibilityButton.setX(this.getX() + this.getComponentWidth() - 10.0 - 16.0);
                this.moduleVisibilityButton.setY(this.getY() + 1.0);
                this.moduleVisibilityButton.setComponentHeight(this.getRenderedHeight());
            }
            this.collapseButton.setX(this.getX() + this.getComponentWidth() - 7.5 - 8.0);
            this.collapseButton.setY(this.getY());
            this.collapseButton.setComponentHeight(this.getRenderedHeight());
            this.collapseButton.setIconResource(this.categoryFrame.isCollapseStateActive() ? "downexpand" : "upcollapse");
        }
    }

    public void setNextModule(Mod mod) {
        if (mod == null) {
            this.nextModuleLabel.setLabelText("");
            return;
        }
        this.nextModuleLabel.setLabelText(mod.getName().toUpperCase().substring(0, 3) + " >");
        this.nextModuleLabel.setClickListener(new ModuleCategoryFrameHeaderNextModuleClickHandler(this, mod));
    }

    @Deprecated
    public void S(Mod mod) {
        this.setNextModule(mod);
    }

    public int getHiddenModuleCount() {
        return this.hiddenModuleCount;
    }

    @Deprecated
    public int g$src$I$pd0er5() {
        return this.getHiddenModuleCount();
    }
}

