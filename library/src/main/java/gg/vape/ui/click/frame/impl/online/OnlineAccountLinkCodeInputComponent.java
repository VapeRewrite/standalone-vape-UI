package gg.vape.ui.click.frame.impl.online;

import gg.vape.friend.ui.OnlineFriendUiHelper;
import gg.vape.ui.click.component.input.DebouncedTextInputComponent;
import gg.vape.ui.click.frame.impl.online.OnlineAccountLinkCodePageComponent;
import gg.vape.ui.notification.NotificationType;

class OnlineAccountLinkCodeInputComponent
extends DebouncedTextInputComponent {
    private final OnlineAccountLinkCodePageComponent registrationPage;
    private static final String COOLDOWN_MESSAGE = "You are on cooldown!";

    @Override
    public void handleSubmitCooldown() {
        OnlineFriendUiHelper.showNotification(NotificationType.WARNING, COOLDOWN_MESSAGE);
    }

    OnlineAccountLinkCodeInputComponent(OnlineAccountLinkCodePageComponent registrationPage, String text, long cooldownMillis) {
        super(text, cooldownMillis);
        this.registrationPage = registrationPage;
    }

    @Override
    public double C() {
        return 24.0;
    }

    @Override
    public double x() {
        return 104.0;
    }

    @Override
    public void handleSubmitReady() {
        this.registrationPage.submitRegistration();
    }
}
