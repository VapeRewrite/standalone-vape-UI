package gg.vape.ui.click.frame.impl.main;

public class ClickGuiMacrosPage extends ClickGuiPageBase {
    private final ClickGuiMacrosController controller;

    public ClickGuiMacrosPage(ClickGuiMainFrame mainFrame, double width, double height) {
        super(width, height, 104.0, 0.0, "Macros");
        this.controller = new ClickGuiMacrosController(mainFrame, this);
        this.controller.renderMacroView();
    }
}
