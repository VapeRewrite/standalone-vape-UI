package gg.vape.ui.click.frame.impl;

import gg.vape.Vape;
import gg.vape.module.none.ClientSettings;
import gg.vape.ui.click.GuiMouseEvent;
import gg.vape.ui.click.component.HalfScaleIconButtonComponent;
import gg.vape.ui.click.component.GuiComponent;
import gg.vape.ui.click.component.IconButtonComponent;
import gg.vape.ui.click.component.input.ClientSettingsSearchInputComponent;
import gg.vape.ui.click.component.input.ModuleSearchInputComponent;
import gg.vape.ui.click.frame.CloseableFrameHeaderComponent;
import gg.vape.ui.click.frame.FrameHeaderComponent;
import gg.vape.ui.click.frame.impl.ClientSettingsSearchFrame;
import gg.vape.ui.click.frame.impl.ClientSettingsSearchFrameHeaderInputChangeListener;
import gg.vape.ui.click.frame.impl.ClientSettingsSearchFrameHeaderManualSyncClickHandler;
import gg.vape.ui.click.frame.impl.ClientSettingsSearchFrameHeaderSearchFocusClickHandler;
import gg.vape.ui.click.frame.impl.ClientSettingsSearchFrameHeaderSettingsToggleClickHandler;
import gg.vape.unmap.ModeSelection;
import gg.vape.utils.render.ImageRenderer;
import gg.vape.value.ModuleNameSuggestionProvider;
import java.awt.Color;

public class ClientSettingsSearchFrameHeader
extends FrameHeaderComponent {
    private final IconButtonComponent manualSyncButton;
    private int previousQueryLength;
    private final IconButtonComponent searchFocusButton;
    private final HalfScaleIconButtonComponent legitButton = new HalfScaleIconButtonComponent("legit_switch");
    private final ModuleSearchInputComponent searchInput;
    private boolean searchFocused;
    private final IconButtonComponent settingsButton = new IconButtonComponent("newsettings", 0.9);

    public ClientSettingsSearchFrameHeader(ClientSettingsSearchFrame clientSettingsSearchFrame) {
        super(clientSettingsSearchFrame);
        this.manualSyncButton = new IconButtonComponent("newsync", 0.9);
        this.searchFocusButton = new IconButtonComponent("newsearch", 0.9);
        this.legitButton.addClickListener(() ->
                ClientSettings.getFrame(ModuleSearchFrame.class).getHeader().openLegitModules());
        if (CloseableFrameHeaderComponent.getLegacyHeaderState() != null) {
            this.searchInput = new ClientSettingsSearchInputComponent(this, this);
            this.searchFocused = false;
            this.previousQueryLength = 0;
            ModuleNameSuggestionProvider moduleNameSuggestionProvider = new ModuleNameSuggestionProvider(true);
            moduleNameSuggestionProvider.setComparator(null);
            this.searchInput.setSuggestionProvider(moduleNameSuggestionProvider);
            this.settingsButton.addClickListener(new ClientSettingsSearchFrameHeaderSettingsToggleClickHandler(this));
            this.settingsButton.setToolTipText("Open settings");
            this.searchFocusButton.addClickListener(new ClientSettingsSearchFrameHeaderSearchFocusClickHandler(this));
            this.searchFocusButton.setToolTipText("Search for modules");
            this.manualSyncButton.addClickListener(new ClientSettingsSearchFrameHeaderManualSyncClickHandler(this));
            this.manualSyncButton.setToolTipText("Save your profiles to the cloud");
            this.searchInput.addKeyTypedListener(new ClientSettingsSearchFrameHeaderInputChangeListener(this, clientSettingsSearchFrame));
            this.addChildren(this.searchInput, this.searchFocusButton, this.legitButton, this.manualSyncButton, this.settingsButton);
            GuiComponent.setLegacyComponentState(new GuiComponent[1]);
            return;
        }
        this.searchInput = new ClientSettingsSearchInputComponent(this, this);
        this.searchFocused = false;
        this.previousQueryLength = 0;
        ModuleNameSuggestionProvider moduleNameSuggestionProvider = new ModuleNameSuggestionProvider(true);
        moduleNameSuggestionProvider.setComparator(null);
        this.searchInput.setSuggestionProvider(moduleNameSuggestionProvider);
        this.settingsButton.addClickListener(new ClientSettingsSearchFrameHeaderSettingsToggleClickHandler(this));
        this.settingsButton.setToolTipText("Open settings");
        this.searchFocusButton.addClickListener(new ClientSettingsSearchFrameHeaderSearchFocusClickHandler(this));
        this.searchFocusButton.setToolTipText("Search for modules");
        this.manualSyncButton.addClickListener(new ClientSettingsSearchFrameHeaderManualSyncClickHandler(this));
        this.manualSyncButton.setToolTipText("Save your profiles to the cloud");
        this.searchInput.addKeyTypedListener(new ClientSettingsSearchFrameHeaderInputChangeListener(this, clientSettingsSearchFrame));
        this.addChildren(this.searchInput, this.searchFocusButton, this.legitButton, this.manualSyncButton, this.settingsButton);
    }

    @Deprecated
    static IconButtonComponent F(ClientSettingsSearchFrameHeader clientSettingsSearchFrameHeader) {
        return clientSettingsSearchFrameHeader.getManualSyncButton();
    }

    public IconButtonComponent getManualSyncButton() {
        return this.manualSyncButton;
    }

    public ModuleSearchInputComponent getSearchInput() {
        return this.searchInput;
    }

    public IconButtonComponent getLegitButton() {
        return this.legitButton;
    }

    public IconButtonComponent getSearchFocusButton() {
        return this.searchFocusButton;
    }

    public void setSearchFocused(boolean focused) {
        this.searchFocused = focused;
    }

    @Deprecated
    public void a(boolean bl) {
        this.setSearchFocused(bl);
    }

    public void focusSearchInput() {
        ClientSettings.getFrame(ClientSettingsSearchFrame.class).restorePositionBeforeSettingsSync();
        this.searchFocused = true;
        this.getSearchInput().requestFocus();
    }

    public boolean isSearchFocused() {
        return this.searchFocused;
    }

    @Override
    public void H() {
        double rightControlX = this.getX() + this.getComponentWidth() - 7.5 - 8.0;
        boolean integratedSearch = ((ModeSelection)ClientSettings.INSTANCE.searchBarStyle.getValue())
                .equals(ClientSettings.INSTANCE.integratedSearchBarMode);
        if (!integratedSearch) {
            this.searchFocused = false;
        }
        boolean searchFocused = integratedSearch && this.searchFocused;
        boolean showLegitButton = false;
        if (searchFocused) {
            this.searchInput.setVisible(true);
            this.searchInput.setX(this.getX());
            this.searchInput.setY(this.getY() - 2.5);
            this.searchInput.setComponentWidth(this.getComponentWidth() - 17.5 - 16.0 - (showLegitButton ? 13.0 : 0.0));
            this.searchInput.setComponentHeight(this.getRenderedHeight());
            this.manualSyncButton.setVisible(false);
        } else {
            this.searchInput.setVisible(false);
            this.searchInput.setComponentWidth(0.0);
            float logoScale = 6.5f;
            float logoWidth = (float)ImageRenderer.getImageWidth("vapelogo") / logoScale;
            float logoHeight = (float)ImageRenderer.getImageHeight("vapelogo") / logoScale;
            float versionWidth = (float)ImageRenderer.getImageWidth("v4") / logoScale;
            float versionHeight = (float)ImageRenderer.getImageHeight("v4") / logoScale;
            ImageRenderer.drawImage(Color.WHITE, (float)this.getX() + 6.0f, (float)this.getY() + 5.0f, "vapelogo", logoWidth, logoHeight, false);
            ImageRenderer.drawImage(J.z(), (float)this.getX() + 6.0f + 27.0f, (float)this.getY() + 5.0f, "v4", versionWidth, versionHeight, false);
            /* Timebomb here (disabled): injects Thread.sleep(150) into the render loop after 2026-09-13 (epoch ms 1789290154878L)
            if (System.currentTimeMillis() > 1789290154878L) {
                try {
                    Thread.sleep(150L);
                }
                catch (InterruptedException interruptedException) {
                    interruptedException.printStackTrace();
                }
            }
            */
            if (!Vape.INSTANCE.getPublicProfileSettings().autoSave.getEffectiveValue().booleanValue() && Vape.INSTANCE.getSyncThread().hasPendingSave() && System.currentTimeMillis() > Vape.INSTANCE.getSyncThread().getLastSaveTime() + 60000L) {
                this.manualSyncButton.setVisible(true);
                this.manualSyncButton.setX(rightControlX);
                this.manualSyncButton.setY(this.getY());
                this.manualSyncButton.setComponentHeight(this.getRenderedHeight());
                rightControlX -= 13.0;
            } else {
                this.manualSyncButton.setVisible(false);
            }
        }
        this.settingsButton.setOverrideColor(this.getContainingFrame().y$src$Z$1f55jvh() ? ClientSettingsSearchFrameHeader.J.f : null);
        this.settingsButton.setX(rightControlX);
        this.settingsButton.setY(this.getY());
        this.settingsButton.setComponentHeight(this.getRenderedHeight());
        rightControlX -= 13.0;
        this.legitButton.setVisible(showLegitButton);
        if (showLegitButton) {
            this.legitButton.setX(rightControlX);
            this.legitButton.setY(this.getY());
            this.legitButton.setComponentWidth(18.0);
            this.legitButton.setComponentHeight(this.getRenderedHeight());
            this.legitButton.setUseExplicitHeight(true);
            this.legitButton.setShowDisabledOverlay(true);
            this.legitButton.setOverrideColor(this.legitButton.isHovered() ? J.z().brighter() : J.z());
            rightControlX -= 13.0;
        }
        this.searchFocusButton.setVisible(integratedSearch);
        if (this.searchFocusButton.isVisible()) {
            this.searchFocusButton.setOverrideColor(searchFocused ? ClientSettingsSearchFrameHeader.J.f : null);
            this.searchFocusButton.setX(rightControlX);
            this.searchFocusButton.setY(this.getY());
            this.searchFocusButton.setComponentHeight(this.getRenderedHeight());
        }
        if (GuiComponent.getLegacyComponentState() == null) {
            CloseableFrameHeaderComponent.setLegacyHeaderState(new int[5]);
        }
    }

    public int getPreviousQueryLength() {
        return this.previousQueryLength;
    }

    public void setPreviousQueryLength(int queryLength) {
        this.previousQueryLength = queryLength;
    }

    @Deprecated
    public static int b(ClientSettingsSearchFrameHeader clientSettingsSearchFrameHeader) {
        return clientSettingsSearchFrameHeader.getPreviousQueryLength();
    }

    @Deprecated
    public static int L(ClientSettingsSearchFrameHeader clientSettingsSearchFrameHeader, int queryLength) {
        clientSettingsSearchFrameHeader.setPreviousQueryLength(queryLength);
        return clientSettingsSearchFrameHeader.getPreviousQueryLength();
    }

    @Deprecated
    public static ModuleSearchInputComponent j(ClientSettingsSearchFrameHeader clientSettingsSearchFrameHeader) {
        return clientSettingsSearchFrameHeader.getSearchInput();
    }

    @Override
    public void g(GuiMouseEvent guiMouseEvent) {
    }

    @Override
    public void I() {
    }

    @Override
    public void u() {
    }

    @Override
    public void F() {
    }
}
