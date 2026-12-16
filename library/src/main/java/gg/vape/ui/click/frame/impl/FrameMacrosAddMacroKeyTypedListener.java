package gg.vape.ui.click.frame.impl;

import gg.vape.Vape;
import gg.vape.module.Macro;
import gg.vape.module.none.ClientSettings;
import gg.vape.ui.click.component.GuiKeyTypedListener;
import gg.vape.ui.click.frame.impl.FrameMacros;
import gg.vape.ui.click.frame.impl.FrameMacrosAddMacroInputComponent;
import gg.vape.ui.click.frame.impl.FrameMacrosEditor;

class FrameMacrosAddMacroKeyTypedListener
implements GuiKeyTypedListener {
    final FrameMacros frameMacros;
    final FrameMacrosAddMacroInputComponent inputComponent;


    FrameMacrosAddMacroKeyTypedListener(FrameMacrosAddMacroInputComponent frameMacrosAddMacroInputComponent, FrameMacros frameMacros) {
        this.inputComponent = frameMacrosAddMacroInputComponent;
        this.frameMacros = frameMacros;
    }

    @Override
    public void onKeyTyped(char c, int n) {
        if (FrameMacrosAddMacroInputComponent.isWaitingForKeybind(this.inputComponent)) {
            this.inputComponent.submit();
            if (FrameMacrosAddMacroInputComponent.getPendingMacroName(this.inputComponent) != null) {
                String macroName = FrameMacrosAddMacroInputComponent.getPendingMacroName(this.inputComponent);
                Macro macro = Macro.create(macroName);
                if (Vape.INSTANCE.getMacrosManager().getMacro(macroName) != null) {
                    this.inputComponent.setText("");
                    ClientSettings.activeComponent = null;
                    return;
                }
                ClientSettings.activeComponent = null;
                FrameMacrosAddMacroInputComponent.setEditor(this.inputComponent, new FrameMacrosEditor(this.frameMacros, macro));
                FrameMacrosAddMacroInputComponent.getEditor(this.inputComponent).configureAsInitialMacroEditor();
                this.inputComponent.addChildren(FrameMacrosAddMacroInputComponent.getEditor(this.inputComponent));
            }
            this.inputComponent.setText("");
        }
    }
}

