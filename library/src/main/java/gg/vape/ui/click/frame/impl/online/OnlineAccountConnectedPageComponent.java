package gg.vape.ui.click.frame.impl.online;

import gg.vape.Vape;
import gg.vape.account.AccountInfo;
import gg.vape.manager.client.OnlineConnectionManager;
import gg.vape.ui.click.component.PanelComponent;
import gg.vape.ui.click.component.SimpleTextLabelComponent;
import gg.vape.ui.click.component.SpacerComponent;
import gg.vape.ui.click.component.WrappingTextLabelComponent;
import gg.vape.ui.click.component.gui.TextButton;
import gg.vape.ui.click.component.layout.PaddedComponent;
import gg.vape.ui.click.frame.impl.online.OnlineConnectionSettingsPageComponent;
import gg.vape.ui.click.frame.impl.profile.PublicProfileUserAvatarComponent;
import java.awt.Color;

public class OnlineAccountConnectedPageComponent
extends OnlineConnectionSettingsPageComponent {
    private final SimpleTextLabelComponent welcomeMessageLabel;
    private final TextButton loginButton;
    private final PanelComponent welcomePanel = new PanelComponent(104.0, 65.0);
    private final PanelComponent actionsPanel = new PanelComponent(104.0, 20.0);
    private final PublicProfileUserAvatarComponent userAvatar;

    @Override
    public void initializePage() {
        this.userAvatar.W(currentUserId());
    }

    private static String currentUsername() {
        AccountInfo accountInfo = Vape.INSTANCE == null ? null : Vape.INSTANCE.getAccountInfo();
        return accountInfo == null || accountInfo.getUsername() == null ? "User" : accountInfo.getUsername();
    }

    private static long currentUserId() {
        AccountInfo accountInfo = Vape.INSTANCE == null ? null : Vape.INSTANCE.getAccountInfo();
        return accountInfo == null ? -1L : accountInfo.getUserId();
    }

    public OnlineAccountConnectedPageComponent() {
        this.getComponentLayout().setDefaultConstraints("wrap");
        this.welcomePanel.setShowDisabledOverlay(false);
        this.welcomePanel.getComponentLayout().setDefaultConstraints("wrap");
        this.userAvatar = new PublicProfileUserAvatarComponent(null, 16.0, 16.0);
        this.userAvatar.setShowBorder(true);
        this.welcomeMessageLabel = new WrappingTextLabelComponent("Welcome back,\n" + currentUsername(), 1.0, OnlineAccountConnectedPageComponent.J.A);
        this.welcomeMessageLabel.setComponentWidth(104.0);
        this.welcomeMessageLabel.setComponentHeight(12.0);
        this.welcomeMessageLabel.setBold(true);
        this.welcomePanel.h(new PaddedComponent(6.0, 6.0, this.A() / 2.0 - this.userAvatar.A() / 2.0, 0.0, this.userAvatar), new Object[0]);
        this.welcomePanel.h(new PaddedComponent(2.0, 0.0, this.welcomeMessageLabel), new Object[0]);
        this.welcomePanel.h(new SpacerComponent(0.0, 4.0), new Object[0]);
        this.actionsPanel.setShowDisabledOverlay(false);
        this.loginButton = new TextButton("Login", OnlineAccountConnectedPageComponent.J.B, OnlineAccountConnectedPageComponent.J.O);
        this.loginButton.setComponentWidth(50.0);
        this.loginButton.setComponentHeight(14.0);
        this.loginButton.setDeriveTextColorFromBackground(false);
        this.loginButton.setNormalTextColor(OnlineAccountConnectedPageComponent.J.A);
        this.loginButton.setUseAlternateFont(true);
        this.actionsPanel.h(new SpacerComponent(27.0, 0.0), new Object[0]);
        this.actionsPanel.h(this.loginButton, new Object[0]);
        this.addChildren(new SpacerComponent(0.0, 10.0), this.welcomePanel, this.actionsPanel);
        this.loginButton.addClickListener(OnlineConnectionManager.INSTANCE::connect);
    }
}
