package gg.vape.ui.click.frame.impl.online;

import gg.vape.Vape;
import gg.vape.friend.ui.UsernameEditorPanel;
import gg.vape.notification.NotificationType;
import gg.vape.ui.click.component.input.DebouncedTextInputComponent;
import gg.vape.ui.click.frame.impl.online.OnlineAccountSettingsPageComponent;

public class OnlineAccountSettingsTextInputComponent
extends DebouncedTextInputComponent {
    final OnlineAccountSettingsPageComponent settingsPage;

    private static void showUsernameChangeError(String message) {
        Vape.INSTANCE.getNotificationManager().show("Username Change", message, NotificationType.WARNING, 5000L);
    }

    public OnlineAccountSettingsTextInputComponent(OnlineAccountSettingsPageComponent settingsPage, String text, long cooldownMillis) {
        super(text, cooldownMillis);
        this.settingsPage = settingsPage;
    }

    @Override
    public float getVerticalInset() {
        return 0.0f;
    }

    @Override
    public double x() {
        return 82.0;
    }

    @Override
    public float getLeftInset() {
        return 0.0f;
    }

    private void onUsernameChanged(String username) {
        this.settingsPage.toggleUsernameEditor();
        Vape.INSTANCE.getNotificationManager().show("Username Change", "Username changed to " + username, NotificationType.INFO, 5000L);
    }

    @Override
    public void handleSubmitCooldown() {
        Vape.INSTANCE.getNotificationManager().show("Error", "You are on cooldown!", NotificationType.WARNING, 5000L);
    }

    @Override
    public void handleSubmitReady() {
        UsernameEditorPanel.submitNameChange(this.settingsPage.usernameChangeInProgress, this.getText(), this::onUsernameChanged, OnlineAccountSettingsTextInputComponent::showUsernameChangeError);
    }

    @Override
    public double C() {
        return 12.0;
    }

    @Override
    public float getRightInset() {
        return super.getRightInset();
    }
}
