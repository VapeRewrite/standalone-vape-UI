package gg.vape.ui.click.frame.impl.online;

import gg.vape.manager.client.OnlineAccountState;
import gg.vape.manager.client.OnlineConnectionManager;
import gg.vape.ui.click.component.IconGlyphComponent;
import gg.vape.ui.click.component.SpacerComponent;
import gg.vape.ui.click.component.WrappingTextLabelComponent;
import gg.vape.ui.click.component.gui.UnderlinedTextLabel;
import gg.vape.ui.click.component.layout.PaddedComponent;

import java.awt.Color;

public class OnlineAccountUnavailablePageComponent
extends OnlineConnectionSettingsPageComponent {
    private final WrappingTextLabelComponent errorMessageLabel;
    private final UnderlinedTextLabel retryConnectionLabel;


    public OnlineAccountUnavailablePageComponent() {
        this.getComponentLayout().setDefaultConstraints("wrap");
        IconGlyphComponent warningIcon = new IconGlyphComponent("warning_48", 12.0f, 12.0f);
        this.h(new PaddedComponent(20.0, 0.0, 45.0, 45.0, warningIcon), new Object[0]);
        this.h(new SpacerComponent(0.0, 5.0), new Object[0]);
        WrappingTextLabelComponent headingLabel = new WrappingTextLabelComponent("Error establishing connection", 1.0);
        headingLabel.setBold(true);
        headingLabel.setComponentWidth(this.getComponentWidth() - 30.0);
        headingLabel.setComponentHeight(20.0);
        headingLabel.setTextColor(OnlineAccountUnavailablePageComponent.J.q);
        this.h(new PaddedComponent(0.0, 0.0, 15.0, 15.0, headingLabel), new Object[0]);
        this.h(new SpacerComponent(0.0, 5.0), new Object[0]);
        this.errorMessageLabel = new WrappingTextLabelComponent("Unknown", 0.8);
        this.errorMessageLabel.setComponentWidth(this.getComponentWidth() - 30.0);
        this.errorMessageLabel.setComponentHeight(20.0);
        this.errorMessageLabel.setTextColor(OnlineAccountUnavailablePageComponent.J.A);
        this.h(new PaddedComponent(0.0, 0.0, 15.0, 15.0, this.errorMessageLabel), new Object[0]);
        this.retryConnectionLabel = new UnderlinedTextLabel("Try again", (double)0.8f, OnlineAccountUnavailablePageComponent.J.A, new Color(255, 255, 255, 255));
        this.retryConnectionLabel.addClickListener(OnlineAccountUnavailablePageComponent::retryConnection);
        this.retryConnectionLabel.setComponentWidth(50.0);
        this.retryConnectionLabel.setComponentHeight(10.0);
        this.h(new PaddedComponent(40.0, 0.0, 26.0, 0.0, this.retryConnectionLabel), new Object[0]);
    }

    private static void retryConnection() {
        OnlineConnectionManager.INSTANCE.connect();
    }

    @Override
    public void initializePage() {
        if (OnlineConnectionManager.INSTANCE.getAccountState().equals((Object)OnlineAccountState.BANNED)) {
            this.errorMessageLabel.setText("You have been banned from Vape Online");
        } else if (OnlineConnectionManager.INSTANCE.getAccountState().equals((Object)OnlineAccountState.REGISTRATION_OFFLINE)) {
            this.errorMessageLabel.setText("Registration is currently offline");
        } else {
            this.errorMessageLabel.setText("Unknown error");
        }
    }
}

