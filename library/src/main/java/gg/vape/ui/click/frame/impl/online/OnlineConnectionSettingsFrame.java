package gg.vape.ui.click.frame.impl.online;

import gg.vape.Vape;
import gg.vape.manager.client.OnlineAccountState;
import gg.vape.manager.client.OnlineConnectionManager;
import gg.vape.manager.client.OnlineConnectionState;
import gg.vape.module.none.ClientSettings;
import gg.vape.ui.click.component.FlowLayoutComponent;
import gg.vape.ui.click.component.GuiComponent;
import gg.vape.ui.click.frame.SettingsSubpageFrame;
import gg.vape.ui.click.frame.impl.ThemeComponentGroupFactory;
import gg.vape.ui.click.layout.ComponentLayout;

public class OnlineConnectionSettingsFrame
extends SettingsSubpageFrame {
    private FlowLayoutComponent settingsPageContainer = new FlowLayoutComponent(104.0);
    private boolean closeSettingsAfterConnection = false;
    private static OnlineConnectionBackdropFrame backdropFrame;
    private final OnlineConnectionRetryPageComponent retryPage;
    private final OnlineAccountSettingsPageComponent accountSettingsPage = new OnlineAccountSettingsPageComponent();
    private final OnlineAccountConnectedPageComponent connectedAccountPage = new OnlineAccountConnectedPageComponent();
    private final OnlineAccountUnavailablePageComponent unavailableAccountPage;
    private boolean openingSettings;
    private final OnlineConnectionConnectingPageComponent connectingPage = new OnlineConnectionConnectingPageComponent();
    private final OnlineAccountLinkCodePageComponent accountLinkCodePage;
    public static OnlineConnectionSettingsFrame x4;
    private OnlineConnectionState lastConnectionState = null;

    public void handleAccountStateChange(OnlineAccountState accountState, OnlineConnectionState connectionState) {
        if (connectionState == OnlineConnectionState.OFFLINE) {
            this.showPageForConnectionState(connectionState);
        }
    }

    @Deprecated
    public void F(OnlineAccountState accountState, OnlineConnectionState connectionState) {
        this.handleAccountStateChange(accountState, connectionState);
    }

    public void showPageForConnectionState(OnlineConnectionState connectionState) {
        OnlineConnectionSettingsPageComponent page = null;
        if (connectionState == OnlineConnectionState.ONLINE) {
            page = this.accountSettingsPage;
            if (this.closeSettingsAfterConnection) {
                this.closeSettings();
            }
        }
        if (connectionState == OnlineConnectionState.OFFLINE) {
            page = OnlineConnectionManager.INSTANCE.getNextReconnectAt() == -1L
                    ? (OnlineConnectionManager.INSTANCE.getAccountState() == OnlineAccountState.REGISTERED
                    ? this.connectedAccountPage
                    : (OnlineConnectionManager.INSTANCE.getAccountState() == OnlineAccountState.UNREGISTERED
                    ? this.accountLinkCodePage : this.unavailableAccountPage))
                    : this.retryPage;
        }
        if (connectionState == OnlineConnectionState.CONNECTING) {
            page = OnlineConnectionManager.INSTANCE.getNextReconnectAt() == -1L
                    ? this.connectingPage : this.retryPage;
        }
        if (page != null) {
            page.initializePage();
            this.settingsPageContainer.removeMarkedChildren();
            this.settingsPageContainer.h(page, new Object[0]);
        }
    }

    @Deprecated
    public void x(OnlineConnectionState connectionState) {
        this.showPageForConnectionState(connectionState);
    }

    public static synchronized OnlineConnectionSettingsFrame getInstance() {
        if (x4 == null) {
            backdropFrame = new OnlineConnectionBackdropFrame();
            x4 = new OnlineConnectionSettingsFrame();
        }
        return x4;
    }

    public static void updateConnectionStateIfCreated(OnlineConnectionState connectionState) {
        OnlineConnectionSettingsFrame frame = x4;
        if (frame != null) {
            frame.showPageForConnectionState(connectionState);
        }
    }

    public static void updateAccountStateIfCreated(OnlineAccountState accountState,
                                                    OnlineConnectionState connectionState) {
        OnlineConnectionSettingsFrame frame = x4;
        if (frame != null) {
            frame.handleAccountStateChange(accountState, connectionState);
        }
    }

    @Override
    protected void T(double d, double d2) {
    }

    @Override
    public void H() {
        super.H();
        ClientSettings.INSTANCE.getActiveStack().bringToFront(backdropFrame);
        ClientSettings.INSTANCE.getActiveStack().bringToFront(this);
        if (this.getSettingsNavigationPopup() != null) {
            ClientSettings.INSTANCE.getActiveStack().insertFrameAfter(this, this.getSettingsNavigationPopup());
        }
        this.refreshLayoutAndChildren(true);
        this.getToolbarComponent().updateLayout();
    }

    public void openSettings(boolean closeWhenConnected) {
        this.closeSettingsAfterConnection = closeWhenConnected;
        this.openingSettings = true;
        ClientSettings.INSTANCE.getActiveStack().addFrame(backdropFrame);
        ClientSettings.INSTANCE.getActiveStack().addFrame(this);
        ClientSettings.INSTANCE.getActiveStack().bringToFront(backdropFrame);
        ClientSettings.INSTANCE.getActiveStack().bringToFront(this);
    }

    @Deprecated
    public void e(boolean closeWhenConnected) {
        this.openSettings(closeWhenConnected);
    }

    public OnlineConnectionSettingsFrame() {
        super("vape_online", "Vape Online", false, false);
        this.retryPage = new OnlineConnectionRetryPageComponent();
        this.accountLinkCodePage = new OnlineAccountLinkCodePageComponent();
        this.unavailableAccountPage = new OnlineAccountUnavailablePageComponent();
        try {
            this.o(104.0);
            this.Y(160.0);
            this.settingsPageContainer.setShowDisabledOverlay(false);
            ComponentLayout componentLayout = this.getComponentLayout();
            componentLayout.setNormalizeRowWidths(false);
            componentLayout.setLayoutChildrenVertically(false);
            componentLayout.setFitRowsToWidth(false);
            componentLayout.setEqualizeRowHeights(false);
            componentLayout.setScaleRowsToMatchWidestWidth(false);
            this.g(true);
            this.getToolbarComponent().setDefaultCloseActionVisible(true);
            this.getToolbarComponent().setToolbarWidth(104.0);
            this.getToolbarComponent().setDefaultIconScale(0.75f);
            this.getToolbarComponent().getCloseButton().addClickListener(this::closeSettings);
            GuiComponent[] guiComponentArray = ThemeComponentGroupFactory.k(J);
            this.n(guiComponentArray);
            this.getToolbarComponent().setUseExplicitWidth(true);
            this.getToolbarComponent().setComponentWidth(104.0);
            this.addGlobalMouseListener(new OnlineConnectionBackdropMouseListener(this));
            this.h(this.settingsPageContainer, new Object[0]);
            this.showPageForConnectionState(OnlineConnectionManager.INSTANCE.getConnectionState());
        }
        catch (Exception exception) {
            Vape.logThrowable(exception);
        }
    }

    public void closeSettings() {
        this.openingSettings = false;
        if (this.getSettingsNavigationPopup() != null) {
            this.toggleSettingsNavigation();
        }
        ClientSettings.INSTANCE.getActiveStack().removeFrame(backdropFrame);
        ClientSettings.INSTANCE.getActiveStack().removeFrame(this);
    }

    @Deprecated
    public void d$src$V$bbt7r8() {
        this.closeSettings();
    }
}

