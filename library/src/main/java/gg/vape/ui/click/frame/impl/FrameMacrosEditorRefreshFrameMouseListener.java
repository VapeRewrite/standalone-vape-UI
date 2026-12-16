package gg.vape.ui.click.frame.impl;

import gg.vape.ui.click.GuiMouseListener;
import gg.vape.ui.click.MouseClickButton;
import gg.vape.ui.click.frame.impl.FrameMacros;
import gg.vape.ui.click.frame.impl.FrameMacrosEditor;
import java.awt.Point;

class FrameMacrosEditorRefreshFrameMouseListener
implements GuiMouseListener {
    final FrameMacros frameMacros;
    final FrameMacrosEditor editor;

    @Override
    public void onMouseClick(Point point, MouseClickButton mouseClickButton) {
        this.frameMacros.getActiveEditor();
    }

    FrameMacrosEditorRefreshFrameMouseListener(FrameMacrosEditor frameMacrosEditor, FrameMacros frameMacros) {
        this.editor = frameMacrosEditor;
        this.frameMacros = frameMacros;
    }
}

