package gg.vape.ui.click.frame.impl;

import gg.vape.Vape;
import gg.vape.config.PublicProfileSettings;
import gg.vape.module.none.ClientSettings;
import gg.vape.ui.click.component.ColorDividerComponent;
import gg.vape.ui.click.component.GuiComponent;
import gg.vape.ui.click.component.SpacerComponent;
import gg.vape.ui.click.component.value.ClientSettingsColorValueEditorComponent;
import gg.vape.ui.click.frame.Frame;
import gg.vape.ui.click.frame.PopupFrame;
import gg.vape.ui.click.frame.impl.ClientSettingsActionButtonRowComponent;
import gg.vape.ui.click.frame.impl.ClientSettingsComponentFactory;
import gg.vape.ui.click.frame.impl.ClientSettingsFrameActionClickHandler;
import gg.vape.ui.click.frame.impl.ClientSettingsFrameOpenSearchAndCloseSettingsClickHandler;
import gg.vape.ui.click.frame.impl.ClientSettingsFrameOpenSearchClickHandler;
import gg.vape.ui.click.frame.impl.ClientSettingsFrameResetGuiLayoutClickHandler;
import gg.vape.ui.click.frame.impl.ClientSettingsFrameSectionLabelComponent;
import gg.vape.ui.click.frame.impl.ClientSettingsFrameSectionOpenClickHandler;
import gg.vape.ui.click.frame.impl.ClientSettingsFrameSortGuiClickHandler;
import gg.vape.ui.click.frame.impl.ClientSettingsSearchFrame;
import gg.vape.ui.click.frame.impl.ClientSettingsSectionFrame;
import gg.vape.ui.click.frame.impl.SettingsFrameHeaderComponent;
import gg.vape.ui.click.frame.impl.ThemeComponentGroupKey;
import gg.vape.ui.click.frame.impl.hud.HudModuleConfigFrameBase;
import gg.vape.ui.font.SmoothFontRenderer;
import gg.vape.utils.render.GuiRenderPrimitives;
import gg.vape.wrapper.impl.Minecraft;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ClientSettingsFrame
extends Frame {
    private final gg.vape.config.ClientSettings clientSettings;
    private ClientSettingsColorValueEditorComponent colorValueEditor;
    private final HashMap<String, GuiComponent[]> sectionComponents;
    private final ClientSettings clientSettingsModule = ClientSettings.INSTANCE;
    private final PublicProfileSettings publicProfileSettings;

    @Override
    public void u() {
        ClientSettingsSearchFrame clientSettingsSearchFrame = ClientSettings.getFrame(ClientSettingsSearchFrame.class);
        ClientSettingsSectionFrame clientSettingsSectionFrame = ClientSettings.getFrame(ClientSettingsSectionFrame.class);
        if (clientSettingsSectionFrame.isVisible() || clientSettingsSearchFrame.isVisible()) {
            if (this.isVisible() && clientSettingsSectionFrame.isVisible()) {
                this.t(false, false);
            }
            if (clientSettingsSectionFrame.isVisible()) {
                this.M(clientSettingsSectionFrame.G$src$D$1b2f02a(), clientSettingsSectionFrame.n());
            } else if (clientSettingsSearchFrame.isVisible() && this.G$src$D$1b2f02a() != clientSettingsSearchFrame.G$src$D$1b2f02a() && this.n() != clientSettingsSearchFrame.n()) {
                this.M(clientSettingsSearchFrame.G$src$D$1b2f02a(), clientSettingsSearchFrame.n());
            }
        } else if (!this.isVisible()) {
            this.t(true, false);
        }
    }

    private void toggleFrameVisibility(Frame frame) {
        if (frame == null) {
            return;
        }
        frame.t(!frame.isVisible(), false);
        if (frame.isVisible()) {
            frame.U();
        }
        frame.K(this.G$src$D$1b2f02a());
        frame.S(this.n());
        frame.refreshLayoutAfterChildrenChange();
    }

    private void addSettingsSection(String sectionName, GuiComponent ... components) {
        this.sectionComponents.put(sectionName, components);
        this.h(new ClientSettingsFrameSectionLabelComponent(sectionName).addClickListener(new ClientSettingsFrameSectionOpenClickHandler(this, sectionName)), new Object[0]);
    }

    private static int compareFramesByHeight(Frame firstFrame, Frame secondFrame) {
        if (firstFrame.getRenderedHeight() == secondFrame.getRenderedHeight()) {
            return 0;
        }
        return Double.compare(secondFrame.getRenderedHeight(), firstFrame.getRenderedHeight());
    }

    @Deprecated
    public static HashMap t(ClientSettingsFrame clientSettingsFrame) {
        return clientSettingsFrame.sectionComponents;
    }

    public Map<String, GuiComponent[]> getSectionComponents() {
        return this.sectionComponents;
    }

    @Override
    public void renderFrameBackground(boolean useViewportHeight) {
        super.renderFrameBackground(useViewportHeight);
        this.Y(238.0);
        GuiRenderPrimitives.C(this.G$src$D$1b2f02a(), this.n() + this.getHeaderComponent().L() + 2.0, this.A(), this.L() - (this.getHeaderComponent().L() + 8.0), ClientSettingsFrame.J.i);
        SmoothFontRenderer smoothFontRenderer = Vape.INSTANCE.getFontManager().E(0.7, false);
        String string = "Vape 4.21";
        double d = smoothFontRenderer.N(string);
        smoothFontRenderer.d(string, this.G$src$D$1b2f02a() + this.A() - d - 4.0, this.n() + this.L() - 4.5, ClientSettingsFrame.J.h);
    }

    private void addThemeSettingsSections() {
        ThemeComponentGroupKey themeComponentGroupKey;
        Map<ThemeComponentGroupKey, GuiComponent[]> map = ClientSettingsComponentFactory.d(J, this.clientSettings, this.clientSettingsModule, false);
        if (map.containsKey(themeComponentGroupKey = new ThemeComponentGroupKey("GUI", "newgui"))) {
            GuiComponent[] guiComponentArray = map.get(themeComponentGroupKey);
            GuiComponent[] object = new GuiComponent[guiComponentArray.length + 2];
            System.arraycopy(guiComponentArray, 0, object, 0, guiComponentArray.length);
            object[guiComponentArray.length] = new ClientSettingsActionButtonRowComponent("Reset GUI positions", new ClientSettingsFrameResetGuiLayoutClickHandler(this)).setToolTipText("This will reset your GUI back to the default");
            object[guiComponentArray.length + 1] = new ClientSettingsActionButtonRowComponent("Sort GUI", new ClientSettingsFrameSortGuiClickHandler(this)).setToolTipText("Sorts GUI by size");
            map.put(themeComponentGroupKey, object);
        }
        for (Map.Entry entry : map.entrySet()) {
            String string = ((ThemeComponentGroupKey)entry.getKey()).getGroupName();
            GuiComponent[] guiComponentArray = (GuiComponent[])entry.getValue();
            this.sectionComponents.put(string, guiComponentArray);
            this.h(new ClientSettingsFrameSectionLabelComponent(string).addClickListener(new ClientSettingsFrameActionClickHandler(this, string)), new Object[0]);
        }
    }

    public void resetColorPaletteSlider() {
        this.colorValueEditor.resetPaletteSlider();
    }

    @Deprecated
    public void d$src$V$16knweo() {
        this.resetColorPaletteSlider();
    }

    @Override
    public void onDisable() {
        super.onDisable();
    }

    public static ClientSettingsSectionFrame openSection(ClientSettingsFrame clientSettingsFrame, String sectionName) {
        return clientSettingsFrame.openSection(sectionName);
    }

    @Deprecated
    public static ClientSettingsSectionFrame m(ClientSettingsFrame clientSettingsFrame, String sectionName) {
        return ClientSettingsFrame.openSection(clientSettingsFrame, sectionName);
    }

    public static void sortActiveFrames(ClientSettingsFrame clientSettingsFrame) {
        clientSettingsFrame.sortFramesBySize();
    }

    public static void a(ClientSettingsFrame clientSettingsFrame) {
        ClientSettingsFrame.sortActiveFrames(clientSettingsFrame);
    }

    @Override
    public void Y() {
    }

    private static boolean isExcludedFromGuiSorting(Frame frame) {
        return !frame.isVisible() || frame.n$src$Z$1fa61uz() || !frame.J$src$Z$1eqdghz() || frame instanceof HudModuleConfigFrameBase || frame instanceof PopupFrame;
    }

    @Deprecated
    public static void n(ClientSettingsFrame clientSettingsFrame) {
        clientSettingsFrame.resetGuiPositions();
    }

    @Override
    public void v() {
    }

    public void resetGuiPositions() {
        int n = 10;
        for (Frame frame : ClientSettings.getAllFrames()) {
            if (frame instanceof ClientSettingsSearchFrame) {
                frame.M(10.0, 20.0);
                continue;
            }
            if (!frame.J$src$Z$1eqdghz() || frame.n$src$Z$1fa61uz()) continue;
            frame.M(ClientSettings.getFrame(ClientSettingsSearchFrame.class).A() + 10.0, n += 22);
        }
        for (Frame frame : ClientSettings.getAllFrames()) {
            if (frame.n$src$Z$1fa61uz() || !frame.J$src$Z$1eqdghz()) continue;
            frame.setVisible(frame instanceof ClientSettingsSearchFrame);
        }
        ClientSettings.clearPositionedFrames();
    }

    private ClientSettingsSectionFrame openSection(String sectionName) {
        ClientSettingsSectionFrame clientSettingsSectionFrame = ClientSettings.getFrame(ClientSettingsSectionFrame.class).setSectionTitle(sectionName);
        clientSettingsSectionFrame.rebuildHeader();
        this.toggleFrameVisibility(clientSettingsSectionFrame);
        clientSettingsSectionFrame.removeMarkedChildren();
        return clientSettingsSectionFrame;
    }

    private void sortFramesBySize() {
        ArrayList<Frame> arrayList = new ArrayList<Frame>(ClientSettings.INSTANCE.getActiveStack().getFrames());
        arrayList.removeIf(ClientSettingsFrame::isExcludedFromGuiSorting);
        try {
            arrayList.sort(ClientSettingsFrame::compareFramesByHeight);
            Frame frame = null;
            for (Frame frame2 : arrayList) {
                if (!(frame2 instanceof ClientSettingsSectionFrame)) continue;
                frame = frame2;
                break;
            }
            if (frame != null) {
                arrayList.remove(frame);
                arrayList.add(0, frame);
            }
        }
        catch (Exception exception) {
            Vape.logThrowable(exception);
        }
        double d = 32.0;
        double d2 = 32.0;
        double d3 = 0.0;
        for (Frame frame : arrayList) {
            double d4;
            if (d + frame.A() > (double)Minecraft.G().getScaledWidth()) {
                d = 30.0;
                d2 += d3 + 4.0;
                d3 = 0.0;
            }
            double d5 = d4 = frame.L() > frame.getViewportHeight() ? frame.getViewportHeight() : frame.L();
            if (d4 > d3) {
                d3 = d4;
            }
            frame.M(d, d2);
            d += frame.A() + 2.0;
        }
    }

    @Override
    public String getName() {
        return "Settings";
    }

    public ClientSettingsFrame() {
        this.clientSettings = Vape.INSTANCE.getClientSettings();
        this.publicProfileSettings = Vape.INSTANCE.getPublicProfileSettings();
        this.sectionComponents = new HashMap<String, GuiComponent[]>();
        this.setDisabledOverlayColor(ClientSettingsFrame.J.r);
        this.getComponentLayout().setLayoutChildrenVertically(false);
        this.getComponentLayout().setDefaultConstraints("wrap");
        ClientSettingsSearchFrame clientSettingsSearchFrame = ClientSettings.getFrame(ClientSettingsSearchFrame.class);
        this.Y(clientSettingsSearchFrame.L());
        this.o(clientSettingsSearchFrame.A());
        SettingsFrameHeaderComponent settingsFrameHeaderComponent = new SettingsFrameHeaderComponent(this, "Settings");
        settingsFrameHeaderComponent.n(new ClientSettingsFrameOpenSearchAndCloseSettingsClickHandler(this));
        settingsFrameHeaderComponent.f(new ClientSettingsFrameOpenSearchClickHandler(this));
        this.Y(settingsFrameHeaderComponent);
        this.h(new SpacerComponent(1.0, 2.0), new Object[0]);
        this.h(new ColorDividerComponent(ClientSettingsFrame.J.l), new Object[0]);
        this.addThemeSettingsSections();
        List<GuiComponent> list = ClientSettingsComponentFactory.M(J, this.clientSettings, this.clientSettingsModule, false);
        for (GuiComponent guiComponent : list) {
            if (guiComponent instanceof ClientSettingsColorValueEditorComponent) {
                this.colorValueEditor = (ClientSettingsColorValueEditorComponent)guiComponent;
            }
            this.h(guiComponent, new Object[0]);
        }
        this.setVisible(false);
        this.L(false, false);
        this.setVisible(false);
        this.L(false, false);
    }
}
