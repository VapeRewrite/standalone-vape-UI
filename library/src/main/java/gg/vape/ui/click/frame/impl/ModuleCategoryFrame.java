package gg.vape.ui.click.frame.impl;

import com.google.gson.JsonObject;
import gg.vape.Vape;
import gg.vape.module.Category;
import gg.vape.module.Mod;
import gg.vape.module.ModuleDisplayScope;
import gg.vape.module.none.ClientSettings;
import gg.vape.ui.click.component.GuiComponent;
import gg.vape.ui.click.component.module.ModuleComponent;
import gg.vape.ui.click.frame.CollapsibleFrame;
import gg.vape.ui.click.frame.FrameHeaderComponent;
import gg.vape.ui.click.frame.OutlinedFrameBase;
import gg.vape.utils.NameComparator;
import java.util.ArrayList;
import java.util.Collections;

public class ModuleCategoryFrame
extends OutlinedFrameBase
implements CollapsibleFrame {
    protected ModuleCategoryFrameHeader categoryHeader;
    private Category category;
    private static final String DEFAULT_LAYOUT_CONSTRAINTS = "wrap";
    private boolean categoryCollapsed;
    private String categoryName;
    private Mod selectedModule;

    @Override
    public String getName() {
        return this.category.getName();
    }

    public Mod getSelectedModule() {
        return this.selectedModule;
    }

    @Deprecated
    public Mod N$src$Lgg_vape_module_Mod_$1rbaf6a() {
        return this.getSelectedModule();
    }

    public void initializeCategoryComponents() {
        this.categoryHeader = new ModuleCategoryFrameHeader(this, this.category.getIconKey(), this.categoryName);
        this.setHeaderComponent(this.categoryHeader);
        ArrayList<Mod> arrayList = new ArrayList<Mod>(Vape.INSTANCE.getModManager().collectMods());
        Collections.sort(arrayList, new NameComparator());
        for (Mod mod : arrayList) {
            if (!mod.getCategory().equals(this.category) || mod.getModuleDisplayScope() == ModuleDisplayScope.STANDALONE_ONLY) continue;
            ModuleComponent moduleComponent = new ModuleComponent(this, mod);
            this.addChildWithLayout(moduleComponent);
            moduleComponent.buildValueComponents();
        }
    }

    @Deprecated
    public void s$src$V$1a2f6mi() {
        this.initializeCategoryComponents();
    }

    @Deprecated
    public void G(Mod mod) {
        this.onModuleSelectionChanged(mod);
    }


    @Override
    public void toggleCollapseState() {
        if (this.categoryHeader == null) {
            return;
        }
        this.categoryCollapsed = !this.categoryCollapsed;
        this.categoryHeader.refreshCategoryContent();
    }

    @Deprecated
    @Override
    public void w() {
        this.toggleCollapseState();
    }

    public int hideInactiveModuleComponentsAndCountHiddenModules() {
        int n = 0;
        for (GuiComponent guiComponent : this.getChildren()) {
            if (guiComponent instanceof ModuleComponent) {
                boolean bl = ((ModuleComponent)guiComponent).getModule().isVisible();
                ((ModuleComponent)guiComponent).setExpanded(false);
                if (!bl) {
                    ++n;
                }
                if (ClientSettings.moduleSearchActive) {
                    guiComponent.setVisible(true);
                    continue;
                }
                guiComponent.setVisible(bl);
                continue;
            }
            if (guiComponent instanceof FrameHeaderComponent) continue;
            guiComponent.setVisible(false);
        }
        this.requestLayoutRefreshAfterStateChange();
        return n;
    }

    @Deprecated
    public int A$src$I$wwnvku() {
        return this.hideInactiveModuleComponentsAndCountHiddenModules();
    }

    @Override
    public void loadFrameState(JsonObject jsonObject) {
        super.loadFrameState(jsonObject);
        this.onModuleSelectionChanged(null);
    }

    @Override
    @Deprecated
    public void t(JsonObject jsonObject) {
        this.loadFrameState(jsonObject);
    }

    public String getCategoryName() {
        return this.categoryName;
    }

    @Deprecated
    public String L$src$Ljava_lang_String_$ahld16() {
        return this.getCategoryName();
    }

    @Override
    public void c() {
        super.c();
    }

    public ModuleComponent getModuleComponent(Mod mod) {
        for (GuiComponent guiComponent : this.getChildren()) {
            if (!(guiComponent instanceof ModuleComponent) || !((ModuleComponent)guiComponent).getModule().equals(mod)) continue;
            return (ModuleComponent)guiComponent;
        }
        return null;
    }

    @Deprecated
    public ModuleComponent W(Mod mod) {
        return this.getModuleComponent(mod);
    }

    @Override
    public boolean isCollapseStateActive() {
        return this.categoryCollapsed;
    }

    @Deprecated
    @Override
    public boolean q() {
        return this.isCollapseStateActive();
    }

    public ModuleCategoryFrame(Category category) {
        this.categoryName = category.getName();
        this.category = category;
        if (category.equals(Category.NONE)) {
            return;
        }
        this.setDisabledOverlayColor(ModuleCategoryFrame.J.i);
        this.setX(200.0);
        this.setY(100.0);
        this.getComponentLayout().setLayoutChildrenVertically(false);
        this.getComponentLayout().setDefaultConstraints(DEFAULT_LAYOUT_CONSTRAINTS);
        this.initializeCategoryComponents();
        this.setVisible(false);
    }

    public Category getCategory() {
        return this.category;
    }

    @Deprecated
    public Category G$src$Lgg_vape_module_Category_$qyt4o7() {
        return this.getCategory();
    }

    public void onModuleSelectionChanged(Mod mod) {
    }
}
