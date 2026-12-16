package gg.vape.ui.click.frame.impl.profile;

import gg.vape.Vape;
import gg.vape.config.Profile;
import gg.vape.module.none.ClientSettings;
import gg.vape.ui.click.GuiMouseEvent;
import gg.vape.ui.click.component.FlowLayoutComponent;
import gg.vape.ui.click.component.GuiComponent;
import gg.vape.ui.click.component.IconButtonComponent;
import gg.vape.ui.click.component.PanelComponent;
import gg.vape.ui.click.component.SpacerComponent;
import gg.vape.ui.click.component.gui.TextLabel;
import gg.vape.ui.click.component.value.BooleanToggleComponent;
import gg.vape.ui.click.frame.PopupFrame;
import gg.vape.ui.click.frame.SettingsSubpageFrame;
import gg.vape.ui.click.frame.impl.profile.ProfileCreatePanelComponent;
import gg.vape.ui.click.frame.impl.profile.ProfileListEntryComponent;
import gg.vape.ui.click.frame.impl.profile.ProfilesSettingsFrameState;
import gg.vape.ui.click.frame.impl.profile.ProfilesShowActiveRowsClickHandler;
import gg.vape.ui.click.frame.impl.profile.ProfilesShowAllRowsClickHandler;
import gg.vape.ui.font.SmoothFontRenderer;

public class ProfilesSettingsFrame
extends SettingsSubpageFrame {
    private final TextLabel doneButton;
    private boolean showingAllProfiles;
    private PopupFrame activePopup;
    private final PanelComponent profileList;
    private ProfileListEntryComponent forwardedEntry;
    private final ProfileCreatePanelComponent createPanel;
    private final FlowLayoutComponent contentLayout;
    private BooleanToggleComponent autoEnableModulesToggle;
    private final IconButtonComponent editHiddenProfilesButton = new IconButtonComponent("newedit", 0.7);

    public void closePopupAndDiscardDraft() {
        if (this.activePopup != null) {
            this.getToolbarComponent().restoreDefaultNavigation();
            ClientSettings.removePopup(this.activePopup);
            this.activePopup = null;
        }
        if (this.createPanel.getPendingProfile() != null) {
            Vape.INSTANCE.getProfilesManager().setActiveProfile(this.createPanel.getPendingProfile());
            this.createPanel.setPendingProfile(null);
        }
    }

    public void setForwardedEntry(ProfileListEntryComponent entry) {
        this.forwardedEntry = entry;
    }

    public void removeProfile(Profile profile) {
        ProfileListEntryComponent matchingEntry = null;
        for (GuiComponent component : this.profileList.getChildren()) {
            if (component instanceof ProfileListEntryComponent) {
                ProfileListEntryComponent entry = (ProfileListEntryComponent)component;
                if (entry.getProfile().equals(profile)) {
                    matchingEntry = entry;
                }
            }
        }
        if (matchingEntry == null) {
            return;
        }
        this.profileList.removeChild(matchingEntry);
        this.profileList.refreshLayoutAfterChildrenChange();
        this.contentLayout.refreshLayoutAfterChildrenChange();
    }

    @Override
    public void toggleCollapseState() {
        super.toggleCollapseState();
        if (this.activePopup != null) {
            ClientSettings.removePopup(this.activePopup);
            this.activePopup = null;
        }
    }

    @Override
    @Deprecated
    public void w() {
        this.toggleCollapseState();
    }

    public FlowLayoutComponent getContentLayout() {
        return this.contentLayout;
    }

    public IconButtonComponent getEditHiddenProfilesButton() {
        return this.editHiddenProfilesButton;
    }

    public PopupFrame getActivePopup() {
        return this.activePopup;
    }

    public ProfileListEntryComponent getForwardedEntry() {
        return this.forwardedEntry;
    }

    public void addProfile(Profile profile) {
        this.profileList.addChildren(new ProfileListEntryComponent(this, profile));
        this.profileList.refreshLayoutAfterChildrenChange();
        this.contentLayout.refreshLayoutAfterChildrenChange();
    }

    @Override
    public void J() {
        if (this.forwardedEntry != null) {
            if (this.forwardedEntry.isHovered()) {
                this.forwardedEntry.J();
            }
            return;
        }
        super.J();
    }


    @Override
    public void c() {
        int hiddenProfileCount = 0;
        for (Profile profile : Vape.INSTANCE.getProfilesManager().getProfiles()) {
            if (!profile.isVisible()) {
                ++hiddenProfileCount;
            }
        }
        if (!this.showingAllProfiles) {
            if (hiddenProfileCount > 0) {
                this.editHiddenProfilesButton.setIconResource("newhide");
            } else {
                this.editHiddenProfilesButton.setIconResource("newedit");
            }
            this.editHiddenProfilesButton.setVisible(this.isHovered());
        }
        for (int i = 0; i < 5; ++i) {
            this.getToolbarComponent().updateLayout();
        }
        this.profileList.o(110.0);
        super.c();
        if (!this.showingAllProfiles && !this.getToolbarComponent().isShowingBackNavigation() && hiddenProfileCount > 0 && this.isHovered()) {
            SmoothFontRenderer font = this.getFontRenderer(0.9);
            String countText = Integer.toString(hiddenProfileCount);
            double textHeight = font.d(countText);
            double textWidth = font.N(countText);
            font.d(countText, this.G$src$D$1b2f02a() + this.A() - 40.0 - textWidth, this.n() + this.getToolbarComponent().getRenderedHeight() / 2.0 - textHeight / 2.0, ProfilesSettingsFrame.J.Z);
        }
    }

    public void setShowingAllProfiles(boolean showingAllProfiles) {
        this.showingAllProfiles = showingAllProfiles;
    }

    public void showAllProfileRows() {
        this.showingAllProfiles = true;
        for (GuiComponent component : this.getChildren()) {
            if (component instanceof ProfileListEntryComponent) {
                component.setVisible(true);
            }
        }
    }

    public void showActiveProfileRows() {
        this.showingAllProfiles = false;
        for (GuiComponent component : this.getChildren()) {
            if (component instanceof ProfileListEntryComponent
                && !((ProfileListEntryComponent)component).getProfile().isVisible()) {
                component.setVisible(false);
            }
        }
    }

    public void setActivePopup(PopupFrame popup) {
        this.activePopup = popup;
    }

    public static void refreshProfileList() {
        ProfilesSettingsFrame frame = ClientSettings.getFrame(ProfilesSettingsFrame.class);
        frame.profileList.removeMarkedChildren();
        for (Profile profile : Vape.INSTANCE.getProfilesManager().getProfiles()) {
            frame.addProfile(profile);
        }
        frame.contentLayout.refreshLayoutAfterChildrenChange();
    }

    @Override
    public void u() {
        super.u();
        this.profileList.o(110.0);
        if (this.activePopup != null) {
            this.activePopup.refreshLayoutAfterChildrenChange();
        }
    }

    public BooleanToggleComponent getAutoEnableModulesToggle() {
        return this.autoEnableModulesToggle;
    }

    public ProfilesSettingsFrame() {
        super("newprofiles", "Profiles");
        this.doneButton = new TextLabel("Done", 0.8);
        this.setVisible(false);
        this.o(103.0);
        this.N(false);
        this.D(true);
        this.getToolbarComponent().setDefaultIconScale(0.5f);
        for (GuiComponent guiComponent : ProfilesSettingsFrameState.F(false)) {
            BooleanToggleComponent booleanToggleComponent;
            this.n(guiComponent);
            if (!(guiComponent instanceof BooleanToggleComponent) || !(booleanToggleComponent = (BooleanToggleComponent)guiComponent).getBoundValue().equals(Vape.INSTANCE.getPublicProfileSettings().autoLoadModuleStates)) continue;
            this.autoEnableModulesToggle = booleanToggleComponent;
        }
        this.contentLayout = new FlowLayoutComponent(this.A());
        this.contentLayout.h(new SpacerComponent(1.0, 5.0), new Object[0]);
        this.createPanel = new ProfileCreatePanelComponent(this);
        this.contentLayout.addChildren(this.createPanel);
        this.profileList = new PanelComponent(100.0, 125.0);
        this.contentLayout.addChildren(this.profileList);
        this.contentLayout.getComponentLayout().setDefaultConstraints("wrap");
        this.profileList.t(125.0);
        this.profileList.o(110.0);
        this.profileList.getComponentLayout().setDefaultConstraints("wrap");
        this.addChildren(this.contentLayout);
        this.doneButton.setVisible(false);
        this.doneButton.setExplicitWidth(20.0);
        this.doneButton.setExplicitHeight(14.0);
        this.editHiddenProfilesButton.setToolTipText("Edit hidden profiles");
        this.editHiddenProfilesButton.addClickListener(new ProfilesShowAllRowsClickHandler(this));
        this.doneButton.addClickListener(new ProfilesShowActiveRowsClickHandler(this));
        this.getToolbarComponent().addAction(this.editHiddenProfilesButton);
        this.getToolbarComponent().addAction(this.doneButton);
    }

    public ProfileCreatePanelComponent getCreatePanel() {
        return this.createPanel;
    }

    @Override
    public void dispatchMouseEvent(GuiMouseEvent guiMouseEvent) {
        if (this.forwardedEntry != null) {
            this.forwardedEntry.dispatchMouseEvent(guiMouseEvent);
            return;
        }
        super.dispatchMouseEvent(guiMouseEvent);
    }

    @Override
    public void handleSettingsBackNavigation() {
        super.handleSettingsBackNavigation();
        this.closePopupAndDiscardDraft();
    }

    @Override
    @Deprecated
    public void K$src$V$qg5iru() {
        this.handleSettingsBackNavigation();
    }

    public PanelComponent getProfileList() {
        return this.profileList;
    }

    @Override
    public String getName() {
        return "Profiles";
    }

    public TextLabel getDoneButton() {
        return this.doneButton;
    }

    public boolean isShowingAllProfiles() {
        return this.showingAllProfiles;
    }
}
