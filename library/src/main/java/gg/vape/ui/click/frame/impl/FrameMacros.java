package gg.vape.ui.click.frame.impl;

import gg.vape.event.EventBus;
import gg.vape.event.EventHandler;
import gg.vape.event.EventListener;
import gg.vape.event.impl.ProfileChangeEvent;
import gg.vape.module.Macro;
import gg.vape.ui.click.GuiMouseEvent;
import gg.vape.ui.click.component.GuiComponent;
import gg.vape.ui.click.frame.CloseableFrameHeaderComponent;
import gg.vape.ui.click.frame.CollapsibleFrame;
import gg.vape.ui.click.frame.FrameHeaderComponent;
import gg.vape.ui.click.frame.OutlinedFrameBase;
import gg.vape.ui.click.frame.impl.FrameMacrosAddMacroInputComponent;
import gg.vape.ui.click.frame.impl.FrameMacrosEditor;
import gg.vape.unmap.ColorUtil;
import gg.vape.utils.render.GuiRenderPrimitives;
import java.util.function.Predicate;

public class FrameMacros
extends OutlinedFrameBase
implements CollapsibleFrame,
EventListener {
    public static FrameMacros instance;
    @Deprecated
    public static FrameMacros jo;
    private boolean expanded;
    private FrameMacrosEditor activeEditor;

    public static FrameMacros getInstance() {
        return instance;
    }

    @Override
    public void dispatchMouseEvent(GuiMouseEvent guiMouseEvent) {
        if (this.activeEditor != null) {
            this.activeEditor.dispatchMouseEvent(guiMouseEvent);
            return;
        }
        super.dispatchMouseEvent(guiMouseEvent);
    }

    private void updateChildVisibility() {
        for (GuiComponent guiComponent : this.getChildren()) {
            if (guiComponent instanceof FrameHeaderComponent) continue;
            guiComponent.setVisible(this.expanded);
        }
        this.refreshLayoutAfterChildrenChange();
    }


    public FrameMacros() {
        this.setDisabledOverlayColor(FrameMacros.J.i);
        this.K(300.0);
        this.S(100.0);
        this.expanded = true;
        this.setVisible(false);
        this.getComponentLayout().setLayoutChildrenVertically(false);
        this.getComponentLayout().setDefaultConstraints("wrap");
        this.Y(new CloseableFrameHeaderComponent(this, "newmacros", "Macros"));
        this.addChildren(new FrameMacrosAddMacroInputComponent(this));
        instance = this;
        jo = this;
        EventBus.getInstance().registerListener(this, new Predicate[0]);
    }

    @EventHandler
    public void U(ProfileChangeEvent profileChangeEvent) {
        this.activeEditor = null;
    }

    public FrameMacrosEditor getActiveEditor() {
        return this.activeEditor;
    }

    @Deprecated
    public FrameMacrosEditor l$src$Lgg_vape_ui_click_frame_impl_FrameMacrosEditor_$1712c36() {
        return this.getActiveEditor();
    }

    @Override
    public void toggleCollapseState() {
        this.expanded = !this.expanded;
        this.updateChildVisibility();
    }

    @Deprecated
    @Override
    public void w() {
        this.toggleCollapseState();
    }

    @Deprecated
    public void v(Macro macro) {
        this.addChildren(new FrameMacrosEditor(this, macro));
    }

    public void openMacroEditor(Macro macro) {
        this.addChildren(new FrameMacrosEditor(this, macro));
    }

    @Override
    public void J() {
        if (this.activeEditor != null) {
            if (this.activeEditor.t()) {
                this.activeEditor.J();
            }
            return;
        }
        super.J();
    }

    @Override
    public void c() {
        super.c();
        if (this.activeEditor != null) {
            double d = this.activeEditor.n() + this.activeEditor.L() - (this.n() + this.getViewportHeight());
            if (d > 0.0) {
                this.applyScrollOffset(this.getScrollOffset() - d);
            }
            GuiRenderPrimitives.C(this.G$src$D$1b2f02a(), this.n(), this.A(), Math.min(this.L(), this.getViewportHeight()), ColorUtil.withAlpha(this.getDisabledOverlayColor(), 100));
            this.activeEditor.c();
        }
    }

    @Override
    public void v() {
    }

    @Override
    public void Y() {
    }

    public void setActiveEditor(FrameMacrosEditor editor) {
        this.activeEditor = editor;
    }

    @Deprecated
    public void X(FrameMacrosEditor editor) {
        this.setActiveEditor(editor);
    }

    public void removeMacroEditor(Macro macro) {
        for (GuiComponent guiComponent : this.getChildren()) {
            if (!(guiComponent instanceof FrameMacrosEditor) || !((FrameMacrosEditor)guiComponent).getMacro().getName().equals(macro.getName())) continue;
            this.removeChild(guiComponent);
        }
    }

    @Deprecated
    public void Z(Macro macro) {
        this.removeMacroEditor(macro);
    }

    @Override
    public String getName() {
        return "Macros";
    }

    @Override
    public boolean isCollapseStateActive() {
        return this.expanded;
    }

    @Deprecated
    @Override
    public boolean q() {
        return this.isCollapseStateActive();
    }
}

