package gg.vape.ui.click.frame.impl.hud;

import gg.vape.module.none.ClientSettings;
import gg.vape.ui.click.GuiMouseEvent;
import gg.vape.ui.click.component.HalfScaleIconButtonComponent;
import gg.vape.ui.click.component.IconButtonComponent;
import gg.vape.ui.click.frame.FrameHeaderComponent;
import gg.vape.ui.click.frame.FrameHeaderMainLayerClickHandler;
import gg.vape.ui.click.frame.impl.ModuleSearchFrame;
import gg.vape.ui.click.frame.impl.hud.HudEditorReturnToMainLayerFrame;

public class HudEditorReturnToMainLayerHeaderComponent
extends FrameHeaderComponent {
    private static final String ICON = "cheat_switch";
    private final HudEditorReturnToMainLayerFrame frame;
    private final IconButtonComponent returnButton = new HalfScaleIconButtonComponent(ICON);

    @Override
    public boolean isVisible() {
        return true;
    }

    @Override
    public void I() {
    }

    @Override
    public void g(GuiMouseEvent guiMouseEvent) {
    }

    @Override
    public void H() {
        this.frame.centerAtTop();
        this.returnButton.setComponentWidth(this.getComponentWidth() - 2.0);
        this.returnButton.setComponentHeight(this.getRenderedHeight() - 2.0);
        this.returnButton.setX(this.getX()
                + (this.getComponentWidth() - this.returnButton.getComponentWidth()) / 2.0);
        this.returnButton.setY(this.getY()
                + (this.getRenderedHeight() - this.returnButton.getRenderedHeight()) / 2.0);
        if (this.isHovered()) {
            this.returnButton.setOverrideColor(J.z().brighter());
        } else {
            this.returnButton.setOverrideColor(J.z());
        }
        this.returnButton.setVisible(true);
    }

    @Override
    public double A() {
        return 22.0;
    }

    @Override
    public double getIntrinsicWidth() {
        return 22.0;
    }

    @Override
    public void F() {
    }

    public IconButtonComponent getReturnButton() {
        return this.returnButton;
    }

    @Override
    public double L() {
        return 16.0;
    }

    @Override
    public void u() {
    }

    public HudEditorReturnToMainLayerHeaderComponent(HudEditorReturnToMainLayerFrame hudEditorReturnToMainLayerFrame) {
        super(hudEditorReturnToMainLayerFrame);
        this.frame = hudEditorReturnToMainLayerFrame;
        this.returnButton.addClickListener(new FrameHeaderMainLayerClickHandler());
        this.returnButton.addClickListener(() -> {
            ModuleSearchFrame moduleSearchFrame = ClientSettings.moduleSearchFrame;
            if (moduleSearchFrame != null) {
                moduleSearchFrame.getHeader().setLegitModulesOpen(false);
            }
        });
        this.addChildren(this.returnButton);
        this.setVisible(true);
    }
}

