package gg.vape.ui.click.frame.impl.quickactions;

import func.skidline.RectData;
import gg.vape.friend.ui.OnlineActivitySettingsFrame;
import gg.vape.friend.ui.OnlineCombatStatsSettingsFrame;
import gg.vape.friend.ui.OnlinePlayerPreviewSettingsFrame;
import gg.vape.friend.ui.OnlineRadarSettingsFrame;
import gg.vape.module.none.ClientSettings;
import gg.vape.module.none.TextGuiSettingsFrame;
import gg.vape.ui.click.GuiMouseEvent;
import gg.vape.ui.click.animation.DoubleAnimation;
import gg.vape.ui.click.component.ColorDividerComponent;
import gg.vape.ui.click.frame.Frame;
import gg.vape.ui.click.frame.impl.ClientSettingsSearchFrame;
import gg.vape.ui.click.frame.impl.profile.PublicProfilesFrameHeaderActionComponent;
import gg.vape.ui.click.frame.impl.quickactions.QuickActionRowComponent;
import gg.vape.ui.click.frame.impl.quickactions.QuickActionsHeaderCloseCallback;
import gg.vape.ui.click.frame.impl.target.TargetInfoSettingsFrame;
import gg.vape.utils.render.GuiRenderPrimitives;
import java.awt.Color;

public class QuickActionsFrame
extends Frame {
    private DoubleAnimation slideAnimation;
    private QuickActionRowComponent partyOverlayAction;
    private int transitionState;
    private QuickActionRowComponent rearviewAction;
    private DoubleAnimation backdropOpacityAnimation = new DoubleAnimation(0.15, 0.0, 100.0);
    private QuickActionRowComponent textGuiAction;
    private QuickActionRowComponent duelInfoAction;
    private QuickActionRowComponent targetInfoAction;
    private QuickActionRowComponent radarAction;

    public QuickActionRowComponent getTextGuiAction() {
        return this.textGuiAction;
    }

    @Deprecated
    public QuickActionRowComponent m$src$Lgg_vape_ui_click_frame_impl_quickactions_QuickA$1kmfigl() {
        return this.getTextGuiAction();
    }

    public QuickActionRowComponent getDuelInfoAction() {
        return this.duelInfoAction;
    }

    @Deprecated
    public QuickActionRowComponent Y$src$Lgg_vape_ui_click_frame_impl_quickactions_QuickA$p4ezt5() {
        return this.getDuelInfoAction();
    }

    public QuickActionRowComponent getRearviewAction() {
        return this.rearviewAction;
    }

    @Deprecated
    public QuickActionRowComponent N$src$Lgg_vape_ui_click_frame_impl_quickactions_QuickA$1smecqc() {
        return this.getRearviewAction();
    }

    public QuickActionRowComponent getTargetInfoAction() {
        return this.targetInfoAction;
    }

    public QuickActionRowComponent getPartyOverlayAction() {
        return this.partyOverlayAction;
    }

    public QuickActionRowComponent getRadarAction() {
        return this.radarAction;
    }

    @Deprecated
    public QuickActionRowComponent E$src$Lgg_vape_ui_click_frame_impl_quickactions_QuickA$1snij4t() {
        return this.getRadarAction();
    }

    public int getTransitionState() {
        return this.transitionState;
    }

    public void setTransitionState(int transitionState) {
        this.transitionState = transitionState;
    }

    @Deprecated
    public int Q$src$I$1o5zb27() {
        return this.getTransitionState();
    }

    @Deprecated
    public void w(int transitionState) {
        this.setTransitionState(transitionState);
    }

    public QuickActionsFrame() {
        this.slideAnimation = new DoubleAnimation(0.15, 0.0, 1.0);
        this.textGuiAction = new QuickActionRowComponent("Text GUI", "newtextgui", 0.9, 6);
        this.rearviewAction = new QuickActionRowComponent("Rearview", "newrearview", 0.9, 7);
        this.duelInfoAction = new QuickActionRowComponent("Duel Info", "newduelinfo", 0.9, 7);
        this.targetInfoAction = new QuickActionRowComponent("Target Info", "newtargetinfo", 0.9, 7);
        this.partyOverlayAction = new QuickActionRowComponent("Party Overlay", "party@2x", 0.9, 7);
        this.radarAction = new QuickActionRowComponent("Radar", "newradar", 0.9, 7);
        this.movable = false;
        this.D(false);
        this.setDisabledOverlayColor(QuickActionsFrame.J.i);
        this.getComponentLayout().setLayoutChildrenVertically(false);
        this.getComponentLayout().setDefaultConstraints("wrap");
        PublicProfilesFrameHeaderActionComponent publicProfilesFrameHeaderActionComponent = new PublicProfilesFrameHeaderActionComponent(this, "newoverlays", "Overlays", 0.7);
        publicProfilesFrameHeaderActionComponent.O$src$Lgg_vape_ui_click_component_SquareIconButtonComp$z3cp96().clearClickListeners();
        publicProfilesFrameHeaderActionComponent.O$src$Lgg_vape_ui_click_component_SquareIconButtonComp$z3cp96().addClickListener(new QuickActionsHeaderCloseCallback(this));
        this.textGuiAction.setTargetFrameClass(TextGuiSettingsFrame.class);
        this.rearviewAction.setTargetFrameClass(OnlinePlayerPreviewSettingsFrame.class);
        this.duelInfoAction.setTargetFrameClass(OnlineCombatStatsSettingsFrame.class);
        this.targetInfoAction.setTargetFrameClass(TargetInfoSettingsFrame.class);
        this.partyOverlayAction.setTargetFrameClass(OnlineActivitySettingsFrame.class);
        this.radarAction.setTargetFrameClass(OnlineRadarSettingsFrame.class);
        this.Y(publicProfilesFrameHeaderActionComponent);
        this.h(new ColorDividerComponent(QuickActionsFrame.J.l), new Object[0]);
        this.addChildren(this.textGuiAction, this.rearviewAction, this.duelInfoAction, this.targetInfoAction, this.partyOverlayAction, this.radarAction);
        this.setVisible(false);
        this.L(false, false);
    }

    @Override
    public void g(GuiMouseEvent guiMouseEvent) {
        if (!this.isHovered()) {
            this.transitionState = 3;
        }
    }

    @Override
    public void M() {
    }

    @Override
    public void v() {
    }

    @Override
    public String getName() {
        return "Overlays";
    }

    @Deprecated
    public static int Y(QuickActionsFrame quickActionsFrame, int transitionState) {
        quickActionsFrame.setTransitionState(transitionState);
        return quickActionsFrame.getTransitionState();
    }

    @Override
    public void Y() {
        ClientSettingsSearchFrame clientSettingsSearchFrame = ClientSettings.getFrame(ClientSettingsSearchFrame.class);
        if (clientSettingsSearchFrame == null) {
            return;
        }
        if (this.transitionState == 1) {
            this.transitionState = 2;
            this.backdropOpacityAnimation.J();
            this.slideAnimation.J();
        }
        if (this.transitionState == 3) {
            this.transitionState = 4;
            this.backdropOpacityAnimation.J();
            this.slideAnimation.J();
        }
        if (this.transitionState == 4 && this.backdropOpacityAnimation.getInterpolatedValue().doubleValue() == this.backdropOpacityAnimation.getStartValue()) {
            this.transitionState = 0;
            this.setVisible(false);
            return;
        }
        if (this.slideAnimation.getInterpolatedValue().doubleValue() != this.slideAnimation.getEndValue()) {
            this.D(true);
            this.h(new RectData(clientSettingsSearchFrame.G$src$D$1b2f02a(), clientSettingsSearchFrame.n(), clientSettingsSearchFrame.A(), clientSettingsSearchFrame.L()));
            this.K(clientSettingsSearchFrame.G$src$D$1b2f02a());
            this.S(clientSettingsSearchFrame.n() + clientSettingsSearchFrame.L() - 2.0 - this.L() * this.slideAnimation.getInterpolatedValue());
            this.refreshLayoutAfterChildrenChange();
        }
        if (this.G$src$D$1b2f02a() != clientSettingsSearchFrame.G$src$D$1b2f02a() || this.n() != clientSettingsSearchFrame.n()) {
            this.M(clientSettingsSearchFrame.G$src$D$1b2f02a(), clientSettingsSearchFrame.n() + clientSettingsSearchFrame.L() - 2.0 - this.L() * this.slideAnimation.getInterpolatedValue());
        }
        this.S(clientSettingsSearchFrame.n() + clientSettingsSearchFrame.L() - 2.0 - this.L() * this.slideAnimation.getInterpolatedValue());
        GuiRenderPrimitives.d(clientSettingsSearchFrame.G$src$D$1b2f02a(), clientSettingsSearchFrame.n(), clientSettingsSearchFrame.A(), clientSettingsSearchFrame.L(), new Color(0, 0, 0, this.backdropOpacityAnimation.getInterpolatedValue().intValue()));
    }

}

