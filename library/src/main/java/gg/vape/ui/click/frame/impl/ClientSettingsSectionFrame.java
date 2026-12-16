package gg.vape.ui.click.frame.impl;

import gg.vape.module.none.ClientSettings;
import gg.vape.ui.click.component.ColorDividerComponent;
import gg.vape.ui.click.frame.Frame;
import gg.vape.ui.click.frame.impl.ClientSettingsSearchFrame;
import gg.vape.ui.click.frame.impl.ClientSettingsSectionFrameCloseSearchClickHandler;
import gg.vape.ui.click.frame.impl.ClientSettingsSectionFrameCloseSettingsClickHandler;
import gg.vape.ui.click.frame.impl.SettingsFrameHeaderComponent;

public class ClientSettingsSectionFrame
extends Frame {
    private String sectionTitle = "Settings";

    public ClientSettingsSectionFrame() {
        this.setDisabledOverlayColor(ClientSettingsSectionFrame.J.i);
        this.getComponentLayout().setLayoutChildrenVertically(false);
        this.getComponentLayout().setDefaultConstraints("wrap");
        ClientSettingsSearchFrame clientSettingsSearchFrame = ClientSettings.getFrame(ClientSettingsSearchFrame.class);
        this.Y(clientSettingsSearchFrame.L());
        this.o(clientSettingsSearchFrame.A());
        this.rebuildHeader();
        this.addChildren(new ColorDividerComponent(ClientSettingsSectionFrame.J.l));
        this.setVisible(false);
        this.L(false, false);
    }


    public ClientSettingsSectionFrame setSectionTitle(String sectionTitle) {
        this.sectionTitle = sectionTitle;
        return this;
    }

    @Deprecated
    public ClientSettingsSectionFrame z(String sectionTitle) {
        return this.setSectionTitle(sectionTitle);
    }

    @Override
    public void v() {
    }

    @Override
    public void Y() {
        this.Y(238.0);
    }

    @Override
    public String getName() {
        return this.sectionTitle;
    }

    public void rebuildHeader() {
        if (this.getHeaderComponent() != null) {
            this.removeChild(this.getHeaderComponent());
        }
        SettingsFrameHeaderComponent settingsFrameHeaderComponent = new SettingsFrameHeaderComponent(this, this.sectionTitle);
        settingsFrameHeaderComponent.n(new ClientSettingsSectionFrameCloseSettingsClickHandler(this));
        settingsFrameHeaderComponent.f(new ClientSettingsSectionFrameCloseSearchClickHandler(this));
        this.Y(settingsFrameHeaderComponent);
    }

    @Deprecated
    public void s$src$V$yca8r0() {
        this.rebuildHeader();
    }
}

