package gg.vape.ui.click.frame.impl;

import gg.vape.ui.click.GuiMouseEvent;
import gg.vape.ui.click.component.GuiClickListener;
import gg.vape.ui.click.component.GuiComponent;
import gg.vape.ui.click.component.gui.AnimatedCenteredTextLabelComponent;

public class ClientSettingsActionButtonRowComponent
extends GuiComponent {
    private final AnimatedCenteredTextLabelComponent labelButton;

    @Override
    public void g(GuiMouseEvent guiMouseEvent) {
    }

    @Override
    public double C() {
        return 15.0;
    }

    @Override
    public void I() {
    }

    @Override
    public void u() {
    }

    @Override
    public double x() {
        return 110.0;
    }

    @Override
    public void F() {
    }

    public ClientSettingsActionButtonRowComponent(String label, GuiClickListener clickListener) {
        this.labelButton = new AnimatedCenteredTextLabelComponent(label, ClientSettingsActionButtonRowComponent.J.l);
        this.labelButton.addClickListener(clickListener);
        this.addChildren(this.labelButton);
    }

    @Override
    public void H() {
        this.labelButton.setX(this.getX() + 5.0);
        this.labelButton.setY(this.getY() + 1.0);
        this.labelButton.setComponentWidth(this.getComponentWidth() - 10.0);
        this.labelButton.setComponentHeight(this.getRenderedHeight() - 2.0);
    }
}
