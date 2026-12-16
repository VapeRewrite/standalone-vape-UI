package gg.vape.ui.click.frame.impl;

import gg.vape.ui.click.component.TextInputComponentBase;
import gg.vape.ui.click.frame.impl.FrameMacros;
import gg.vape.ui.click.frame.impl.FrameMacrosAddMacroClickHandler;
import gg.vape.ui.click.frame.impl.FrameMacrosAddMacroKeyTypedListener;
import gg.vape.ui.click.frame.impl.FrameMacrosEditor;

public class FrameMacrosAddMacroInputComponent
extends TextInputComponentBase {
    private FrameMacrosEditor editor;
    private String pendingMacroName;
    private boolean waitingForKeybind;

    static boolean isWaitingForKeybind(FrameMacrosAddMacroInputComponent input) {
        return input.waitingForKeybind;
    }

    @Deprecated
    static boolean p$src$Z$xrofzd(FrameMacrosAddMacroInputComponent input) {
        return FrameMacrosAddMacroInputComponent.isWaitingForKeybind(input);
    }

    public FrameMacrosAddMacroInputComponent(FrameMacros frameMacros) {
        super("");
        this.actionButton.setIconResource("newnext");
        this.addKeyTypedListener(new FrameMacrosAddMacroKeyTypedListener(this, frameMacros));
        this.actionButton.addClickListener(new FrameMacrosAddMacroClickHandler(this, frameMacros));
    }

    @Override
    public void submit() {
        if (!this.waitingForKeybind) {
            if (!this.hasNonBlankText()) {
                this.setText("");
                return;
            }
            this.pendingMacroName = this.getText();
        }
        this.waitingForKeybind = !this.waitingForKeybind;
        this.actionButtonColor = this.waitingForKeybind ? FrameMacrosAddMacroInputComponent.J.K : null;
    }

    static String getPendingMacroName(FrameMacrosAddMacroInputComponent input) {
        return input.pendingMacroName;
    }

    @Deprecated
    static String j(FrameMacrosAddMacroInputComponent input) {
        return FrameMacrosAddMacroInputComponent.getPendingMacroName(input);
    }

    static FrameMacrosEditor getEditor(FrameMacrosAddMacroInputComponent input) {
        return input.editor;
    }

    @Deprecated
    static FrameMacrosEditor p(FrameMacrosAddMacroInputComponent input) {
        return FrameMacrosAddMacroInputComponent.getEditor(input);
    }

    @Override
    public double C() {
        return this.editor != null ? this.editor.L() : 20.0;
    }

    static FrameMacrosEditor setEditor(FrameMacrosAddMacroInputComponent input, FrameMacrosEditor editor) {
        input.editor = editor;
        return input.editor;
    }

    @Deprecated
    static FrameMacrosEditor w(FrameMacrosAddMacroInputComponent input, FrameMacrosEditor editor) {
        return FrameMacrosAddMacroInputComponent.setEditor(input, editor);
    }

    @Override
    public void H() {
        if (this.editor != null) {
            if (!this.editor.isVisible()) {
                this.editor = null;
                this.getParentFrameComponent().refreshLayoutAfterChildrenChange();
            } else {
                this.actionButton.setVisible(false);
                this.editor.setX(this.getX());
                this.editor.setY(this.getY());
                return;
            }
        }
        this.actionButton.setVisible(true);
        if (this.waitingForKeybind) {
            this.setText("");
            this.setBackgroundColor(FrameMacrosAddMacroInputComponent.J.m);
            this.setPlaceholderText("Press a key to bind");
            this.actionButton.setIconResource("newbind");
            this.setInputEnabled(false);
        } else {
            this.setBackgroundColor(FrameMacrosAddMacroInputComponent.J.r);
            this.setPlaceholderText("Type item name");
            this.actionButton.setIconResource("newnext");
            this.setInputEnabled(true);
        }
        super.H();
    }

    @Override
    public double x() {
        return 110.0;
    }
}
