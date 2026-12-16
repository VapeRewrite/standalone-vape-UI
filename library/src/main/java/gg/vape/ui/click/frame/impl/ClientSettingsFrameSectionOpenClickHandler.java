package gg.vape.ui.click.frame.impl;

import gg.vape.ui.click.component.GuiClickListener;
import gg.vape.ui.click.component.GuiComponent;
import gg.vape.ui.click.frame.impl.ClientSettingsFrame;
import gg.vape.ui.click.frame.impl.ClientSettingsSectionFrame;

public class ClientSettingsFrameSectionOpenClickHandler
implements GuiClickListener {
    private final String sectionName;
    private final ClientSettingsFrame settingsFrame;

    @Override
    public void onPrimaryClick() {
        ClientSettingsSectionFrame sectionFrame = ClientSettingsFrame.openSection(this.settingsFrame, this.sectionName);
        sectionFrame.addChildren(this.settingsFrame.getSectionComponents().get(this.sectionName));
    }

    public ClientSettingsFrameSectionOpenClickHandler(ClientSettingsFrame settingsFrame, String sectionName) {
        this.settingsFrame = settingsFrame;
        this.sectionName = sectionName;
    }
}
