package gg.vape.ui.click.frame.impl.online;

import gg.vape.Vape;
import gg.vape.api.ApiResponse;
import gg.vape.api.ApiServices;
import gg.vape.manager.client.OnlineConnectionManager;
import gg.vape.module.none.ClientSettings;
import gg.vape.notification.NotificationType;
import gg.vape.ui.click.component.SpacerComponent;
import gg.vape.ui.click.component.WrappingTextLabelComponent;
import gg.vape.ui.click.component.input.DebouncedTextInputComponent;
import gg.vape.ui.click.component.layout.PaddedComponent;
import gg.vape.ui.click.frame.impl.online.OnlineAccountLinkCodeInputComponent;
import gg.vape.ui.click.frame.impl.online.OnlineConnectionSettingsPageComponent;
import java.util.concurrent.CompletableFuture;

public class OnlineAccountLinkCodePageComponent
extends OnlineConnectionSettingsPageComponent {
    private boolean registrationInProgress;
    private final WrappingTextLabelComponent statusMessageLabel;
    private final DebouncedTextInputComponent usernameInput = new OnlineAccountLinkCodeInputComponent(this, "Username", 2000L);

    @Override
    public void initializePage() {
    }

    public void submitRegistration() {
        this.usernameInput.clearFocus();
        if (this.registrationInProgress) {
            return;
        }
        this.registrationInProgress = true;
        String username = this.usernameInput.getText();
        if (username.isEmpty()) {
            this.registrationInProgress = false;
            return;
        }
        ApiServices.getInstance().registerOnlineAccount(username)
                .thenApplyAsync(response -> this.applyRegistrationResponse(username, response), ClientSettings.UI_EXECUTOR)
                .whenCompleteAsync(this::handleRegistrationResponse, ClientSettings.UI_EXECUTOR)
                .exceptionally(this::handleRegistrationException);
    }

    @Deprecated
    static void r(OnlineAccountLinkCodePageComponent page) {
        page.submitRegistration();
    }

    public OnlineAccountLinkCodePageComponent() {
        this.getComponentLayout().setDefaultConstraints("wrap");
        this.h(new SpacerComponent(0.0, 10.0), new Object[0]);
        WrappingTextLabelComponent wrappingTextLabelComponent = new WrappingTextLabelComponent("Create profile", 0.9);
        wrappingTextLabelComponent.o(this.A());
        wrappingTextLabelComponent.Y(24.0);
        wrappingTextLabelComponent.setBold(true);
        wrappingTextLabelComponent.setTextColor(OnlineAccountLinkCodePageComponent.J.A);
        this.h(wrappingTextLabelComponent, new Object[0]);
        this.usernameInput.getActionButton().setIconResource("newnext");
        this.usernameInput.setBackgroundColor(OnlineAccountLinkCodePageComponent.J.t);
        this.usernameInput.setTextColor(OnlineAccountLinkCodePageComponent.J.h);
        this.usernameInput.setLeftInset(10.0f);
        this.usernameInput.setRightInset(6.0f);
        this.h(this.usernameInput, new Object[0]);
        this.statusMessageLabel = new WrappingTextLabelComponent("Create a profile to access Vape Online features\n \nYour selected username will not be visible anywhere unless you share it privately, or publicly comment with it", 0.7);
        this.statusMessageLabel.setComponentWidth(this.A() - 20.0);
        this.statusMessageLabel.setComponentHeight(40.0);
        this.statusMessageLabel.setTextColor(OnlineAccountLinkCodePageComponent.J.Z);
        this.statusMessageLabel.setBold(true);
        this.h(new PaddedComponent(10.0, 0.0, this.statusMessageLabel), new Object[0]);
    }

    private void handleRegistrationResponse(ApiResponse response, Throwable error) {
        if (error != null) {
            this.setStatusMessage("Failed to register 1");
            Vape.INSTANCE.getNotificationManager().show("Registration Error", "Something went wrong while registering. ", NotificationType.WARNING, 5000L);
        }
        this.registrationInProgress = false;
    }

    private ApiResponse applyRegistrationResponse(String username, ApiResponse response) {
        if (response.isSuccessful()) {
            Vape.INSTANCE.getAccountInfo().setUsername(username);
            Vape.INSTANCE.getAccountInfo().getEntitlements().setRegistered(true);
            OnlineConnectionManager.INSTANCE.connect();
        } else {
            this.setStatusMessage("Registration Error:\n" + response.getError());
            Vape.INSTANCE.getNotificationManager().show("Registration Error", response.getError(), NotificationType.WARNING, 5000L);
        }
        return response;
    }

    private ApiResponse handleRegistrationException(Throwable error) {
        this.setStatusMessage("Failed to register 2");
        return null;
    }

    private void setStatusMessage(String message) {
        this.statusMessageLabel.setText(message);
        this.statusMessageLabel.setFontScale(0.7);
        this.statusMessageLabel.setBold(true);
    }
}
