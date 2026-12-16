package gg.vape.ui.click.frame.impl;

import gg.vape.account.MinecraftSessionWrapper;
import gg.vape.ui.click.component.FlowLayoutComponent;
import gg.vape.ui.click.component.SimpleTextLabelComponent;
import gg.vape.ui.click.component.SpacerComponent;
import gg.vape.ui.click.component.TextInputComponentBase;
import gg.vape.ui.click.component.gui.TextButton;
import gg.vape.ui.click.frame.Frame;
import gg.vape.ui.click.frame.FrameComponent;
import gg.vape.ui.click.frame.impl.SessionSpoofApplyButtonComponent;
import gg.vape.ui.click.frame.impl.SessionSpoofApplyClickHandler;
import gg.vape.ui.click.frame.impl.SessionSpoofUsernameInputComponent;
import gg.vape.utils.render.GuiRenderPrimitives;
import gg.vape.wrapper.impl.Minecraft;
import java.awt.Color;

public class SessionSpoofFrame
extends Frame {
    private MinecraftSessionWrapper activeSession;
    private String pendingUsername;
    private TextButton applyButton;
    private TextInputComponentBase usernameInput;
    private FrameComponent contentPanel = new FlowLayoutComponent(150.0);

    static TextButton getApplyButton(SessionSpoofFrame sessionSpoofFrame) {
        return sessionSpoofFrame.applyButton;
    }

    @Deprecated
    static TextButton i(SessionSpoofFrame sessionSpoofFrame) {
        return sessionSpoofFrame.applyButton;
    }

    private void applyOfflineSession() {
        this.pendingUsername = this.usernameInput.getText();
        if (this.activeSession == null) {
            this.activeSession = Minecraft.Q$src$Lgg_vape_account_MinecraftSessionWrapper_$1ftnn3u();
        }
        this.applyButton.setLabelText("Offline as " + this.pendingUsername + "\nReset (" + this.activeSession.getUsername() + ")");
        MinecraftSessionWrapper minecraftSessionWrapper = MinecraftSessionWrapper.createLegacy(this.pendingUsername, "00000000-0000-0000-0000-000000000000", "", "mojang");
        Minecraft.w(minecraftSessionWrapper);
    }

    public void resetSession() {
        if (this.activeSession != null) {
            Minecraft.w(this.activeSession);
            this.activeSession = null;
        }
    }

    @Deprecated
    public static void M(SessionSpoofFrame sessionSpoofFrame) {
        sessionSpoofFrame.resetSession();
    }

    public SessionSpoofFrame() {
        this.usernameInput = new SessionSpoofUsernameInputComponent(this, "Username");
        this.applyButton = new SessionSpoofApplyButtonComponent(this, "Reset", 0.9, SessionSpoofFrame.J.m, SessionSpoofFrame.J.l);
        this.o(150.0);
        this.Y(56.0);
        this.getComponentLayout().setLayoutChildrenVertically(false);
        this.getComponentLayout().t(false);
        this.getComponentLayout().I(false);
        this.getComponentLayout().U(false);
        this.Y(false);
        this.setVisible(true);
        this.L(false, true);
        this.g(true);
        this.usernameInput.getActionButton().setIconResource("newnext");
        this.applyButton.addClickListener(new SessionSpoofApplyClickHandler(this));
        this.contentPanel.addChildren(new SimpleTextLabelComponent("Offline account login"), this.usernameInput, new SpacerComponent(5.0, 10.0), this.applyButton);
        this.addChildWithLayout(this.contentPanel, new Object[0]);
    }

    @Override
    public String getName() {
        return "alts";
    }

    public static MinecraftSessionWrapper getActiveSession(SessionSpoofFrame frame) {
        return frame.activeSession;
    }

    @Deprecated
    public static MinecraftSessionWrapper t(SessionSpoofFrame sessionSpoofFrame) {
        return getActiveSession(sessionSpoofFrame);
    }

    @Override
    public void v() {
    }

    @Override
    public void Y() {
        GuiRenderPrimitives.y(0.0f, 0.0f, Minecraft.J(), Minecraft.h(), new Color(0, 0, 0, 255));
    }


    @Deprecated
    static void W(SessionSpoofFrame sessionSpoofFrame) {
        sessionSpoofFrame.applyOfflineSession();
    }

    static void applyOfflineSession(SessionSpoofFrame sessionSpoofFrame) {
        sessionSpoofFrame.applyOfflineSession();
    }
}
