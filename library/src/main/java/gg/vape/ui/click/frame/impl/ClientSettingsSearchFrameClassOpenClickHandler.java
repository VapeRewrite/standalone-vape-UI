package gg.vape.ui.click.frame.impl;

import gg.vape.module.none.ClientSettings;
import gg.vape.ui.click.component.GuiClickListener;
import gg.vape.ui.click.frame.Frame;
import gg.vape.ui.click.frame.impl.ClientSettingsSearchFrame;

public class ClientSettingsSearchFrameClassOpenClickHandler
implements GuiClickListener {
    private final Class<? extends Frame> targetFrameClass;
    private final ClientSettingsSearchFrame searchFrame;

    public Class<? extends Frame> getTargetFrameClass() {
        return this.targetFrameClass;
    }

    @Deprecated
    public Class<? extends Frame> p() {
        return this.getTargetFrameClass();
    }

    public ClientSettingsSearchFrameClassOpenClickHandler(
            ClientSettingsSearchFrame searchFrame,
            Class<? extends Frame> targetFrameClass) {
        this.searchFrame = searchFrame;
        this.targetFrameClass = targetFrameClass;
    }

    @Override
    public void onPrimaryClick() {
        ClientSettings.showFrame(this.targetFrameClass);
    }
}
