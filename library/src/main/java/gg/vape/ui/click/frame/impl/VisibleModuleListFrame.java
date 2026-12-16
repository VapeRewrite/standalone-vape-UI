package gg.vape.ui.click.frame.impl;

import gg.vape.Vape;
import gg.vape.module.Category;
import gg.vape.module.Mod;
import gg.vape.ui.click.component.GuiComponent;
import gg.vape.ui.click.component.module.ModuleComponent;
import gg.vape.ui.click.frame.impl.ModuleCategoryFrame;
import gg.vape.ui.click.frame.impl.ModuleCategoryFrameHeader;
import java.util.concurrent.CopyOnWriteArrayList;

public class VisibleModuleListFrame
extends ModuleCategoryFrame {
    private static VisibleModuleListFrame instance;


    public VisibleModuleListFrame() {
        super(Category.FAVORITES);
        instance = this;
    }

    @Override
    public void initializeCategoryComponents() {
        this.categoryHeader = new ModuleCategoryFrameHeader(this, "newfavorites", "Favorites");
        this.setHeaderComponent(this.categoryHeader);
    }

    @Override
    @Deprecated
    public void s$src$V$1a2f6mi() {
        this.initializeCategoryComponents();
    }

    public static VisibleModuleListFrame getInstance() {
        return instance;
    }

    @Deprecated
    public static VisibleModuleListFrame U$src$Lgg_vape_ui_click_frame_impl_VisibleModuleListFr$168oq2s() {
        return getInstance();
    }

    @Override
    public void v() {
    }

    public static void refreshVisibleModules() {
        instance.removeMarkedChildren();
        try {
            CopyOnWriteArrayList<Mod> copyOnWriteArrayList = new CopyOnWriteArrayList<Mod>(Vape.INSTANCE.getModuleProfileMetadataCodec().getSelectedModules());
            for (Mod mod : copyOnWriteArrayList) {
                ModuleComponent moduleComponent = new ModuleComponent(instance, mod);
                instance.addChildWithLayout(moduleComponent);
                moduleComponent.buildValueComponents();
            }
        }
        catch (Exception exception) {
            Vape.logThrowable(exception);
        }
    }

    @Deprecated
    public static void e() {
        refreshVisibleModules();
    }

    @Override
    public void Y() {
    }

    public static ModuleComponent findModuleComponent(Mod mod) {
        for (GuiComponent guiComponent : instance.getChildren()) {
            if (!(guiComponent instanceof ModuleComponent) || !((ModuleComponent)guiComponent).getModule().equals(mod)) continue;
            return (ModuleComponent)guiComponent;
        }
        return null;
    }

    @Deprecated
    public static ModuleComponent A(Mod mod) {
        return findModuleComponent(mod);
    }
}

