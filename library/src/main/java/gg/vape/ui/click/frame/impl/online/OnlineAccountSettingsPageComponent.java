package gg.vape.ui.click.frame.impl.online;

import gg.vape.Vape;
import gg.vape.account.AccountInfo;
import gg.vape.manager.client.OnlineConnectionManager;
import gg.vape.manager.client.OnlineSettings;
import gg.vape.notification.NotificationType;
import gg.vape.ui.click.component.FilledSpacerComponent;
import gg.vape.ui.click.component.GlyphIconComponent;
import gg.vape.ui.click.component.GuiComponent;
import gg.vape.ui.click.component.PanelComponent;
import gg.vape.ui.click.component.SimpleTextLabelComponent;
import gg.vape.ui.click.component.SpacerComponent;
import gg.vape.ui.click.component.WrappingTextLabelComponent;
import gg.vape.ui.click.component.gui.AnimatedCenteredTextLabelComponent;
import gg.vape.ui.click.component.gui.TextButton;
import gg.vape.ui.click.component.gui.TextLabel;
import gg.vape.ui.click.component.input.DebouncedTextInputComponent;
import gg.vape.ui.click.component.layout.PaddedComponent;
import gg.vape.ui.click.component.value.BooleanToggleComponent;
import gg.vape.ui.click.frame.FrameComponent;
import gg.vape.ui.click.frame.impl.online.LinkedBooleanSettingsToggleComponent;
import gg.vape.ui.click.frame.impl.online.OnlineAccountSettingsTextInputComponent;
import gg.vape.ui.click.frame.impl.online.OnlineConnectionSettingsFrame;
import gg.vape.ui.click.frame.impl.online.OnlineConnectionSettingsPageComponent;
import gg.vape.ui.click.frame.impl.profile.PublicProfileUserAvatarComponent;
import gg.vape.utils.ClipboardUtil;
import gg.vape.utils.render.ImageRenderer;
import gg.vape.value.BooleanValue;
import java.awt.Color;
import java.util.concurrent.atomic.AtomicBoolean;

public class OnlineAccountSettingsPageComponent
extends OnlineConnectionSettingsPageComponent {
    public final AtomicBoolean usernameChangeInProgress;
    @Deprecated
    public final AtomicBoolean fe;
    private static boolean fs;
    private final PanelComponent usernameDisplayPanel;
    private final PanelComponent accountProfilePanel;
    private final DebouncedTextInputComponent usernameInput;
    private final PanelComponent usernameEditPanel;
    private final PanelComponent privacySettingsPanel;
    private final TextButton logoutButton;
    private final SimpleTextLabelComponent usernameLabel;
    private final PublicProfileUserAvatarComponent userAvatar;
    private final PanelComponent accountStatusPanel;

    private BooleanToggleComponent createBooleanSettingToggle(BooleanValue value) {
        BooleanToggleComponent toggle = new BooleanToggleComponent(value.getDisplayName(), 0.8, value);
        toggle.setExplicitWidth(this.privacySettingsPanel.A());
        toggle.setUseExplicitWidth(true);
        toggle.setExplicitHeight(10.0);
        toggle.setUseExplicitHeight(true);
        toggle.setDisabledOverlayColor(OnlineAccountSettingsPageComponent.J.t);
        return toggle;
    }

    @Override
    public void initializePage() {
        this.usernameLabel.setText(currentUsername());
        this.userAvatar.W(currentUserId());
    }

    @Override
    public void c() {
        super.c();
        this.usernameLabel.setText(currentUsername());
        this.logoutButton.setLabelText("  Logout");
        ImageRenderer.drawImage(OnlineAccountSettingsPageComponent.J.W, (float)this.logoutButton.getX() + 6.0f, (float)this.logoutButton.getY() + 2.0f, "signout", 5.0f, 5.0f, false);
    }

    static {
        OnlineAccountSettingsPageComponent.setStaticState(false);
    }

    public void toggleUsernameEditor() {
        this.usernameDisplayPanel.setVisible(!this.usernameDisplayPanel.isVisible());
        this.usernameEditPanel.setVisible(!this.usernameEditPanel.isVisible());
    }

    @Deprecated
    public static void H(OnlineAccountSettingsPageComponent page) {
        page.toggleUsernameEditor();
    }

    public static boolean p() {
        return fs;
    }

    private static void openOnlineConnectionSettings() {
        OnlineConnectionSettingsFrame.getInstance().toggleSettingsNavigation();
    }

    public static boolean R$src$Z$104fbpk() {
        boolean bl = OnlineAccountSettingsPageComponent.p();
        return true;
    }

    private static void copyUsernameToClipboard() {
        String username = currentUsername();
        ClipboardUtil.setText(username);
        Vape.INSTANCE.getNotificationManager().show("Copied", "Copied " + username, NotificationType.INFO, 5000L);
    }

    private static String currentUsername() {
        AccountInfo accountInfo = Vape.INSTANCE == null ? null : Vape.INSTANCE.getAccountInfo();
        return accountInfo == null || accountInfo.getUsername() == null ? "User" : accountInfo.getUsername();
    }

    private static long currentUserId() {
        AccountInfo accountInfo = Vape.INSTANCE == null ? null : Vape.INSTANCE.getAccountInfo();
        return accountInfo == null ? -1L : accountInfo.getUserId();
    }


    public OnlineAccountSettingsPageComponent() {
        this.usernameChangeInProgress = new AtomicBoolean(false);
        this.fe = this.usernameChangeInProgress;
        this.logoutButton = new TextButton("Logout", Color.RED);
        this.accountProfilePanel = new PanelComponent(104.0, 65.0);
        this.accountStatusPanel = new PanelComponent(96.0, 18.0);
        this.privacySettingsPanel = new PanelComponent(96.0, 50.0);
        this.usernameInput = new OnlineAccountSettingsTextInputComponent(this, "Enter username", 10000L);
        this.accountProfilePanel.setShowDisabledOverlay(false);
        this.accountStatusPanel.setShowDisabledOverlay(true);
        this.privacySettingsPanel.setShowDisabledOverlay(true);
        this.accountProfilePanel.getComponentLayout().setDefaultConstraints("wrap");
        this.userAvatar = new PublicProfileUserAvatarComponent(null, 16.0, 16.0);
        this.userAvatar.setShowBorder(true);
        PanelComponent profileDetailsPanel = new PanelComponent(104.0, 24.0);
        this.usernameDisplayPanel = new PanelComponent(profileDetailsPanel.A(), 24.0);
        this.usernameDisplayPanel.getComponentLayout().setDefaultConstraints("widthwrap");
        profileDetailsPanel.h(this.usernameDisplayPanel, new Object[0]);
        this.usernameLabel = new WrappingTextLabelComponent(currentUsername(), 1.0, Color.WHITE);
        this.usernameLabel.setComponentWidth(104.0);
        this.usernameLabel.setComponentHeight(12.0);
        this.usernameLabel.setBold(true);
        this.usernameDisplayPanel.h(new PaddedComponent(0.0, 2.0, 0.0, 0.0, this.usernameLabel), "wrap");
        this.usernameEditPanel = new PanelComponent(profileDetailsPanel.A(), 24.0);
        this.usernameEditPanel.getComponentLayout().setDefaultConstraints("wrap");
        this.usernameEditPanel.setVisible(false);
        profileDetailsPanel.h(this.usernameEditPanel, new Object[0]);
        this.usernameInput.getActionButton().setIconResource("newnext");
        this.usernameInput.setBackgroundVisible(false);
        this.usernameInput.setMaxLength(16);
        this.usernameEditPanel.h(new SpacerComponent((this.usernameEditPanel.A() - this.usernameInput.A()) / 2.0, 0.0), "widthwrap");
        this.usernameEditPanel.h(this.usernameInput, new Object[0]);
        this.usernameEditPanel.h(new SpacerComponent((this.usernameEditPanel.A() - this.usernameInput.A()) / 2.0 + 4.0, 0.0), "widthwrap");
        this.usernameEditPanel.h(new FilledSpacerComponent(this.usernameInput.A() - 20.0, 1.0, OnlineAccountSettingsPageComponent.J.y), new Object[0]);
        TextLabel cancelEditLabel = new TextLabel("Cancel", 0.8, false, OnlineAccountSettingsPageComponent.J.l);
        cancelEditLabel.setExplicitHeight(10.0);
        cancelEditLabel.setExplicitWidth(22.0);
        cancelEditLabel.addClickListener(this::toggleUsernameEditor);
        this.usernameEditPanel.h(new SpacerComponent((this.usernameEditPanel.A() - cancelEditLabel.A()) / 2.0, 3.0), new Object[0]);
        this.usernameEditPanel.h(new SpacerComponent((this.usernameEditPanel.A() - cancelEditLabel.A()) / 2.0, 0.0), "widthwrap");
        this.usernameEditPanel.h(cancelEditLabel, new Object[0]);
        AnimatedCenteredTextLabelComponent copyUsernameButton = new AnimatedCenteredTextLabelComponent("COPY", OnlineAccountSettingsPageComponent.J.l);
        copyUsernameButton.setComponentWidth(19.0);
        copyUsernameButton.setComponentHeight(10.0);
        copyUsernameButton.setFontScale(0.6);
        copyUsernameButton.setBorderAlpha(0.75f);
        copyUsernameButton.setUseAlternateFont(true);
        copyUsernameButton.addClickListener(OnlineAccountSettingsPageComponent::copyUsernameToClipboard);
        GlyphIconComponent editUsernameButton = new GlyphIconComponent("newedit", 4.0, 4.0, 10.0, 10.0, OnlineAccountSettingsPageComponent.J.W, Color.WHITE, OnlineAccountSettingsPageComponent.J.l);
        editUsernameButton.setCenterVertically(true);
        editUsernameButton.setCenterHorizontally(true);
        editUsernameButton.setOffsetY(-0.5);
        editUsernameButton.addClickListener(this::toggleUsernameEditor);
        this.usernameDisplayPanel.h(new SpacerComponent(35.0, 0.0), new Object[0]);
        this.usernameDisplayPanel.h(copyUsernameButton, new Object[0]);
        this.usernameDisplayPanel.h(new SpacerComponent(3.0, 0.0), new Object[0]);
        this.usernameDisplayPanel.h(editUsernameButton, new Object[0]);
        this.accountProfilePanel.h(new PaddedComponent(this.A() / 2.0 - this.userAvatar.A() / 2.0, 6.0, this.userAvatar), new Object[0]);
        PanelComponent unusedProfilePanel = new PanelComponent(104.0, 26.0);
        unusedProfilePanel.getComponentLayout().setDefaultConstraints("warp");
        this.accountProfilePanel.h(profileDetailsPanel, new Object[0]);
        this.accountStatusPanel.setDisabledOverlayColor(OnlineAccountSettingsPageComponent.J.m);
        SimpleTextLabelComponent statusLabel = new SimpleTextLabelComponent("Status", 0.8, OnlineAccountSettingsPageComponent.J.A);
        statusLabel.setComponentHeight(this.accountStatusPanel.getRenderedHeight());
        this.accountStatusPanel.h(statusLabel, new Object[0]);
        this.logoutButton.addClickListener(OnlineConnectionManager.INSTANCE::disconnect);
        this.logoutButton.setExplicitHeight(10.0);
        this.logoutButton.setExplicitWidth(45.0);
        this.logoutButton.setNormalTextColor(OnlineAccountSettingsPageComponent.J.Z);
        this.logoutButton.setDeriveTextColorFromBackground(false);
        this.logoutButton.setCornerRadius(5.0f);
        this.logoutButton.setUseAlternateFont(true);
        this.logoutButton.setFontScale(0.8f);
        this.logoutButton.setBackgroundAnimationColors(OnlineAccountSettingsPageComponent.J.l, OnlineAccountSettingsPageComponent.J.y);
        this.accountStatusPanel.h(new PaddedComponent(4.0, 4.0, this.logoutButton), "alignRight");
        this.privacySettingsPanel.setDisabledOverlayColor(OnlineAccountSettingsPageComponent.J.m);
        this.privacySettingsPanel.getComponentLayout().setDefaultConstraints("wrap");
        this.privacySettingsPanel.h(new SpacerComponent(0.0, 4.0), new Object[0]);
        this.privacySettingsPanel.h(this.createBooleanSettingToggle(OnlineConnectionManager.INSTANCE.getSettings().getAutoLogin()), new Object[0]);
        Object object = OnlineConnectionManager.INSTANCE.getSettings();
        BooleanValue[] booleanValueArray = new BooleanValue[]{((OnlineSettings)object).getShareUsername(), ((OnlineSettings)object).getShareServer(), ((OnlineSettings)object).getShareInventory()};
        LinkedBooleanSettingsToggleComponent linkedBooleanSettingsToggleComponent = new LinkedBooleanSettingsToggleComponent(this, "Privacy settings", 0.8, null, booleanValueArray);
        linkedBooleanSettingsToggleComponent.setExplicitWidth(this.privacySettingsPanel.A());
        linkedBooleanSettingsToggleComponent.setUseExplicitWidth(true);
        linkedBooleanSettingsToggleComponent.setDisabledOverlayColor(OnlineAccountSettingsPageComponent.J.t);
        this.privacySettingsPanel.h(linkedBooleanSettingsToggleComponent, new Object[0]);
        TextButton textButton = new TextButton("View all settings", 0.8, OnlineAccountSettingsPageComponent.J.t, OnlineAccountSettingsPageComponent.J.z, OnlineAccountSettingsPageComponent.J.l, 7.0f, 1.0f, this.privacySettingsPanel.A() - 8.0, 14.0);
        textButton.setDeriveTextColorFromBackground(false);
        textButton.setNormalTextColor(OnlineAccountSettingsPageComponent.J.A);
        this.privacySettingsPanel.h(new PaddedComponent(4.0, 2.0, textButton), new Object[0]);
        textButton.addClickListener(OnlineAccountSettingsPageComponent::openOnlineConnectionSettings);
        FrameComponent accountSettingsPanel = new PanelComponent(96.0, 75.0);
        accountSettingsPanel.getComponentLayout().setDefaultConstraints("wrap");
        accountSettingsPanel.h(this.accountStatusPanel, new Object[0]);
        accountSettingsPanel.h(new SpacerComponent(0.0, 4.0), new Object[0]);
        accountSettingsPanel.h(this.privacySettingsPanel, new Object[0]);
        this.addChildren(this.accountProfilePanel, new PaddedComponent(4.0, 0.0, accountSettingsPanel));
    }

    public static void setStaticState(boolean state) {
        fs = state;
    }

    @Deprecated
    public static void C(boolean state) {
        OnlineAccountSettingsPageComponent.setStaticState(state);
    }
}
