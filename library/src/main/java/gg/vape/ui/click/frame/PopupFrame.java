package gg.vape.ui.click.frame;

import gg.vape.module.none.ClientSettings;
import gg.vape.ui.click.component.GuiComponent;
import gg.vape.ui.click.frame.CollapsibleFrame;
import gg.vape.ui.click.frame.Frame;
import org.jetbrains.annotations.Nullable;

public class PopupFrame
extends Frame {
    private boolean popupStateEnabled;
    private static int[] legacyPopupState;
    private Frame sourceFrame;
    private Frame rootFrame;
    private GuiComponent anchorComponent;
    private GuiComponent popupContentComponent;

    public static void setLegacyPopupState(int[] state) {
        legacyPopupState = state;
    }

    @Deprecated
    public static void W(int[] state) {
        PopupFrame.setLegacyPopupState(state);
    }

    public GuiComponent getAnchorComponent() {
        return this.anchorComponent;
    }

    @Deprecated
    public GuiComponent V$src$Lgg_vape_ui_click_component_GuiComponent_$jpbobc() {
        return this.getAnchorComponent();
    }

    @Override
    public void refreshPopupState() {
        this.refreshLayoutAfterChildrenChange();
        ClientSettings.INSTANCE.replaceFrame(this.sourceFrame, this);
        boolean bl = false;
        if (this.sourceFrame instanceof CollapsibleFrame) {
            bl = ((CollapsibleFrame)((Object)this.sourceFrame)).isCollapseStateActive();
        }
        this.setVisible(this.sourceFrame.isVisible() && !bl && this.anchorComponent.isVisible());
    }

    @Override
    @Deprecated
    public void A$src$V$4ceaf0() {
        this.refreshPopupState();
    }

    @Override
    public void setVisible(boolean bl) {
        super.setVisible(bl);
    }

    @Nullable
    public <T extends GuiComponent> T k(Class<T> clazz) {
        return this.getPopupContent(clazz);
    }

    @Nullable
    public <T extends GuiComponent> T getPopupContent(Class<T> componentType) {
        return componentType.isInstance(this.popupContentComponent) ? componentType.cast(this.popupContentComponent) : null;
    }

    @Override
    public String getName() {
        return null;
    }

    public PopupFrame(GuiComponent guiComponent, GuiComponent guiComponent2) {
        this.anchorComponent = guiComponent;
        this.rootFrame = this.sourceFrame = guiComponent.getContainingFrame();
        while (this.rootFrame instanceof PopupFrame) {
            this.rootFrame = ((PopupFrame)this.rootFrame).getSourceFrame();
        }
        this.popupContentComponent = guiComponent2;
        this.h(guiComponent2, new Object[0]);
        this.K(guiComponent.G$src$D$1b2f02a());
        this.S(guiComponent.n());
        this.refreshLayoutAfterChildrenChange();
    }

    public boolean isPopupStateEnabled() {
        return this.popupStateEnabled;
    }

    @Deprecated
    public boolean c$src$Z$1kex42k() {
        return this.isPopupStateEnabled();
    }

    static {
        if (PopupFrame.getLegacyPopupState() == null) {
            PopupFrame.setLegacyPopupState(new int[1]);
        }
    }

    public Frame getRootFrame() {
        return this.rootFrame;
    }

    @Deprecated
    public Frame X$src$Lgg_vape_ui_click_frame_Frame_$1aw5qf9() {
        return this.getRootFrame();
    }

    public void setPopupStateEnabled(boolean enabled) {
        this.popupStateEnabled = enabled;
    }

    @Deprecated
    public void t(boolean enabled) {
        this.setPopupStateEnabled(enabled);
    }

    @Override
    public void c() {
        super.c();
    }

    @Override
    public void v() {
    }

    @Override
    public void Y() {
    }

    public Frame getSourceFrame() {
        return this.sourceFrame;
    }

    @Deprecated
    public Frame Q$src$Lgg_vape_ui_click_frame_Frame_$1y8ivjg() {
        return this.getSourceFrame();
    }

    public GuiComponent getPopupContentComponent() {
        return this.popupContentComponent;
    }

    @Deprecated
    public GuiComponent D$src$Lgg_vape_ui_click_component_GuiComponent_$srx612() {
        return this.getPopupContentComponent();
    }

    @Override
    public void renderFrameBackground(boolean useViewportHeight) {
    }

    @Override
    public void onDisable() {
    }

    public static int[] getLegacyPopupState() {
        return legacyPopupState;
    }

    @Deprecated
    public static int[] V$src$AI$11y84sf() {
        return PopupFrame.getLegacyPopupState();
    }
}

