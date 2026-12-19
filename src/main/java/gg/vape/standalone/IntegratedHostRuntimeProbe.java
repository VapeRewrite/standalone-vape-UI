package gg.vape.standalone;

import gg.vape.Vape;
import gg.vape.input.BindCaptureTask;
import gg.vape.input.MouseInput;
import gg.vape.module.Category;
import gg.vape.module.none.ClientSettings;
import gg.vape.standalone.InertSampleMod;
import gg.vape.ui.click.component.FriendModuleInteractiveComponent;
import gg.vape.ui.click.component.GlyphIconComponent;
import gg.vape.ui.click.component.GuiComponent;
import gg.vape.ui.click.component.IconButtonComponent;
import gg.vape.ui.click.component.ToolTips;
import gg.vape.ui.click.component.DropdownSelectComponent;
import gg.vape.ui.click.component.DropdownSelectOptionComponent;
import gg.vape.ui.click.component.input.SmallTextInputComponent;
import gg.vape.ui.click.component.input.CompactTextInputComponent;
import gg.vape.ui.click.component.value.ColorPaletteSliderComponent;
import gg.vape.ui.click.component.OptionTextFormatter;
import gg.vape.ui.click.component.PanelComponent;
import gg.vape.ui.click.component.gui.InteractiveComponent;
import gg.vape.ui.click.component.module.ModuleComponent;
import gg.vape.ui.click.frame.impl.ModuleCategoryFrame;
import gg.vape.ui.click.frame.Frame;
import gg.vape.ui.click.frame.FrameNavigationButtonComponent;
import gg.vape.ui.click.frame.impl.ClientSettingsSearchFrame;
import gg.vape.ui.click.frame.impl.ClientSettingsSearchFrameHeader;
import gg.vape.ui.click.frame.impl.ClientSettingsSearchFrameHeaderSettingsToggleClickHandler;
import gg.vape.ui.click.frame.ClickGuiQuickActionsComponent;
import gg.vape.ui.click.frame.impl.ClientSettingsSectionFrame;
import gg.vape.ui.click.frame.impl.ClientSettingsFrame;
import gg.vape.ui.click.frame.impl.SettingsFrameHeaderComponent;
import gg.vape.ui.click.frame.impl.ModuleSearchFrame;
import gg.vape.ui.click.frame.impl.ModuleSearchFrameHeader;
import gg.vape.ui.click.frame.impl.hud.HudOverlaySelectorFrame;
import gg.vape.ui.click.frame.impl.hud.HudEditorReturnToMainLayerFrame;
import gg.vape.ui.click.frame.impl.hud.HudModuleListPanel;
import gg.vape.ui.click.frame.impl.hud.HudModuleSelectorFrame;
import gg.vape.ui.click.frame.impl.main.ClickGuiOverlayBackdropComponent;
import gg.vape.ui.click.frame.impl.main.ClickGuiOverlayNavigationPanel;
import gg.vape.ui.click.frame.impl.main.ClickGuiMainFrame;
import gg.vape.ui.click.frame.impl.main.ClickGuiMainFrameHeader;
import gg.vape.ui.click.frame.impl.main.ClickGuiSidecarPanelBase;
import gg.vape.ui.click.frame.impl.main.ClickGuiFrameManager;
import gg.vape.ui.click.frame.impl.main.ClickGuiLayer;
import gg.vape.ui.click.frame.impl.main.ClickGuiSection;
import gg.vape.ui.click.frame.impl.main.ClickGuiSectionTabComponent;
import gg.vape.ui.click.frame.impl.VisibleModuleListFrame;
import gg.vape.ui.click.frame.impl.FrameMacros;
import gg.vape.ui.click.frame.impl.profile.ProfileCreateActionButtonComponent;
import gg.vape.ui.click.frame.impl.profile.ProfilesSettingsFrame;
import gg.vape.friend.ui.OnlineFriendsFrame;
import gg.vape.ui.click.frame.impl.online.OnlineConnectionSettingsFrame;
import gg.vape.ui.click.frame.impl.quickactions.QuickActionsFrame;
import gg.vape.ui.click.frame.impl.quickactions.QuickActionRowComponent;
import gg.vape.unmap.ModeSelection;
import gg.vape.ui.click.MousePosition;
import gg.vape.utils.render.GuiRenderPrimitives;
import gg.vape.utils.render.RenderUtils;
import gg.vape.wrapper.impl.ForgeVersion;
import gg.vape.wrapper.impl.Minecraft;
import gg.vape.value.ColorValue;
import java.awt.Color;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.util.Objects;
import org.lwjgl.glfw.GLFWErrorCallback;
import org.lwjgl.opengl.GL;
import org.lwjgl.opengl.GL11;
import org.lwjgl.system.MemoryUtil;
import javax.imageio.ImageIO;

import static org.lwjgl.glfw.GLFW.*;
import gg.vape.event.impl.EventPreRenderTick;

public final class IntegratedHostRuntimeProbe {
    private IntegratedHostRuntimeProbe() {
    }

    public static void main(String[] args) throws ReflectiveOperationException, IOException, InterruptedException {
        GLFWErrorCallback.createPrint(System.err).set();
        if (!glfwInit()) {
            throw new IllegalStateException("GLFW initialization failed");
        }

        long window = MemoryUtil.NULL;
        try {
            glfwDefaultWindowHints();
            glfwWindowHint(GLFW_VISIBLE, GLFW_TRUE);
            glfwWindowHint(GLFW_CONTEXT_VERSION_MAJOR, 3);
            glfwWindowHint(GLFW_CONTEXT_VERSION_MINOR, 2);
            glfwWindowHint(GLFW_OPENGL_PROFILE, GLFW_OPENGL_COMPAT_PROFILE);
            glfwWindowHint(GLFW_OPENGL_FORWARD_COMPAT, GLFW_FALSE);
            window = glfwCreateWindow(960, 600, "Original UI integration probe",
                    MemoryUtil.NULL, MemoryUtil.NULL);
            if (window == MemoryUtil.NULL) {
                throw new IllegalStateException("Could not create an OpenGL 3.2 compatibility context");
            }

            glfwMakeContextCurrent(window);
            GL.createCapabilities();
            System.out.println("OpenGL: " + GL11.glGetString(GL11.GL_VERSION));
            InertVape vape = new InertVape();
            ForgeVersion.gameVersion = ForgeVersion.MC_1_7_10.getProtocolVersion();
            vape.initializeDemoServices();
            vape.initializeRender();
            System.out.println("Original render/font services initialized.");
            verifyFavoriteToggle();
            verifyRainbowAnimation();
            OriginalUiInputAdapter input = new OriginalUiInputAdapter();
            verifyNotifications(input);
            verifyCharacterInput(input);
            verifyBindCapture(input);
            verifyPointerMappings(input);
            input.updateWindowMetrics(960, 600, 960, 600);
            input.onCursorPosition(0.0, 0.0);
            System.out.println("Pointer mapping passed 1:1, high-DPI, and resized-window cases.");
            ClickGuiFrameManager frameManager = new ClickGuiFrameManager();
            ClientSettings.clickGuiFrameManager = frameManager;
            frameManager.A();
            ClickGuiMainFrame central = frameManager.getMainFrame();
            central.M(35.0, 45.0);
            OriginalUiDemo.installSettingsClickGuard(central);
            central.t(true, false);
            verifyFriendsAndProfilesPages(central, input);
            System.out.println("Original Central frame constructed.");
            ModuleCategoryFrame frames = new ModuleCategoryFrame(Category.RENDER);
            ModuleComponent compactNameTags =
                    StandaloneUiDemoLayout.compactModuleRow(frames, gg.vape.module.render.NameTags.class);
            if (compactNameTags == null || compactNameTags.L() != 16.0) {
                throw new IllegalStateException("The NameTags module row was not compacted");
            }
            frames.M(35.0, 45.0);
            frames.t(false, false);
            System.out.println("Original Frames-style category constructed.");
            frameManager.q(frames);
            java.util.List<Frame> framesStack = StandaloneUiFrameBootstrap.initialize(frames);
            ClientSettings.INSTANCE.switchFrameStack(frameManager);
            verifySortGuiWithoutMappings();
            verifyFramesMiscPanels(framesStack, input, frameManager, central);
            verifyFriendsSearchWithMockWorld(central, input);
            verifyGuiModeSwitch(frameManager, central, frames, framesStack, input, window);
            verifyCentralPanelDragging(frameManager, central, input);
            verifyNumberSliderTextInput(frameManager, input);
            if (args.length > 0 && "--profile-settings-close-only".equals(args[0])) {
                verifyProfilesSettingsClose(central, input);
                return;
            }
            if (args.length > 0 && "--overlay-only".equals(args[0])) {
                verifyOverlaySelectorButton(input, frameManager, central);
                System.out.println("Original Overlays navigation passed.");
                return;
            }
            if (args.length > 0 && "--dropdown-only".equals(args[0])) {
                verifyDropdownPopupLayout(input, central);
                System.out.println("Original mode dropdown layout passed.");
                return;
            }

            GL11.glViewport(0, 0, 960, 600);
            GL11.glClearColor(0.08f, 0.08f, 0.10f, 1.0f);
            GL11.glClear(GL11.GL_COLOR_BUFFER_BIT | GL11.GL_DEPTH_BUFFER_BIT);
            GuiRenderPrimitives.Y();
            central.t(true, false);
            input.setActiveFrame(central);
            input.renderFrame(central);
            if (findCategoryButton(central, "Macros") != null) {
                throw new IllegalStateException("Macros is still nested in the Modules sidebar");
            }
            ClickGuiSectionTabComponent macrosTab = findSectionTab(central, ClickGuiSection.MACROS);
            GlyphIconComponent reloadButton = findGlyph(central.getHeader(), "reset_circle");
            if (macrosTab == null || reloadButton == null) {
                throw new IllegalStateException("Central GUI is missing the Macros tab or reload control");
            }
            reloadButton.dispatchPrimaryClick();
            if (ClientSettings.INSTANCE.getActiveStack() != ClientSettings.clickGuiFrameManager
                    || !Vape.INSTANCE.getPublicProfileSettings().centralGuiStyle.isSelected()) {
                throw new IllegalStateException("The Central reload control did not restore Central mode");
            }
            macrosTab.dispatchPrimaryClick();
            input.renderFrame(central);
            gg.vape.ui.click.frame.impl.main.ClickGuiMacrosPage macrosPage =
                    (gg.vape.ui.click.frame.impl.main.ClickGuiMacrosPage)findComponent(
                            central, gg.vape.ui.click.frame.impl.main.ClickGuiMacrosPage.class);
            if (central.getActiveSection() != ClickGuiSection.MACROS
                    || macrosPage == null || macrosPage.getMainContent().getChildren().isEmpty()) {
                throw new IllegalStateException("The Macros tab did not open its standalone page");
            }
            System.out.println("Macros tab and reload control passed.");
            findSectionTab(central, ClickGuiSection.MODULES).dispatchPrimaryClick();
            input.renderFrame(central);
            FriendModuleInteractiveComponent renderCategory = findCategoryButton(central, "Render");
            if (renderCategory == null || Boolean.TRUE.equals(renderCategory.getSelectedSupplier().get())) {
                throw new IllegalStateException("Could not locate the unselected Render category control");
            }
            assertHoveredAtComponent(input, central, renderCategory, 960, 600, 960, 600);
            assertHoveredAtComponent(input, central, renderCategory, 960, 600, 1920, 1200);
            moveToComponent(input, renderCategory, 960, 600, 1920, 1200);
            input.onMouseButton(0, org.lwjgl.glfw.GLFW.GLFW_PRESS);
            input.onMouseButton(0, org.lwjgl.glfw.GLFW.GLFW_RELEASE);
            if (!Boolean.TRUE.equals(renderCategory.getSelectedSupplier().get())) {
                throw new IllegalStateException("Clicking the original Render category control did not select it");
            }
            input.updateWindowMetrics(960, 600, 960, 600);
            input.onCursorPosition(0.0, 0.0);
            input.renderFrame(central);
            FriendModuleInteractiveComponent combatCategory = findCategoryButton(central, "Combat");
            if (combatCategory == null || Boolean.TRUE.equals(combatCategory.getSelectedSupplier().get())) {
                throw new IllegalStateException("Could not locate the unselected Combat category control");
            }
            assertHoveredAtComponent(input, central, combatCategory, 1200, 800, 1500, 1000);
            moveToComponent(input, combatCategory, 1200, 800, 1500, 1000);
            input.onMouseButton(0, org.lwjgl.glfw.GLFW.GLFW_PRESS);
            input.onMouseButton(0, org.lwjgl.glfw.GLFW.GLFW_RELEASE);
            if (!Boolean.TRUE.equals(combatCategory.getSelectedSupplier().get())) {
                throw new IllegalStateException("Resized-window click did not select the Combat category");
            }
            input.updateWindowMetrics(960, 600, 960, 600);
            input.onCursorPosition(0.0, 0.0);
            input.renderFrame(central);
            verifySettingsOverlay(input, central);
            GuiRenderPrimitives.D();
            int centralPixels = capture("original-ui-central.png");
            GL11.glClear(GL11.GL_COLOR_BUFFER_BIT | GL11.GL_DEPTH_BUFFER_BIT);
            GuiRenderPrimitives.Y();
            central.t(false, false);
            for (Frame frame : framesStack) {
                frame.t(!(frame instanceof ClientSettingsSectionFrame)
                        && !(frame instanceof ClientSettingsFrame)
                        && !(frame instanceof QuickActionsFrame), false);
            }
            ClientSettings.INSTANCE.switchFrameStack(ClientSettings.mainStack);
            input.setActiveFrames(framesStack);
            input.renderFrames(framesStack);
            long visibleCategories = framesStack.stream()
                    .filter(frame -> frame instanceof ModuleCategoryFrame
                            && !(frame instanceof ClientSettingsSearchFrame)
                            && frame.isVisible())
                    .count();
            if (!framesStack.contains(ClientSettings.getFrame(ClientSettingsFrame.class))
                    || ClientSettings.getFrame(ClientSettingsFrame.class).isVisible()
                    || !ClientSettings.getFrame(ClientSettingsSearchFrame.class).isVisible()
                    || visibleCategories < 5) {
                throw new IllegalStateException("Frames mode did not show the main menu without opening Settings");
            }
            verifyFramesSettingsNavigation(framesStack, input);
            verifyFramesOverlayMenu(framesStack, input);
            verifyFramesModuleSearchAndLegitMenu(framesStack, input);
            verifyOnlineConnectionBackdropDismissal(framesStack, input);
            ModuleComponent nameTags = findModule(frames, "NameTags");
            if (nameTags == null || nameTags.getToolTips() == null) {
                throw new IllegalStateException("NameTags does not have a module tooltip");
            }
            if (nameTags.getValueComponents().isEmpty()) {
                throw new IllegalStateException("NameTags has no setting to expand in Frames mode");
            }
            GuiComponent nameTagsSetting = nameTags.getValueComponents().get(0);
            if (nameTagsSetting.isVisible()) {
                throw new IllegalStateException("NameTags setting was expanded before the Frames control was clicked");
            }
            boolean wasEnabled = nameTags.getModule().isEnabled();
            boolean wasFavorite = nameTags.getModule().isFavorite();
            moveToComponent(input, nameTags, 960, 600, 960, 600);
            input.onMouseButton(0, org.lwjgl.glfw.GLFW.GLFW_PRESS);
            input.onMouseButton(0, org.lwjgl.glfw.GLFW.GLFW_RELEASE);
            if (nameTags.getModule().isEnabled() == wasEnabled) {
                throw new IllegalStateException("Left-clicking a Frames module did not toggle it");
            }
            moveToComponent(input, nameTags, 960, 600, 960, 600);
            input.onMouseButton(0, org.lwjgl.glfw.GLFW.GLFW_PRESS);
            input.onMouseButton(0, org.lwjgl.glfw.GLFW.GLFW_RELEASE);
            if (nameTags.getModule().isEnabled() != wasEnabled) {
                throw new IllegalStateException("A second Frames module click did not restore its enabled state");
            }
            moveToComponent(input, nameTags, 960, 600, 960, 600);
            input.onMouseButton(1, org.lwjgl.glfw.GLFW.GLFW_PRESS);
            input.onMouseButton(1, org.lwjgl.glfw.GLFW.GLFW_RELEASE);
            input.renderFrame(frames);
            if (!nameTagsSetting.isVisible() || nameTags.getModule().isEnabled() != wasEnabled
                    || nameTags.getModule().isFavorite() != wasFavorite) {
                throw new IllegalStateException("Right-clicking a Frames module did not expand its settings");
            }
            moveToComponent(input, nameTags, 960, 600, 960, 600);
            input.onMouseButton(1, org.lwjgl.glfw.GLFW.GLFW_PRESS);
            input.onMouseButton(1, org.lwjgl.glfw.GLFW.GLFW_RELEASE);
            input.renderFrame(frames);
            if (nameTagsSetting.isVisible()) {
                throw new IllegalStateException("Right-clicking an expanded Frames module did not collapse its settings");
            }
            moveToComponent(input, nameTags.getSettingsButton(), 960, 600, 960, 600);
            frames.J();
            if (!nameTags.getSettingsButton().isHovered()) {
                throw new IllegalStateException("Pointer did not reach the Frames settings control");
            }
            input.onMouseButton(0, org.lwjgl.glfw.GLFW.GLFW_PRESS);
            input.onMouseButton(0, org.lwjgl.glfw.GLFW.GLFW_RELEASE);
            input.renderFrame(frames);
            if (!nameTagsSetting.isVisible() || nameTags.getModule().isEnabled() != wasEnabled
                    || nameTags.getModule().isFavorite() != wasFavorite) {
                throw new IllegalStateException("Expanding Frames settings toggled the module instead of opening its setting");
            }
            System.out.println("Frames module settings expansion passed.");
            input.onCursorPosition((nameTags.G$src$D$1b2f02a() + nameTags.A() / 2.0) * 2.0,
                    (nameTags.n() + nameTags.L() / 2.0) * 2.0);
            long tooltipDeadline = System.nanoTime() + 2_500_000_000L;
            while (System.nanoTime() < tooltipDeadline && ClientSettings.activeTooltips == null) {
                input.renderFrame(frames);
                Thread.sleep(16L);
            }
            ToolTips activeTooltip = ClientSettings.activeTooltips;
            if (activeTooltip == null || !activeTooltip.isVisible()
                    || !Objects.equals(activeTooltip.getText(),
                            "Renders nametags on entities through walls.")) {
                throw new IllegalStateException("Original tooltip did not appear after hovering NameTags");
            }
            input.renderFrame(frames);
            GuiRenderPrimitives.D();
            int framesPixels = capture("original-ui-frames.png");
            if (centralPixels < 100 || framesPixels < 100) {
                throw new IllegalStateException("An original UI style produced no visible pixels");
            }
            glfwSwapBuffers(window);
            System.out.printf("Visible pixel counts: Central=%d, Frames=%d%n", centralPixels, framesPixels);
            System.out.println("Category clicks passed at 2x framebuffer and resized-window metrics.");
        } finally {
            if (window != MemoryUtil.NULL) {
                glfwDestroyWindow(window);
            }
            glfwTerminate();
            GLFWErrorCallback callback = glfwSetErrorCallback(null);
            if (callback != null) {
                callback.free();
            }
        }
    }

    private static FriendModuleInteractiveComponent findCategoryButton(GuiComponent component, String label) {
        if (component instanceof FriendModuleInteractiveComponent) {
            FriendModuleInteractiveComponent button = (FriendModuleInteractiveComponent)component;
            if (label.equals(button.getLabelComponent().getText())) {
                return button;
            }
        }
        for (GuiComponent child : component.getChildren()) {
            FriendModuleInteractiveComponent match = findCategoryButton(child, label);
            if (match != null) {
                return match;
            }
        }
        return null;
    }

    private static ClickGuiSectionTabComponent findSectionTab(GuiComponent component, ClickGuiSection section) {
        if (component instanceof ClickGuiSectionTabComponent
                && ((ClickGuiSectionTabComponent)component).getSection() == section) {
            return (ClickGuiSectionTabComponent)component;
        }
        for (GuiComponent child : component.getChildren()) {
            ClickGuiSectionTabComponent match = findSectionTab(child, section);
            if (match != null) {
                return match;
            }
        }
        return null;
    }

    private static void verifySettingsOverlay(OriginalUiInputAdapter input, ClickGuiMainFrame frame)
            throws IOException, InterruptedException {
        GlyphIconComponent settings = findGlyph(frame.getHeader(), "newsettings");
        if (settings == null) {
            throw new IllegalStateException("Could not locate the original Settings control");
        }
        moveToComponent(input, settings, 960, 600, 960, 600);
        input.onMouseButton(0, org.lwjgl.glfw.GLFW.GLFW_PRESS);
        input.onMouseButton(0, org.lwjgl.glfw.GLFW.GLFW_RELEASE);

        ClickGuiOverlayNavigationPanel navigation = frame.getActiveOverlayNavigation();
        ClickGuiSidecarPanelBase sidecar = frame.getActiveSidecar();
        long openDeadline = System.nanoTime() + 1_000_000_000L;
        while (System.nanoTime() < openDeadline
                && (frame.getActiveOverlaySpec() == null || !frame.getActiveOverlaySpec().getTitle().equals("Settings"))) {
            input.renderFrame(frame);
            Thread.sleep(16L);
        }
        if (frame.getActiveOverlaySpec() == null || !"Settings".equals(frame.getActiveOverlaySpec().getTitle())) {
            throw new IllegalStateException("Clicking the original Settings control did not open its overlay");
        }

        int[][] resizeMetrics = {{1200, 800, 1200, 800}, {960, 600, 960, 600},
                {1200, 800, 1500, 1000}, {960, 600, 960, 600}};
        GuiRenderPrimitives.D();
        for (int[] metrics : resizeMetrics) {
            input.updateWindowMetrics(metrics[0], metrics[1], metrics[2], metrics[3]);
            GL11.glViewport(0, 0, metrics[2], metrics[3]);
            GuiRenderPrimitives.Y();
            frame.refreshLayoutAfterChildrenChange();
            input.renderFrame(frame);
            if (frame.getActiveOverlayNavigation() != navigation || frame.getActiveSidecar() != sidecar
                    || !frame.getActiveOverlaySpec().getTitle().equals("Settings")) {
                throw new IllegalStateException("Repeated layout refresh replaced or duplicated the Settings overlay");
            }
            if (countDirectChildren(frame, ClickGuiOverlayNavigationPanel.class) != 2
                    || countDirectChildren(frame, ClickGuiOverlayBackdropComponent.class) != 2) {
                throw new IllegalStateException("Resize duplicated original overlay panels or backdrops");
            }
            GuiRenderPrimitives.D();
        }
        input.updateWindowMetrics(960, 600, 960, 600);
        GL11.glViewport(0, 0, 960, 600);
        GuiRenderPrimitives.Y();
        GL11.glClearColor(0.08f, 0.08f, 0.10f, 1.0f);
        GL11.glClear(GL11.GL_COLOR_BUFFER_BIT | GL11.GL_DEPTH_BUFFER_BIT);
        frame.refreshLayoutAfterChildrenChange();
        input.renderFrame(frame);
        if (countDirectChildren(frame, ClickGuiOverlayNavigationPanel.class) != 2
                || countDirectChildren(frame, ClickGuiOverlayBackdropComponent.class) != 2) {
            throw new IllegalStateException("Layout refresh duplicated original overlay panels or backdrops");
        }
        long animationDeadline = System.nanoTime() + 500_000_000L;
        while (System.nanoTime() < animationDeadline) {
            input.renderFrame(frame);
            Thread.sleep(16L);
        }
        if (navigation.G$src$D$1b2f02a() + navigation.A()
                > frame.G$src$D$1b2f02a() + frame.A() + 0.5) {
            throw new IllegalStateException("Settings side panel is not anchored to the Central frame");
        }
        ClickGuiOverlayBackdropComponent backdrop = findVisibleDirectChild(frame, ClickGuiOverlayBackdropComponent.class);
        if (backdrop == null || !backdrop.isVisible()) {
            throw new IllegalStateException("Settings backdrop is not visible");
        }

        GuiRenderPrimitives.D();
        int settingsPixels = capture("original-ui-central-settings.png");
        Color panelColor = readTopLeftPixel(
                (int)Math.round((navigation.G$src$D$1b2f02a() + navigation.A() / 2.0) * 2.0),
                (int)Math.round((navigation.n() + 80.0) * 2.0));
        Color contentColor = readTopLeftPixel(
                (int)Math.round((frame.G$src$D$1b2f02a() + 100.0) * 2.0),
                (int)Math.round((navigation.n() + 80.0) * 2.0));
        if (settingsPixels < 10_000 || colorDistance(panelColor, contentColor) < 3) {
            throw new IllegalStateException("Settings side panel background is not visibly distinct from its backdrop"
                    + " (panel=" + panelColor + ", content=" + contentColor
                    + ", nav=" + navigation.G$src$D$1b2f02a() + "," + navigation.n() + ","
                    + navigation.A() + "x" + navigation.L() + ")");
        }
        if (!sidecar.getCloseButton().isVisible()) {
            throw new IllegalStateException("Settings close control is not visible");
        }
        input.onCursorPosition(849.0, 106.0);
        frame.J();
        if (!sidecar.getCloseButton().isHovered()) {
            throw new IllegalStateException("Pointer at the reported Central Settings X position missed its close control");
        }
        ClickGuiMainFrameHeader mainHeader = findVisibleDirectChild(frame, ClickGuiMainFrameHeader.class);
        if (mainHeader == null) {
            throw new IllegalStateException("Central GUI header is missing while Settings is open");
        }
        mainHeader.setHovered(true);
        input.onMouseButton(0, org.lwjgl.glfw.GLFW.GLFW_PRESS);
        input.onMouseButton(0, org.lwjgl.glfw.GLFW.GLFW_RELEASE);
        long closeDeadline = System.nanoTime() + 1_000_000_000L;
        while (System.nanoTime() < closeDeadline && frame.getActiveOverlaySpec() != null) {
            input.renderFrame(frame);
            Thread.sleep(16L);
        }
        if (frame.getActiveOverlaySpec() != null) {
            throw new IllegalStateException("Clicking the original Settings close control did not dismiss the overlay");
        }
        verifyResizeThenCogOpensSettingsOnce(input, frame, settings);
    }

    private static void verifyOverlaySelectorButton(OriginalUiInputAdapter input,
            ClickGuiFrameManager manager, ClickGuiMainFrame central)
            throws ReflectiveOperationException, IOException {
        input.updateWindowMetrics(960, 600, 960, 600);
        ClientSettings.clickGuiFrameManager = manager;
        ClientSettings.INSTANCE.switchFrameStack(manager);
        central.M(35.0, 45.0);
        manager.showLayer(ClickGuiLayer.MAIN);
        central.t(true, false);
        manager.A();
        GuiRenderPrimitives.Y();
        input.setActiveFrame(central);
        input.renderFrame(central);
        GlyphIconComponent overlays = findGlyph(central.getHeader(), "newoverlays_2x");
        if (overlays == null) {
            throw new IllegalStateException("Could not locate the original Overlays control");
        }
        moveToComponent(input, overlays, 960, 600, 960, 600);
        central.J();
        boolean overlaysHovered = overlays.isHovered();
        input.onMouseButton(0, org.lwjgl.glfw.GLFW.GLFW_PRESS);
        input.onMouseButton(0, org.lwjgl.glfw.GLFW.GLFW_RELEASE);
        if (central.isVisible() || manager.getOverlaySelector() == null
                || !manager.getOverlaySelector().isVisible()) {
            throw new IllegalStateException("Clicking the original Overlays control did not switch layers"
                    + " (hovered=" + overlaysHovered + ", centralVisible=" + central.isVisible()
                    + ", selectorVisible=" + (manager.getOverlaySelector() != null
                    && manager.getOverlaySelector().isVisible())
                    + ", activeStackMatches=" + (ClientSettings.INSTANCE.getActiveStack() == manager) + ")");
        }
        manager.A();
        HudOverlaySelectorFrame selector = manager.getOverlaySelector();
        input.setActiveFrame(selector);
        input.renderFrame(selector);
        Field headerField = HudOverlaySelectorFrame.class.getDeclaredField("headerPanel");
        headerField.setAccessible(true);
        GuiComponent headerPanel = (GuiComponent)headerField.get(selector);
        GuiComponent backControl = null;
        for (GuiComponent child : headerPanel.getChildren()) {
            if (child instanceof InteractiveComponent) {
                backControl = child;
                break;
            }
        }
        if (backControl == null) {
            throw new IllegalStateException("Could not locate the original Overlays back control");
        }
        verifyMockOverlayEntries(input, manager, selector);
        moveToComponent(input, backControl, 960, 600, 960, 600);
        selector.J();
        if (!backControl.isHovered()) {
            throw new IllegalStateException("Pointer did not reach the original Overlays back control");
        }
        input.onMouseButton(0, org.lwjgl.glfw.GLFW.GLFW_PRESS);
        input.onMouseButton(0, org.lwjgl.glfw.GLFW.GLFW_RELEASE);
        if (!central.isVisible() || manager.getOverlaySelector().isVisible()) {
            throw new IllegalStateException("The original Overlays header did not return to Central");
        }
        manager.A();
        input.setActiveFrame(central);
    }

    private static void verifyMockOverlayEntries(OriginalUiInputAdapter input,
            ClickGuiFrameManager manager, HudOverlaySelectorFrame selector)
            throws ReflectiveOperationException, IOException {
        Field entriesField = HudOverlaySelectorFrame.class.getDeclaredField("entryComponents");
        entriesField.setAccessible(true);
        @SuppressWarnings("unchecked")
        java.util.List<gg.vape.ui.click.frame.impl.hud.HudOverlayEntryInteractiveComponent> entries =
                (java.util.List<gg.vape.ui.click.frame.impl.hud.HudOverlayEntryInteractiveComponent>)
                        entriesField.get(selector);
        java.util.List<Class<? extends Frame>> overlayClasses = java.util.Arrays.asList(
                gg.vape.friend.ui.OnlinePlayerPreviewSettingsFrame.class,
                gg.vape.friend.ui.OnlineCombatStatsSettingsFrame.class,
                gg.vape.ui.click.frame.impl.target.TargetInfoSettingsFrame.class,
                gg.vape.friend.ui.OnlineActivitySettingsFrame.class,
                gg.vape.friend.ui.OnlineRadarSettingsFrame.class);
        String[] overlayLabels = {"Rearview", "Duel Info", "Target Info", "Party Overlay", "Radar"};
        for (int i = 0; i < overlayLabels.length; i++) {
            gg.vape.ui.click.frame.impl.hud.HudOverlayEntryInteractiveComponent entry = null;
            for (gg.vape.ui.click.frame.impl.hud.HudOverlayEntryInteractiveComponent candidate : entries) {
                if (overlayLabels[i].equals(candidate.getTooltip())) {
                    entry = candidate;
                    break;
                }
            }
            if (entry == null) {
                throw new IllegalStateException("Could not locate the original " + overlayLabels[i] + " toggle");
            }
            entry.dispatchPrimaryClick();
            Frame overlay = ClientSettings.getFrame(overlayClasses.get(i));
            if (overlay == null || !overlay.isVisible() || !overlay.y$src$Z$1f55jvh()) {
                throw new IllegalStateException("The original " + overlayLabels[i] + " toggle did not enable its frame");
            }
        }
        manager.A();
        java.util.List<Frame> activeFrames = ClientSettings.INSTANCE.getActiveStack().Y();
        input.setActiveFrames(activeFrames);
        input.renderFrames(activeFrames);
        for (int i = 0; i < overlayClasses.size(); i++) {
            Frame overlay = ClientSettings.getFrame(overlayClasses.get(i));
            if (overlay == null || !activeFrames.contains(overlay)) {
                throw new IllegalStateException("The enabled " + overlayLabels[i] + " frame was not synchronized");
            }
        }
        verifyOriginalOverlayWidgets(input);
        GuiRenderPrimitives.D();
        capture("original-ui-overlays-demo.png");
        gg.vape.config.PublicProfileSettings settings = Vape.INSTANCE.getPublicProfileSettings();
        settings.guiStyle.setValue(settings.framesGuiStyle);
        java.util.List<Frame> framesStyle = ClientSettings.INSTANCE.getActiveStack().Y();
        input.setActiveFrames(framesStyle);
        input.renderFrames(framesStyle);
        for (int i = 0; i < overlayClasses.size(); i++) {
            Frame overlay = ClientSettings.getFrame(overlayClasses.get(i));
            if (!framesStyle.contains(overlay)) {
                throw new IllegalStateException("The enabled " + overlayLabels[i]
                        + " frame was not synchronized in Frames style");
            }
        }
        GuiRenderPrimitives.D();
        capture("original-ui-overlays-frames-demo.png");
        settings.guiStyle.setValue(settings.centralGuiStyle);
        manager.showLayer(ClickGuiLayer.MAIN);
        manager.A();
        activeFrames = ClientSettings.INSTANCE.getActiveStack().Y();
        GL11.glClear(GL11.GL_COLOR_BUFFER_BIT | GL11.GL_DEPTH_BUFFER_BIT);
        GuiRenderPrimitives.Y();
        input.setActiveFrame(manager.getMainFrame());
        input.renderFrame(manager.getMainFrame());
        input.renderOverlayFrames(activeFrames);
        GuiRenderPrimitives.D();
        capture("original-ui-overlays-central-main.png");
        verifyCentralOverlayDragging(input, manager);
        for (int i = overlayLabels.length - 1; i >= 0; i--) {
            for (gg.vape.ui.click.frame.impl.hud.HudOverlayEntryInteractiveComponent entry : entries) {
                if (overlayLabels[i].equals(entry.getTooltip())) {
                    entry.dispatchPrimaryClick();
                    break;
                }
            }
        }
        manager.A();
        activeFrames = ClientSettings.INSTANCE.getActiveStack().Y();
        input.setActiveFrames(activeFrames);
        input.renderFrames(activeFrames);
        for (int i = 0; i < overlayClasses.size(); i++) {
            Frame overlay = ClientSettings.getFrame(overlayClasses.get(i));
            if (overlay != null && (overlay.isVisible() || overlay.y$src$Z$1f55jvh())) {
                throw new IllegalStateException("The original " + overlayLabels[i] + " toggle did not disable its frame");
            }
        }
        System.out.println("Five requested HUD overlays toggled and rendered using original components.");
    }

    private static void verifyCentralOverlayDragging(OriginalUiInputAdapter input,
            ClickGuiFrameManager manager) {
        Frame targetInfo = ClientSettings.getFrame(
                gg.vape.ui.click.frame.impl.target.TargetInfoSettingsFrame.class);
        double originalX = targetInfo.G$src$D$1b2f02a();
        double originalY = targetInfo.n();
        double pointerScale = 2.0 * Vape.INSTANCE.getClientSettings().getGuiScaleFactor();
        double startX = 277.0 * pointerScale;
        double startY = 25.0 * pointerScale;
        try {
            targetInfo.M(276.0, 17.0);
            manager.showLayer(ClickGuiLayer.OVERLAYS);
            manager.A();
            input.setActiveFrame(manager.getOverlaySelector());
            input.renderFrame(manager.getOverlaySelector());
            input.renderOverlayFrames(manager.Y());
            input.onCursorPosition(startX, startY);
            input.onMouseButton(0, org.lwjgl.glfw.GLFW.GLFW_PRESS);
            input.onCursorPosition(startX + 30.0 * pointerScale, startY + 20.0 * pointerScale);
            manager.A();
            input.renderFrame(manager.getOverlaySelector());
            input.renderOverlayFrames(manager.Y());
            if (targetInfo.G$src$D$1b2f02a() == originalX && targetInfo.n() == originalY) {
                throw new IllegalStateException("Dragging an overlay in Central mode did not move the panel");
            }
            input.onMouseButton(0, org.lwjgl.glfw.GLFW.GLFW_RELEASE);
            System.out.println("Central overlay dragging passed.");
        } finally {
            if (MouseInput.getState().isButtonDown(0)) {
                input.onMouseButton(0, org.lwjgl.glfw.GLFW.GLFW_RELEASE);
            }
            targetInfo.M(originalX, originalY);
            manager.showLayer(ClickGuiLayer.MAIN);
            manager.A();
            input.setActiveFrame(manager.getMainFrame());
        }
    }

    private static void verifyOriginalOverlayWidgets(OriginalUiInputAdapter input)
            throws ReflectiveOperationException {
        gg.vape.friend.ui.OnlineRadarSettings radarSettings =
                ClientSettings.getFrame(gg.vape.friend.ui.OnlineRadarSettingsFrame.class).getSettings();
        if (radarSettings.radarMode.getValue() != radarSettings.twoDimensionalRadarMode
                || gg.vape.standalone.StandaloneRadarDemoData.getPlayers().size() != 3) {
            throw new IllegalStateException("The original Radar preview settings or sample data are missing");
        }
        gg.vape.wrapper.impl.Minecraft.setDemoOverlayMockMode(true, true);
        try {
            if (!gg.vape.wrapper.impl.Minecraft.theWorld().X().isEmpty()) {
                throw new IllegalStateException("Standalone Radar mock records were exposed as game entities");
            }
        } finally {
            gg.vape.wrapper.impl.Minecraft.setDemoOverlayMockMode(false, false);
        }
        if (!hasDirectChild(ClientSettings.getFrame(
                    gg.vape.friend.ui.OnlinePlayerPreviewSettingsFrame.class),
                gg.vape.friend.ui.OnlinePlayerPreviewComponent.class)
                || !hasDirectChild(ClientSettings.getFrame(
                    gg.vape.friend.ui.OnlineRadarSettingsFrame.class),
                gg.vape.friend.ui.OnlineRadarPreviewComponent.class)
                || !hasDirectChild(ClientSettings.getFrame(
                    gg.vape.friend.ui.OnlineCombatStatsSettingsFrame.class),
                gg.vape.friend.ui.OnlineCombatStatsTargetLabelComponent.class)) {
            throw new IllegalStateException("An original overlay preview component is missing");
        }
        gg.vape.ui.click.frame.impl.target.TargetInfoSettingsFrame targetInfo =
                ClientSettings.getFrame(gg.vape.ui.click.frame.impl.target.TargetInfoSettingsFrame.class);
        Field previewField = targetInfo.getClass().getDeclaredField("preview");
        previewField.setAccessible(true);
        GuiComponent targetPreview = (GuiComponent)previewField.get(targetInfo);
        if (targetPreview == null || !targetPreview.isVisible()) {
            throw new IllegalStateException("The original Target Info preview is not visible");
        }
        verifyTargetInfoSettingsAffectPreview(targetInfo, targetPreview);
        long partyPanels = gg.vape.friend.ui.OnlineActivitySettingsFrame.getActivityListPanel(
                ClientSettings.getFrame(gg.vape.friend.ui.OnlineActivitySettingsFrame.class)).getChildren().stream()
                .filter(gg.vape.friend.ui.OnlineFriendActivityPanel.class::isInstance)
                .count();
        if (partyPanels != 2) {
            throw new IllegalStateException("Original Party Activity panels were not populated with mock data");
        }
        gg.vape.wrapper.impl.Minecraft.setDemoOverlayMockMode(true, false);
        try {
            gg.vape.wrapper.impl.ScaledResolution resolution = gg.vape.wrapper.impl.Minecraft.G();
            double scale = 2.0 * Vape.INSTANCE.getClientSettings().getGuiScaleFactor();
            int expectedWidth = (int)Math.ceil(gg.vape.wrapper.impl.Minecraft.J() / scale);
            int expectedHeight = (int)Math.ceil(gg.vape.wrapper.impl.Minecraft.h() / scale);
            if (resolution.getScaledWidth() != expectedWidth
                    || resolution.getScaledHeight() != expectedHeight) {
                throw new IllegalStateException("The standalone HUD editor resolution did not match UI coordinates");
            }
        } finally {
            gg.vape.wrapper.impl.Minecraft.setDemoOverlayMockMode(false, false);
        }
        verifyTextGuiEditorSettingsAccess(input);
    }

    private static void verifyTargetInfoSettingsAffectPreview(
            gg.vape.ui.click.frame.impl.target.TargetInfoSettingsFrame frame, GuiComponent preview) {
        gg.vape.ui.click.frame.impl.target.TargetInfoSettings settings = frame.getSettings();
        GuiComponent damage = findComponent(preview,
                gg.vape.ui.click.frame.impl.target.TargetInfoDistanceStatStripComponent.class);
        GuiComponent combo = findComponent(preview,
                gg.vape.ui.click.frame.impl.target.TargetInfoResettingCombatStatStripComponent.class);
        GuiComponent hits = findComponent(preview,
                gg.vape.ui.click.frame.impl.target.TargetInfoPositiveStatStripComponent.class);
        GuiComponent pots = findComponent(preview,
                gg.vape.ui.click.frame.impl.target.TargetInfoCombatStatStripComponent.class);
        if (damage == null || combo == null || hits == null || pots == null) {
            throw new IllegalStateException("The Target Info preview is missing a configurable stat strip");
        }
        boolean originalDamage = settings.damageComparator.getEffectiveValue().booleanValue();
        boolean originalCombo = settings.comboCounter.getEffectiveValue().booleanValue();
        boolean originalHits = settings.hitsComparator.getEffectiveValue().booleanValue();
        boolean originalPots = settings.potsUsedComparator.getEffectiveValue().booleanValue();
        try {
            settings.damageComparator.setValue(false);
            settings.comboCounter.setValue(false);
            settings.hitsComparator.setValue(false);
            settings.potsUsedComparator.setValue(false);
            preview.H();
            if (damage.isVisible() || combo.isVisible()
                    || hits.isVisible() || pots.isVisible()) {
                throw new IllegalStateException("Disabling Target Info stats did not hide them in the preview");
            }
            settings.hitsComparator.setValue(true);
            preview.H();
            if (!hits.isVisible() || damage.isVisible()
                    || combo.isVisible() || pots.isVisible()) {
                throw new IllegalStateException("Enabling the Hits Comparator did not update only its preview strip");
            }
            assertTargetInfoStripsInsideBackground(preview, damage, combo, hits, pots);
            for (int i = 0; i < 10; i++) {
                settings.hitsComparator.setValue((i & 1) == 0);
                preview.H();
                assertTargetInfoStripsInsideBackground(preview, damage, combo, hits, pots);
            }
        } finally {
            settings.damageComparator.setValue(originalDamage);
            settings.comboCounter.setValue(originalCombo);
            settings.hitsComparator.setValue(originalHits);
            settings.potsUsedComparator.setValue(originalPots);
            preview.H();
        }
    }

    private static void assertTargetInfoStripsInsideBackground(
            GuiComponent preview, GuiComponent... strips) {
        double left = preview.G$src$D$1b2f02a();
        double top = preview.n() + 2.0;
        double right = left + preview.A();
        double bottom = top + preview.L();
        for (GuiComponent strip : strips) {
            if (!strip.isVisible()) {
                continue;
            }
            double stripLeft = strip.G$src$D$1b2f02a();
            double stripTop = strip.n();
            if (stripLeft < left - 0.01 || stripTop < top - 0.01
                    || stripLeft + strip.A() > right + 0.01
                    || stripTop + strip.L() > bottom + 0.01) {
                throw new IllegalStateException("A Target Info stat strip escaped its background");
            }
        }
    }

    private static void verifyTextGuiEditorSettingsAccess(OriginalUiInputAdapter input)
            throws ReflectiveOperationException {
        gg.vape.module.none.TextGuiSettingsFrame textGui =
                ClientSettings.getFrame(gg.vape.module.none.TextGuiSettingsFrame.class);
        Frame anchoredSettings = textGui.getAnchoredSettingsFrameInternal();
        int originalFramebufferWidth = Minecraft.J();
        int originalFramebufferHeight = Minecraft.h();
        double originalX = textGui.G$src$D$1b2f02a();
        double originalY = textGui.n();
        boolean wasVisible = textGui.isVisible();
        boolean anchoredSettingsWasVisible = anchoredSettings.isVisible();
        boolean anchoredSettingsWasActive = ClientSettings.INSTANCE.getActiveStack().Y().contains(anchoredSettings);
        try {
            Minecraft.setDemoFramebufferSize(1920, 900);
            Minecraft.setDemoOverlayMockMode(true, false);
            textGui.M(940.0, 29.0);
            textGui.setVisible(true);
            textGui.setHudEditorSelected(true);

            Method renderEditorControls = gg.vape.ui.click.frame.impl.hud.HudModuleFrameBase.class
                    .getDeclaredMethod("renderEditorControls");
            renderEditorControls.setAccessible(true);
            renderEditorControls.invoke(textGui);
            textGui.getSettingsButton().dispatchPrimaryClick();
            Method updateEditorControls = gg.vape.ui.click.frame.impl.hud.HudModuleFrameBase.class
                    .getDeclaredMethod("updateEditorControls");
            updateEditorControls.setAccessible(true);
            updateEditorControls.invoke(textGui);
            if (!anchoredSettings.isVisible()) {
                throw new IllegalStateException("Clicking Text GUI editor settings did not open its settings panel");
            }
            java.util.List<Frame> activeFrames = ClientSettings.INSTANCE.getActiveStack().Y();
            input.renderOverlayFrames(activeFrames);
            if (activeFrames.get(activeFrames.size() - 1) != anchoredSettings) {
                throw new IllegalStateException("Central overlay rendering did not bring the anchored settings panel to front");
            }
        } finally {
            textGui.setHudEditorSelected(false);
            textGui.hideEditorControls();
            anchoredSettings.setVisible(anchoredSettingsWasVisible);
            if (!anchoredSettingsWasActive) {
                ClientSettings.INSTANCE.getActiveStack().m(anchoredSettings);
            }
            textGui.M(originalX, originalY);
            textGui.setVisible(wasVisible);
            Minecraft.setDemoOverlayMockMode(false, false);
            Minecraft.setDemoFramebufferSize(originalFramebufferWidth, originalFramebufferHeight);
        }
    }

    private static boolean hasDirectChild(Frame frame, Class<?> componentType) {
        return frame.getChildren().stream().anyMatch(componentType::isInstance);
    }

    private static void verifyDropdownPopupLayout(OriginalUiInputAdapter input, ClickGuiMainFrame central)
            throws ReflectiveOperationException, IOException {
        DropdownSelectComponent<String> dropdown = new DropdownSelectComponent<>(
                "Mode", OptionTextFormatter.strings(), "None", "Movement - Proper", "Slow");
        dropdown.o(110.0);
        dropdown.Y(20.0);
        central.h(dropdown, new Object[0]);
        dropdown.K(180.0);
        dropdown.S(160.0);
        input.setActiveFrame(central);
        input.renderFrame(central);
        double collapsedHeight = dropdown.getRenderedHeight();
        moveToComponent(input, dropdown, 960, 600, 960, 600);
        input.onMouseButton(0, org.lwjgl.glfw.GLFW.GLFW_PRESS);
        input.onMouseButton(0, org.lwjgl.glfw.GLFW.GLFW_RELEASE);
        if (!dropdown.isExpanded()) {
            throw new IllegalStateException("Clicking the original mode control did not open its options");
        }
        input.renderFrame(central);
        GuiRenderPrimitives.C(182.0, 178.0, 100.0, 35.0, Color.MAGENTA);
        input.renderOverlayFrames(ClientSettings.INSTANCE.getActiveStack().Y());
        GuiRenderPrimitives.D();
        Color popupOcclusion = readTopLeftPixel(400, 365);
        if (popupOcclusion.getRed() > 200 && popupOcclusion.getBlue() > 200
                && popupOcclusion.getGreen() < 50) {
            throw new IllegalStateException("The dropdown popup did not cover content painted beneath it");
        }
        capture("original-ui-dropdown-popup.png");
        GuiRenderPrimitives.Y();
        Field optionsPanelField = DropdownSelectComponent.class.getDeclaredField("optionsPanel");
        optionsPanelField.setAccessible(true);
        PanelComponent optionsPanel = (PanelComponent)optionsPanelField.get(dropdown);
        if (dropdown.getPopupFrame() == null
                || dropdown.getPopupFrame().n() != dropdown.n() + 17.0
                || dropdown.L() != collapsedHeight + optionsPanel.L()
                || dropdown.getRenderedHeight() != collapsedHeight + optionsPanel.getRenderedHeight()) {
            throw new IllegalStateException("Mode options did not use the original popup position"
                    + " (popupY=" + (dropdown.getPopupFrame() == null ? "missing" : dropdown.getPopupFrame().n())
                    + ", controlY=" + dropdown.n() + ", collapsedHeight=" + collapsedHeight
                    + ", expandedHeight=" + dropdown.L() + ", panelHeight=" + optionsPanel.L() + ")");
        }
        if (optionsPanel.isShowDisabledOverlay()) {
            throw new IllegalStateException("The original dropdown options panel overlay state changed");
        }
        Frame openedPopup = dropdown.getPopupFrame();
        if (optionsPanel.n() != dropdown.getPopupFrame().n()) {
            throw new IllegalStateException("Mode options panel did not follow its popup position");
        }
        DropdownSelectOptionComponent slowOption = null;
        for (GuiComponent child : optionsPanel.getChildren()) {
            if (child instanceof DropdownSelectOptionComponent
                    && "Slow".equals(((DropdownSelectOptionComponent)child).getLabel())) {
                slowOption = (DropdownSelectOptionComponent)child;
                break;
            }
        }
        if (slowOption == null) {
            throw new IllegalStateException("Could not locate the original dropdown option");
        }
        moveToComponent(input, slowOption, 960, 600, 960, 600);
        input.renderFrame(central);
        boolean popupHovered = dropdown.getPopupFrame().t();
        boolean optionHovered = slowOption.isHovered();
        input.onMouseButton(0, org.lwjgl.glfw.GLFW.GLFW_PRESS);
        input.onMouseButton(0, org.lwjgl.glfw.GLFW.GLFW_RELEASE);
        if (dropdown.isExpanded() || !"Slow".equals(dropdown.getSelectedValue())
                || dropdown.L() != collapsedHeight || dropdown.getRenderedHeight() != collapsedHeight) {
            throw new IllegalStateException("Clicking the original dropdown option did not select and close it"
                    + " (popupHovered=" + popupHovered + ", optionHovered=" + optionHovered
                    + ", selected=" + dropdown.getSelectedValue() + ", expanded=" + dropdown.isExpanded()
                    + ", optionHit=" + slowOption.t() + ", panelHit=" + optionsPanel.t()
                    + ", optionSuppressed=" + slowOption.isChildRenderingSuppressed()
                    + ", optionCanReceive=" + ClientSettings.canReceiveInput(slowOption)
                    + ", optionBounds=" + slowOption.G$src$D$1b2f02a() + "," + slowOption.n() + ","
                    + slowOption.A() + "," + slowOption.L() + ", panelBounds="
                    + optionsPanel.G$src$D$1b2f02a() + "," + optionsPanel.n() + ","
                    + optionsPanel.A() + "," + optionsPanel.L()
                    + ", optionY=" + slowOption.n() + ", popupY="
                    + (dropdown.getPopupFrame() == null ? "closed" : dropdown.getPopupFrame().n()) + ")");
        }
        if (openedPopup == null || ClientSettings.INSTANCE.getActiveStack().Y().contains(openedPopup)) {
            throw new IllegalStateException("Closing the mode dropdown left its popup in the active frame stack");
        }
        central.refreshLayoutAfterChildrenChange();
        input.renderFrame(central);
        if (dropdown.L() != collapsedHeight || dropdown.getRenderedHeight() != collapsedHeight) {
            throw new IllegalStateException("Closing the mode dropdown left its expanded layout height behind");
        }
    }

    private static void verifyResizeThenCogOpensSettingsOnce(OriginalUiInputAdapter input,
            ClickGuiMainFrame frame, GlyphIconComponent settings) throws InterruptedException {
        input.updateWindowMetrics(1200, 800, 1500, 1000);
        GL11.glViewport(0, 0, 1500, 1000);
        frame.refreshLayoutAfterChildrenChange();
        input.renderFrame(frame);
        if (frame.getActiveOverlaySpec() != null) {
            throw new IllegalStateException("Resizing alone unexpectedly opened the Settings overlay");
        }

        int[] settingsClickCount = {0};
        settings.addClickListener(() -> settingsClickCount[0]++);
        moveToComponent(input, settings, 1200, 800, 1500, 1000);
        frame.J();
        if (!settings.isHovered()) {
            throw new IllegalStateException("Settings cog was not hovered after resizing");
        }
        input.onMouseButton(0, org.lwjgl.glfw.GLFW.GLFW_PRESS);
        input.onMouseButton(0, org.lwjgl.glfw.GLFW.GLFW_RELEASE);
        if (settingsClickCount[0] != 1) {
            throw new IllegalStateException("One post-resize cog click dispatched "
                    + settingsClickCount[0] + " times");
        }
        long openDeadline = System.nanoTime() + 1_000_000_000L;
        while (System.nanoTime() < openDeadline && frame.getActiveOverlaySpec() == null) {
            input.renderFrame(frame);
            Thread.sleep(16L);
        }
        if (frame.getActiveOverlaySpec() == null
                || !"Settings".equals(frame.getActiveOverlaySpec().getTitle())
                || countDirectChildren(frame, ClickGuiOverlayNavigationPanel.class) != 2
                || countDirectChildren(frame, ClickGuiOverlayBackdropComponent.class) != 2) {
            throw new IllegalStateException("Resize followed by one cog click did not open exactly one Settings overlay");
        }
        input.updateWindowMetrics(960, 600, 960, 600);
        GL11.glViewport(0, 0, 960, 600);
    }

    private static GlyphIconComponent findGlyph(GuiComponent component, String iconResource) {
        if (component instanceof GlyphIconComponent
                && iconResource.equals(((GlyphIconComponent)component).getIconResource())) {
            return (GlyphIconComponent)component;
        }
        for (GuiComponent child : component.getChildren()) {
            GlyphIconComponent match = findGlyph(child, iconResource);
            if (match != null) {
                return match;
            }
        }
        return null;
    }

    private static int countDirectChildren(GuiComponent component, Class<?> type) {
        int count = 0;
        for (GuiComponent child : component.getChildren()) {
            if (type.isInstance(child)) {
                count++;
            }
        }
        return count;
    }

    private static <T extends GuiComponent> T findVisibleDirectChild(GuiComponent component, Class<T> type) {
        for (GuiComponent child : component.getChildren()) {
            if (type.isInstance(child) && child.isVisible()) {
                return type.cast(child);
            }
        }
        return null;
    }

    private static Color readTopLeftPixel(int x, int y) {
        ByteBuffer pixel = MemoryUtil.memAlloc(4);
        try {
            GL11.glReadPixels(x, 600 - 1 - y, 1, 1, GL11.GL_RGBA, GL11.GL_UNSIGNED_BYTE, pixel);
            return new Color(Byte.toUnsignedInt(pixel.get(0)), Byte.toUnsignedInt(pixel.get(1)),
                    Byte.toUnsignedInt(pixel.get(2)));
        } finally {
            MemoryUtil.memFree(pixel);
        }
    }

    private static int colorDistance(Color first, Color second) {
        return Math.abs(first.getRed() - second.getRed())
                + Math.abs(first.getGreen() - second.getGreen())
                + Math.abs(first.getBlue() - second.getBlue());
    }

    private static ModuleComponent findModule(GuiComponent component, String name) {
        if (component instanceof ModuleComponent
                && name.equals(((ModuleComponent)component).getModule().getName())) {
            return (ModuleComponent)component;
        }
        for (GuiComponent child : component.getChildren()) {
            ModuleComponent match = findModule(child, name);
            if (match != null) {
                return match;
            }
        }
        return null;
    }

    private static void verifyRainbowAnimation() {
        double originalSpeed = ClientSettings.INSTANCE.rainbowSpeed.getValue();
        ColorValue colorValue = ColorValue.createFromChannels(null, "Rainbow probe", 0.0, 255.0, 255.0, 255.0);
        boolean renderStarted = false;
        try {
            for (double speed : new double[]{1.0, 0.1}) {
                ClientSettings.INSTANCE.rainbowSpeed.setValue(speed);
                colorValue.advanceRainbowHue();
                double expectedHue = (System.currentTimeMillis() * 0.001 * 0.2 * speed) % 1.0 * 255.0;
                double actualHue = colorValue.getHueValue().getValue();
                double hueDifference = Math.abs(actualHue - expectedHue);
                hueDifference = Math.min(hueDifference, 255.0 - hueDifference);
                if (hueDifference > 0.5) {
                    throw new IllegalStateException("Rainbow hue did not follow the configured speed");
                }
            }

            colorValue.setRainbowEnabled(true);
            ColorPaletteSliderComponent slider = new ColorPaletteSliderComponent("Rainbow probe", colorValue,
                    new Color[]{Color.RED, Color.GREEN, Color.BLUE});
            slider.setExplicitWidth(180.0);
            slider.K(10.0);
            slider.S(10.0);
            GuiRenderPrimitives.Y();
            renderStarted = true;
            colorValue.getHueValue().setValue(32.0);
            slider.H();
            double firstHandleX = slider.getHandleBounds().o();
            colorValue.getHueValue().setValue(220.0);
            slider.H();
            double secondHandleX = slider.getHandleBounds().o();
            colorValue.setRainbowEnabled(false);
            System.out.println("Rainbow speed and live color cursor passed.");
        } finally {
            if (renderStarted) {
                GuiRenderPrimitives.D();
            }
            ClientSettings.INSTANCE.rainbowSpeed.setValue(originalSpeed);
        }
    }

    private static void verifySortGuiWithoutMappings() {
        if (Minecraft.isDemoOverlayMockMode() || Vape.INSTANCE.getMappings().U != null) {
            throw new IllegalStateException("Sort GUI probe requires the unmapped standalone runtime");
        }
        java.util.List<Frame> activeFrames = ClientSettings.INSTANCE.getActiveStack().Y();
        java.util.Map<Frame, double[]> originalPositions = new java.util.IdentityHashMap<>();
        for (Frame frame : activeFrames) {
            originalPositions.put(frame, new double[]{frame.G$src$D$1b2f02a(), frame.n()});
        }
        try {
            new gg.vape.ui.click.frame.impl.ClientSettingsFrameSortGuiClickHandler(
                    ClientSettings.getFrame(ClientSettingsFrame.class)).onPrimaryClick();
        } finally {
            for (java.util.Map.Entry<Frame, double[]> entry : originalPositions.entrySet()) {
                entry.getKey().M(entry.getValue()[0], entry.getValue()[1]);
            }
        }
        System.out.println("Sort GUI action passed without game mappings.");
    }

    private static void verifyFavoriteToggle() {
        gg.vape.module.render.NameTags nameTags =
                Vape.INSTANCE.getModManager().getMod(gg.vape.module.render.NameTags.class);
        if (nameTags == null || VisibleModuleListFrame.U$src$Lgg_vape_ui_click_frame_impl_VisibleModuleListFr$168oq2s() == null) {
            throw new IllegalStateException("The favorites frame was not initialized");
        }
        nameTags.K(false);
        if (nameTags.isFavorite()) {
            throw new IllegalStateException("Removing a normal module favorite did not clear its state");
        }
        nameTags.K(true);
        if (!nameTags.isFavorite()) {
            throw new IllegalStateException("Restoring a normal module favorite did not update its state");
        }
        System.out.println("Normal module favorite removal and restoration passed.");
    }

    private static void verifyFriendsAndProfilesPages(ClickGuiMainFrame frame, OriginalUiInputAdapter input)
            throws ReflectiveOperationException {
        Method selectSection = ClickGuiMainFrame.class.getDeclaredMethod("selectSection", ClickGuiSection.class);
        selectSection.setAccessible(true);
        for (ClickGuiSection section : new ClickGuiSection[]{ClickGuiSection.FRIENDS, ClickGuiSection.PROFILES}) {
            selectSection.invoke(frame, section);
            GuiRenderPrimitives.Y();
            input.setActiveFrame(frame);
            input.renderFrame(frame);
            GuiRenderPrimitives.D();
        }
        selectSection.invoke(frame, ClickGuiSection.MODULES);
        System.out.println("Friends and Profiles pages rendered.");
    }

    private static void verifyFriendsSearchWithMockWorld(ClickGuiMainFrame frame,
            OriginalUiInputAdapter input) throws ReflectiveOperationException {
        Method selectSection = ClickGuiMainFrame.class.getDeclaredMethod("selectSection", ClickGuiSection.class);
        selectSection.setAccessible(true);
        selectSection.invoke(frame, ClickGuiSection.FRIENDS);
        input.setActiveFrame(frame);
        input.renderFrame(frame);
        GuiComponent friendsPage = findComponent(frame, gg.vape.ui.click.frame.impl.main.ClickGuiFriendsPage.class);
        if (friendsPage == null) {
            throw new IllegalStateException("Could not locate the original Friends page");
        }
        GuiComponent searchInput = findComponent(friendsPage,
                gg.vape.ui.click.frame.impl.main.ClickGuiFriendsNameInputListener.class);
        if (searchInput == null) {
            throw new IllegalStateException("Could not locate the original Friends search input");
        }
        ClientSettings.activeComponent = searchInput;
        input.onCharacter('v');
        input.renderFrame(frame);
        if (!"v".equals(((gg.vape.ui.click.component.TextInputComponentBase)searchInput).getText())
                || findComponent(friendsPage,
                        gg.vape.ui.click.frame.impl.main.ClickGuiFriendsFriendActionComponent.class) == null) {
            throw new IllegalStateException("Friends search did not render its standalone search result");
        }
        ClientSettings.activeComponent = null;
        selectSection.invoke(frame, ClickGuiSection.MODULES);
        input.renderFrame(frame);
        System.out.println("Friends search with standalone mocks passed.");
    }

    private static void verifyProfilesSettingsClose(ClickGuiMainFrame frame, OriginalUiInputAdapter input)
            throws ReflectiveOperationException, InterruptedException {
        Method selectSection = ClickGuiMainFrame.class.getDeclaredMethod("selectSection", ClickGuiSection.class);
        selectSection.setAccessible(true);
        selectSection.invoke(frame, ClickGuiSection.PROFILES);
        input.renderFrame(frame);
        GuiComponent profilesPage = findComponent(frame, gg.vape.ui.click.frame.impl.main.ClickGuiProfilesPage.class);
        if (profilesPage == null) {
            throw new IllegalStateException("Could not locate the Profiles page");
        }
        Method openSettings = profilesPage.getClass().getDeclaredMethod("openProfileSettings");
        openSettings.setAccessible(true);
        openSettings.invoke(profilesPage);
        long openDeadline = System.nanoTime() + 1_000_000_000L;
        while (System.nanoTime() < openDeadline && frame.getActiveOverlaySpec() == null) {
            input.renderFrame(frame);
            Thread.sleep(16L);
        }
        if (frame.getActiveOverlaySpec() == null || !"Settings".equals(frame.getActiveOverlaySpec().getTitle())) {
            throw new IllegalStateException("Profiles page settings control did not open its overlay");
        }
        long layoutDeadline = System.nanoTime() + 300_000_000L;
        while (System.nanoTime() < layoutDeadline) {
            input.renderFrame(frame);
            Thread.sleep(16L);
        }
        ClickGuiSidecarPanelBase sidecar = frame.getActiveSidecar();
        moveToComponent(input, sidecar.getCloseButton(), 960, 600, 960, 600);
        frame.J();
        if (!sidecar.getCloseButton().isHovered()) {
            throw new IllegalStateException("Pointer did not reach the Profiles Settings close control");
        }
        boolean[] closeListenerReached = {false};
        sidecar.getCloseButton().addClickListener(() -> closeListenerReached[0] = true);
        input.onMouseButton(0, org.lwjgl.glfw.GLFW.GLFW_PRESS);
        input.onMouseButton(0, org.lwjgl.glfw.GLFW.GLFW_RELEASE);
        long closeDeadline = System.nanoTime() + 1_000_000_000L;
        while (System.nanoTime() < closeDeadline && frame.getActiveOverlaySpec() != null) {
            input.renderFrame(frame);
            Thread.sleep(16L);
        }
        if (frame.getActiveOverlaySpec() != null) {
            throw new IllegalStateException("Profiles page Settings close control did not dismiss its overlay; clickListenerReached="
                    + closeListenerReached[0] + ", activeComponent="
                    + (ClientSettings.activeComponent == null ? "null" : ClientSettings.activeComponent.getClass().getName()));
        }
        long closeAnimationDeadline = System.nanoTime() + 250_000_000L;
        while (System.nanoTime() < closeAnimationDeadline) {
            input.renderFrame(frame);
            Thread.sleep(16L);
        }
        selectSection.invoke(frame, ClickGuiSection.MODULES);
        System.out.println("Profiles Settings close control passed.");
    }

    private static void verifyGuiModeSwitch(ClickGuiFrameManager frameManager, ClickGuiMainFrame central,
            ModuleCategoryFrame frames, java.util.List<Frame> framesStack,
            OriginalUiInputAdapter input, long window) {
        gg.vape.config.PublicProfileSettings settings = Vape.INSTANCE.getPublicProfileSettings();
        settings.guiStyle.setValue(settings.centralGuiStyle);
        frameManager.showLayer(ClickGuiLayer.MAIN);
        StandaloneUiModeController modeController = new StandaloneUiModeController(
                settings, frameManager, central, framesStack, input, window);
        settings.guiStyle.setValue(settings.framesGuiStyle);
        if (modeController.isShowingCentral()
                || ClientSettings.INSTANCE.getActiveStack() != ClientSettings.mainStack
                || central.isVisible() || !frames.isVisible()
                || ClientSettings.getFrame(ClientSettingsFrame.class).isVisible()
                || !ClientSettings.getFrame(ClientSettingsSearchFrame.class).isVisible()) {
            throw new IllegalStateException("Selecting Frames did not switch to the Frames UI stack");
        }
        settings.guiStyle.setValue(settings.centralGuiStyle);
        if (!modeController.isShowingCentral()
                || ClientSettings.INSTANCE.getActiveStack() != frameManager
                || !central.isVisible() || frames.isVisible()) {
            throw new IllegalStateException("Selecting Central did not restore the Central UI stack");
        }
        System.out.println("GUI mode switching passed.");
    }

    private static void verifyFramesMiscPanels(java.util.List<Frame> frames,
            OriginalUiInputAdapter input, ClickGuiFrameManager frameManager, ClickGuiMainFrame central)
            throws ReflectiveOperationException {
        ClientSettings.INSTANCE.switchFrameStack(ClientSettings.mainStack);
        input.setActiveFrames(frames);
        try {
            OnlineFriendsFrame friends = ClientSettings.getFrame(OnlineFriendsFrame.class);
            ProfilesSettingsFrame profiles = ClientSettings.getFrame(ProfilesSettingsFrame.class);
            FrameMacros macros = ClientSettings.getFrame(FrameMacros.class);
            ClientSettingsSearchFrame searchFrame =
                    ClientSettings.getFrame(ClientSettingsSearchFrame.class);

            verifyFramesTextGuiPlaceholder(input);
            verifyFramesMiscPanel(friends, frames, searchFrame, input, "Friends");
            verifyFramesMinecraftFriendAdding(friends, input);
            verifyFramesMiscPanel(profiles, frames, searchFrame, input, "Profiles");
            verifyProfileCreation(profiles, input);
            verifyFramesMiscPanel(macros, frames, searchFrame, input, "Macros");
            if (profiles.getProfileList().getChildren().isEmpty()) {
                throw new IllegalStateException("The standalone Profiles frame has no demo profile rows");
            }
            System.out.println("Frames Friends, Profiles, and Macros panels rendered.");
        } finally {
            ClientSettings.INSTANCE.switchFrameStack(frameManager);
            input.setActiveFrame(central);
        }
        verifyProfileCreation(ClientSettings.getFrame(ProfilesSettingsFrame.class), input);
    }

    private static void verifyCentralPanelDragging(ClickGuiFrameManager frameManager,
            ClickGuiMainFrame central, OriginalUiInputAdapter input) throws ReflectiveOperationException {
        double originalX = central.G$src$D$1b2f02a();
        double originalY = central.n();
        double startX = originalX + 300.0;
        double startY = originalY + 5.0;
        double pointerScale = 2.0 * Vape.INSTANCE.getClientSettings().getGuiScaleFactor();
        try {
            input.updateWindowMetrics(960, 600, 960, 600);
            frameManager.showLayer(ClickGuiLayer.MAIN);
            frameManager.A();
            input.setActiveFrame(central);
            if (!central.G(startX, startY)
                    || !central.getHeader().D((int)startX, (int)startY)) {
                throw new IllegalStateException("Central drag probe did not select an empty header region");
            }
            input.onCursorPosition(startX * pointerScale, startY * pointerScale);
            input.onMouseButton(0, org.lwjgl.glfw.GLFW.GLFW_PRESS);
            input.onCursorPosition((startX + 35.0) * pointerScale, (startY + 24.0) * pointerScale);
            input.renderFrame(central);
            if (central.G$src$D$1b2f02a() == originalX && central.n() == originalY) {
                throw new IllegalStateException("Dragging the Central GUI header did not move its panel: "
                        + central.G$src$D$1b2f02a() + "," + central.n());
            }
            double draggedX = central.G$src$D$1b2f02a();
            double draggedY = central.n();
            input.onMouseButton(0, org.lwjgl.glfw.GLFW.GLFW_RELEASE);
            for (int i = 0; i < 5; i++) {
                frameManager.A();
                input.setActiveFrame(central);
                input.renderFrame(central);
            }
            if (central.G$src$D$1b2f02a() != draggedX || central.n() != draggedY) {
                throw new IllegalStateException("The Central GUI panel returned after dragging from "
                        + draggedX + "," + draggedY + " to "
                        + central.G$src$D$1b2f02a() + "," + central.n());
            }
        } finally {
            central.M(originalX, originalY);
            input.setActiveFrame(central);
        }
        System.out.println("Central GUI panel dragging passed.");
    }

    private static void verifyFramesMiscPanel(Frame frame, java.util.List<Frame> frames,
            ClientSettingsSearchFrame searchFrame, OriginalUiInputAdapter input, String name) {
        if (frame == null || !frames.contains(frame) || !ClientSettings.mainStack.Y().contains(frame)) {
            throw new IllegalStateException("The Frames " + name + " panel was not registered");
        }
        if (frame.getChildren().size() < 2) {
            throw new IllegalStateException("The Frames " + name + " panel has no visible UI content");
        }
        FrameNavigationButtonComponent button = findFrameNavigationButton(searchFrame, name);
        if (button == null) {
            throw new IllegalStateException("The Frames Misc menu is missing its " + name + " control");
        }
        button.dispatchPrimaryClick();
        if (!frame.isVisible()) {
            throw new IllegalStateException("The Frames " + name + " control did not open its panel");
        }
        input.renderFrame(frame);
        if (!frame.isVisible() || frame.A() <= 0.0 || frame.L() <= 0.0) {
            throw new IllegalStateException("The Frames " + name + " panel did not render");
        }
        frame.t(false, false);
    }

    private static void verifyFramesTextGuiPlaceholder(OriginalUiInputAdapter input) {
        gg.vape.module.none.TextGuiSettingsFrame textGui =
                ClientSettings.getFrame(gg.vape.module.none.TextGuiSettingsFrame.class);
        if (textGui.isShowDisabledOverlay()
                || !textGui.isHeaderBackgroundWhenFrameBackgroundDisabled()) {
            throw new IllegalStateException(
                    "The Text GUI frame must hide its full-frame background while retaining its header background");
        }
        gg.vape.ui.click.frame.impl.TextGuiOverlayComponent overlay =
                textGui.K$src$Lgg_vape_ui_click_frame_impl_TextGuiOverlayCompo$1shgn4i();
        verifyListValueHoverClears();
        boolean originalInputEnabled = ClientSettings.INSTANCE.isInputEnabled();
        ClientSettings.INSTANCE.switchFrameStack(ClientSettings.mainStack);
        try {
            ClientSettings.INSTANCE.setInputEnabled(false);
            input.renderFrames(ClientSettings.mainStack.Y());
            double previewHeight = overlay.C();
            if (gg.vape.ui.click.frame.impl.hud.HudModuleConfigFrameBase.isHudEditorContext()) {
                throw new IllegalStateException("Frames Text GUI placeholder probe unexpectedly entered HUD editor context");
            }
            ClientSettings.INSTANCE.setInputEnabled(true);
            double normalHeight = overlay.C();
            if (previewHeight <= normalHeight) {
                throw new IllegalStateException("Frames Text GUI placeholder modules are not retained outside the Overlays menu");
            }
        } finally {
            ClientSettings.INSTANCE.setInputEnabled(originalInputEnabled);
        }
        System.out.println("Frames Text GUI placeholder preview passed.");
    }

    private static void verifyListValueHoverClears() {
        gg.vape.ui.click.component.value.AbstractListValueComponent component =
                new gg.vape.ui.click.component.value.AbstractListValueComponent() { };
        component.setHovered(true);
        component.F();
        component.setHovered(false);
        component.u();
        if (component.isHovered()) {
            throw new IllegalStateException("A list-value control remained hovered after the pointer left it");
        }
    }

    private static void verifyFramesMinecraftFriendAdding(OnlineFriendsFrame frame,
            OriginalUiInputAdapter input) throws ReflectiveOperationException {
        String probeName = "VapeProbeFriend";
        Vape.INSTANCE.getFriendManager().removeFriend(
                Vape.INSTANCE.getFriendManager().getFriendsByName(probeName).stream().findFirst().orElse(null));
        frame.t(true, false);
        input.setActiveFrame(frame);
        input.renderFrames(ClientSettings.mainStack.Y());
        GuiComponent rightModeButton = frame.getModeToggle().getChildren().get(1);
        moveToComponent(input, rightModeButton, 960, 600, 960, 600);
        input.onMouseButton(0, org.lwjgl.glfw.GLFW.GLFW_PRESS);
        input.onMouseButton(0, org.lwjgl.glfw.GLFW.GLFW_RELEASE);
        if (frame.getModeToggle().isLeftSelected()) {
            throw new IllegalStateException("Frames Friends toggle did not select Minecraft Friends (hovered="
                    + rightModeButton.isHovered() + ", activeStack="
                    + ClientSettings.INSTANCE.getActiveStack().getClass().getSimpleName()
                    + ", activeComponent=" + (ClientSettings.activeComponent == null
                            ? "null" : ClientSettings.activeComponent.getClass().getSimpleName()) + ")");
        }
        input.setActiveFrame(frame);
        input.renderFrames(ClientSettings.mainStack.Y());
        java.lang.reflect.Field popupField = OnlineFriendsFrame.class.getDeclaredField("friendManagementPopup");
        popupField.setAccessible(true);
        gg.vape.ui.click.frame.PopupFrame popup =
                (gg.vape.ui.click.frame.PopupFrame) popupField.get(frame);
        if (popup == null || !popup.isVisible()) {
            throw new IllegalStateException("Selecting Minecraft Friends did not open the add-friend panel");
        }
        GuiComponent usernameComponent = findComponent(
                popup.getPopupContentComponent(),
                CompactTextInputComponent.class);
        CompactTextInputComponent usernameInput = usernameComponent instanceof CompactTextInputComponent
                ? (CompactTextInputComponent) usernameComponent : null;
        if (usernameInput == null || !usernameInput.isVisible()) {
            throw new IllegalStateException("Minecraft Friends popup has no visible username input");
        }
        moveToComponent(input, usernameInput, 960, 600, 960, 600);
        input.onMouseButton(0, org.lwjgl.glfw.GLFW.GLFW_PRESS);
        input.onMouseButton(0, org.lwjgl.glfw.GLFW.GLFW_RELEASE);
        for (int codepoint : probeName.codePoints().toArray()) {
            input.onCharacter(codepoint);
        }
        input.onKey(org.lwjgl.glfw.GLFW.GLFW_KEY_ENTER, org.lwjgl.glfw.GLFW.GLFW_PRESS);
        input.onKey(org.lwjgl.glfw.GLFW.GLFW_KEY_ENTER, org.lwjgl.glfw.GLFW.GLFW_RELEASE);
        if (Vape.INSTANCE.getFriendManager().getFriendsByName(probeName).isEmpty()) {
            throw new IllegalStateException("Submitting a Minecraft username did not add a friend in Frames");
        }
        Vape.INSTANCE.getFriendManager().removeFriend(
                Vape.INSTANCE.getFriendManager().getFriendsByName(probeName).get(0));
        frame.getModeToggle().setLeftSelected(true);
        frame.t(false, false);
        System.out.println("Frames Minecraft Friends add flow passed.");
    }

    private static void verifyProfileCreation(ProfilesSettingsFrame profiles,
            OriginalUiInputAdapter input) {
        ProfileCreateActionButtonComponent createButton =
                (ProfileCreateActionButtonComponent) profiles.getCreatePanel().getChildren().get(0);
        gg.vape.config.Profile originalProfile = Vape.INSTANCE.getProfilesManager().getActiveProfile();
        profiles.t(true, false);
        input.renderFrame(profiles);
        createButton.dispatchPrimaryClick();
        if (profiles.getActivePopup() == null
                || !Vape.INSTANCE.getProfilesManager().getActiveProfile().isDraft()) {
            throw new IllegalStateException("Create new did not open a draft profile editor");
        }
        profiles.closePopupAndDiscardDraft();
        if (Vape.INSTANCE.getProfilesManager().getActiveProfile() != originalProfile) {
            throw new IllegalStateException("Canceling profile creation did not restore the active profile");
        }
        profiles.t(false, false);
        System.out.println("Profiles Create new draft flow passed.");
    }

    private static FrameNavigationButtonComponent findFrameNavigationButton(GuiComponent component, String name) {
        if (component instanceof FrameNavigationButtonComponent) {
            FrameNavigationButtonComponent button = (FrameNavigationButtonComponent)component;
            if (name.equals(button.N$src$Ljava_lang_String_$wy122q())) {
                return button;
            }
        }
        for (GuiComponent child : component.getChildren()) {
            FrameNavigationButtonComponent button = findFrameNavigationButton(child, name);
            if (button != null) {
                return button;
            }
        }
        return null;
    }

    private static void verifyFramesSettingsNavigation(java.util.List<Frame> frames,
            OriginalUiInputAdapter input) throws ReflectiveOperationException {
        ClientSettingsSearchFrame searchFrame = ClientSettings.getFrame(ClientSettingsSearchFrame.class);
        ClientSettingsFrame settingsFrame = ClientSettings.getFrame(ClientSettingsFrame.class);
        double searchHomeX = searchFrame.G$src$D$1b2f02a();
        double searchHomeY = searchFrame.n();
        new ClientSettingsSearchFrameHeaderSettingsToggleClickHandler(searchFrame.getHeader()).onPrimaryClick();
        if (!settingsFrame.isVisible()) {
            throw new IllegalStateException("The Frames menu Settings button did not open Settings");
        }
        input.renderFrames(frames);
        getSettingsHeaderButton(settingsFrame, "closeButton").dispatchPrimaryClick();
        input.renderFrames(frames);
        if (settingsFrame.isVisible() || !searchFrame.isVisible()) {
            throw new IllegalStateException("Closing Frames Settings with X did not return to the main menu");
        }
        if (Math.abs(searchFrame.G$src$D$1b2f02a() - searchHomeX) > 0.5
                || Math.abs(searchFrame.n() - searchHomeY) > 0.5) {
            throw new IllegalStateException("Closing Frames Settings did not restore the search frame's position");
        }

        new ClientSettingsSearchFrameHeaderSettingsToggleClickHandler(searchFrame.getHeader()).onPrimaryClick();
        input.renderFrames(frames);
        getSettingsHeaderButton(settingsFrame, "backButton").dispatchPrimaryClick();
        input.renderFrames(frames);
        if (settingsFrame.isVisible() || !searchFrame.isVisible()) {
            throw new IllegalStateException("Closing Frames Settings with Back did not return to the main menu");
        }
        if (Math.abs(searchFrame.G$src$D$1b2f02a() - searchHomeX) > 0.5
                || Math.abs(searchFrame.n() - searchHomeY) > 0.5) {
            throw new IllegalStateException("Closing Frames Settings with Back did not restore the search frame's position");
        }
        searchFrame.t(true, false);
        settingsFrame.t(false, false);
        searchFrame.t(true, false);
        input.renderFrames(frames);
        System.out.println("Frames Settings X and Back navigation passed.");
    }

    private static void verifyFramesOverlayMenu(java.util.List<Frame> frames, OriginalUiInputAdapter input)
            throws InterruptedException, IOException {
        ClientSettingsSearchFrame searchFrame = ClientSettings.getFrame(ClientSettingsSearchFrame.class);
        QuickActionsFrame overlaysFrame = ClientSettings.getFrame(QuickActionsFrame.class);
        ClickGuiQuickActionsComponent quickActions =
                (ClickGuiQuickActionsComponent)findComponent(searchFrame, ClickGuiQuickActionsComponent.class);
        if (quickActions == null || overlaysFrame == null) {
            throw new IllegalStateException("Frames menu is missing its Overlays control or popup");
        }
        java.util.List<Frame> activeFrames = ClientSettings.INSTANCE.getActiveStack().Y();
        input.setActiveFrames(activeFrames);
        input.renderFrames(activeFrames);
        quickActions.b$src$Lgg_vape_ui_click_component_IconButtonComponent_$1sg98rj().dispatchPrimaryClick();
        ClientSettings.INSTANCE.processPendingFrame(new EventPreRenderTick(0.0f));
        long openDeadline = System.nanoTime() + 400_000_000L;
        while (System.nanoTime() < openDeadline) {
            input.renderFrames(activeFrames);
            Thread.sleep(16L);
        }
        long rowCount = overlaysFrame.getChildren().stream()
                .filter(component -> component instanceof QuickActionRowComponent)
                .count();
        if (!overlaysFrame.isVisible() || rowCount != 6
                || overlaysFrame.getChildren().stream().filter(component -> component instanceof QuickActionRowComponent)
                        .anyMatch(component -> !component.isVisible()
                                || component.A() <= 0.0 || component.L() <= 0.0)) {
            throw new IllegalStateException("Frames Overlays popup did not render all six toggle rows");
        }
        GuiRenderPrimitives.D();
        capture("original-ui-frames-overlays.png");
        overlaysFrame.setVisible(false);
        overlaysFrame.setTransitionState(0);
        input.renderFrames(activeFrames);
        input.setActiveFrames(frames);
        System.out.println("Frames Overlays popup rows rendered.");
    }

    private static void verifyOnlineConnectionBackdropDismissal(java.util.List<Frame> frames,
            OriginalUiInputAdapter input) {
        OnlineConnectionSettingsFrame onlineFrame = OnlineConnectionSettingsFrame.getInstance();
        onlineFrame.e(false);
        input.setActiveFrames(frames);
        if (!ClientSettings.INSTANCE.getActiveStack().Y().contains(onlineFrame)) {
            throw new IllegalStateException("Opening Vape Online did not add its frame to the active stack");
        }
        input.onCursorPosition(400.0, 400.0);
        input.onMouseButton(0, org.lwjgl.glfw.GLFW.GLFW_PRESS);
        input.onMouseButton(0, org.lwjgl.glfw.GLFW.GLFW_RELEASE);
        if (!ClientSettings.INSTANCE.getActiveStack().Y().contains(onlineFrame)) {
            throw new IllegalStateException("The original Vape Online backdrop unexpectedly dismissed the frame");
        }
        ClientSettings.INSTANCE.getActiveStack().m(onlineFrame);
        System.out.println("Vape Online original backdrop behavior passed.");
    }

    private static void verifyFramesModuleSearchAndLegitMenu(java.util.List<Frame> frames,
            OriginalUiInputAdapter input) throws IOException, InterruptedException, ReflectiveOperationException {
        ModuleSearchFrame searchFrame = ClientSettings.moduleSearchFrame;
        if (searchFrame == null || !frames.contains(searchFrame)
                || !searchFrame.isVisible()) {
            throw new IllegalStateException("The Frames floating search menu was not initialized");
        }
        ModuleSearchFrameHeader header =
                searchFrame.getHeader();
        IconButtonComponent legitButton = header.getLegitModeButton();
        input.renderFrames(frames);
        if (!legitButton.isVisible()) {
            throw new IllegalStateException("The floating search menu is missing its Legit switch");
        }
        moveToComponent(input, legitButton, 960, 600, 960, 600);
        input.onMouseButton(0, org.lwjgl.glfw.GLFW.GLFW_PRESS);
        input.onMouseButton(0, org.lwjgl.glfw.GLFW.GLFW_RELEASE);
        if (ClientSettings.INSTANCE.getActiveStack() != ClientSettings.hudEditorStack) {
            throw new IllegalStateException("The search menu Legit switch did not open the Legit modules UI");
        }
        java.util.List<Frame> legitFrames = ClientSettings.hudEditorStack.Y();
        input.setActiveFrames(legitFrames);
        input.renderFrames(ClientSettings.mainStack.Y());
        input.renderFrames(legitFrames);
        if (Math.abs(header.getComponentWidth() - 22.0) > 0.5
                || Math.abs(searchFrame.getComponentWidth() - 22.0) > 0.5
                || header.getSearchInput().isVisible()) {
            throw new IllegalStateException("Opening the Legit modules UI did not collapse its floating search bar"
                    + " (header=" + header.getComponentWidth() + ", frame=" + searchFrame.getComponentWidth()
                    + ", inputVisible=" + header.getSearchInput().isVisible() + ")");
        }
        HudModuleSelectorFrame selector = ClientSettings.getFrame(HudModuleSelectorFrame.class);
        HudModuleListPanel moduleList = ClientSettings.getFrame(HudModuleListPanel.class);
        if (selector == null || moduleList == null || !selector.isVisible()
                || !moduleList.isVisible()) {
            throw new IllegalStateException("The Legit modules UI did not render its selector and module list");
        }
        HudEditorReturnToMainLayerFrame returnFrame =
                ClientSettings.getFrame(HudEditorReturnToMainLayerFrame.class);
        if (returnFrame == null
                || Math.abs(returnFrame.getComponentWidth() - 22.0) > 0.5
                || Math.abs(returnFrame.getHeader().getComponentWidth() - 22.0) > 0.5) {
            throw new IllegalStateException("The Legit return-control frame did not fit its 22px icon header"
                    + " (frame=" + (returnFrame == null ? "missing" : returnFrame.getComponentWidth())
                    + ", header=" + (returnFrame == null ? "missing"
                            : returnFrame.getHeader().getComponentWidth()) + ")");
        }
        IconButtonComponent returnButton = returnFrame.getHeader().getReturnButton();
        double returnButtonCenterX = returnButton.getX() + returnButton.getComponentWidth() / 2.0;
        double returnButtonCenterY = returnButton.getY() + returnButton.getRenderedHeight() / 2.0;
        double returnFrameCenterX = returnFrame.getX() + returnFrame.getComponentWidth() / 2.0;
        double returnFrameCenterY = returnFrame.getY() + returnFrame.getRenderedHeight() / 2.0;
        if (Math.abs(returnButton.getComponentWidth() - 20.0) > 0.5
                || Math.abs(returnButton.getRenderedHeight() - 16.0) > 0.5
                || Math.abs(returnButtonCenterX - returnFrameCenterX) > 0.01
                || Math.abs(returnButtonCenterY - returnFrameCenterY) > 0.01) {
            throw new IllegalStateException("The Legit return icon is not centered in its inset frame bounds"
                    + " (frame=" + returnFrame.getX() + "," + returnFrame.getY() + ","
                    + returnFrame.getComponentWidth() + "," + returnFrame.getRenderedHeight()
                    + "; button=" + returnButton.getX() + "," + returnButton.getY() + ","
                    + returnButton.getComponentWidth() + "," + returnButton.getRenderedHeight()
                    + "; centers=" + returnFrameCenterX + "," + returnFrameCenterY + " vs "
                    + returnButtonCenterX + "," + returnButtonCenterY + ")");
        }
        double stableReturnButtonX = returnButton.getX();
        double stableReturnButtonY = returnButton.getY();
        for (int i = 0; i < 3; i++) {
            input.renderFrames(legitFrames);
            if (Math.abs(returnButton.getX() - stableReturnButtonX) > 0.01
                    || Math.abs(returnButton.getY() - stableReturnButtonY) > 0.01) {
                throw new IllegalStateException("The Legit return icon shifted between Frames renders");
            }
        }
        boolean foundNormalHud = false;
        for (GuiComponent child : moduleList.getChildren()) {
            if (child instanceof gg.vape.ui.click.frame.impl.hud.HudModuleListEntry
                    && ((gg.vape.ui.click.frame.impl.hud.HudModuleListEntry)child).getModule()
                            instanceof gg.vape.module.render.hud.KeystrokesHudModule) {
                foundNormalHud = true;
                break;
            }
        }
        if (!foundNormalHud) {
            throw new IllegalStateException("The Legit modules list did not render a normal HUD module");
        }
        gg.vape.ui.click.frame.impl.hud.HudModuleConfigFrame legitSettings =
                ClientSettings.getFrame(gg.vape.ui.click.frame.impl.hud.HudModuleConfigFrame.class);
        if (legitSettings == null || !legitFrames.contains(legitSettings)) {
            throw new IllegalStateException("The Legit settings frame is missing from its active stack");
        }
        gg.vape.ui.click.frame.impl.hud.HudModuleSelectorHeaderComponent selectorHeader =
                (gg.vape.ui.click.frame.impl.hud.HudModuleSelectorHeaderComponent)
                        selector.j$src$Lgg_vape_ui_click_frame_FrameHeaderComponent_$175vsfc();
        Field settingsButtonField =
                gg.vape.ui.click.frame.impl.hud.HudModuleSelectorHeaderComponent.class
                        .getDeclaredField("settingsButton");
        settingsButtonField.setAccessible(true);
        IconButtonComponent settingsButton = (IconButtonComponent)settingsButtonField.get(selectorHeader);
        moveToComponent(input, settingsButton, 960, 600, 960, 600);
        input.onMouseButton(0, org.lwjgl.glfw.GLFW.GLFW_PRESS);
        input.onMouseButton(0, org.lwjgl.glfw.GLFW.GLFW_RELEASE);
        for (int i = 0; i < 20; i++) {
            input.renderFrames(legitFrames);
            Thread.sleep(16L);
        }
        GuiRenderPrimitives.D();
        capture("original-ui-legit-settings.png");
        GuiRenderPrimitives.Y();
        GuiComponent emptySettingsLabel = findComponent(legitSettings,
                gg.vape.ui.click.component.SimpleTextLabelComponent.class);
        if (!legitSettings.isVisible()
                || legitFrames.indexOf(legitSettings) != legitFrames.size() - 1
                || !"Settings".equals(legitSettings.getName())
                || emptySettingsLabel == null
                || !"No settings yet".equals(
                        ((gg.vape.ui.click.component.SimpleTextLabelComponent)emptySettingsLabel).getText())) {
            throw new IllegalStateException("The Legit menu Settings button did not display its settings panel");
        }
        legitSettings.setVisible(false);
        moveToComponent(input, returnFrame.getHeader().getReturnButton(), 960, 600, 960, 600);
        input.onMouseButton(0, org.lwjgl.glfw.GLFW.GLFW_PRESS);
        input.onMouseButton(0, org.lwjgl.glfw.GLFW.GLFW_RELEASE);
        if (ClientSettings.INSTANCE.getActiveStack() != ClientSettings.mainStack) {
            throw new IllegalStateException("The Legit modules return control did not restore the Frames menu");
        }
        ModeSelection originalSearchStyle = (ModeSelection)ClientSettings.INSTANCE.searchBarStyle.getValue();
        try {
            ClientSettingsSearchFrame integratedSearchMenu =
                    ClientSettings.getFrame(ClientSettingsSearchFrame.class);
            ClientSettingsSearchFrameHeader integratedHeader = integratedSearchMenu.getHeader();
            if (Math.abs(integratedSearchMenu.getComponentWidth() - integratedSearchMenu.A()) > 0.5) {
                throw new IllegalStateException("The integrated search frame semantic width differs from its fixed width");
            }
            IconButtonComponent integratedLegitButton = integratedHeader.getLegitButton();
            ModuleSearchFrameHeader searchHeader =
                    searchFrame.getHeader();
            IconButtonComponent centeredLegitButton =
                    searchHeader.getLegitModeButton();
            double screenCenterX =
                    Minecraft.J() / (4.0 * Vape.INSTANCE.getClientSettings().getGuiScaleFactor());
            ClientSettings.INSTANCE.searchBarStyle.setValue(ClientSettings.INSTANCE.noSearchBarMode);
            integratedHeader.setSearchFocused(false);
            integratedHeader.getSearchInput().clearFocus();
            input.setActiveFrames(frames);
            input.renderFrames(frames);
            if (!searchFrame.isVisible() || !centeredLegitButton.isVisible()
                    || integratedLegitButton.isVisible()
                    || Math.abs(searchFrame.G$src$D$1b2f02a() + searchFrame.A() / 2.0 - screenCenterX) > 0.5) {
                throw new IllegalStateException("The no-search Legit control did not use the centered original search frame: frame="
                        + searchFrame.isVisible() + " at " + searchFrame.G$src$D$1b2f02a() + " width="
                        + searchFrame.A() + ", button=" + centeredLegitButton.isVisible()
                        + ", inline=" + integratedLegitButton.isVisible() + ", center=" + screenCenterX);
            }
            moveToComponent(input, centeredLegitButton, 960, 600, 960, 600);
            input.onMouseButton(0, org.lwjgl.glfw.GLFW.GLFW_PRESS);
            input.onMouseButton(0, org.lwjgl.glfw.GLFW.GLFW_RELEASE);
            if (ClientSettings.INSTANCE.getActiveStack() != ClientSettings.hudEditorStack) {
                throw new IllegalStateException("The centered no-search Legit control did not open the Legit modules UI");
            }
            input.setActiveFrames(ClientSettings.hudEditorStack.Y());
            input.renderFrames(ClientSettings.hudEditorStack.Y());
            moveToComponent(input, returnFrame.getHeader().getReturnButton(), 960, 600, 960, 600);
            input.onMouseButton(0, org.lwjgl.glfw.GLFW.GLFW_PRESS);
            input.onMouseButton(0, org.lwjgl.glfw.GLFW.GLFW_RELEASE);
            if (ClientSettings.INSTANCE.getActiveStack() != ClientSettings.mainStack) {
                throw new IllegalStateException("The centered no-search Legit return control did not restore the Frames menu");
            }

            ClientSettings.INSTANCE.searchBarStyle.setValue(ClientSettings.INSTANCE.integratedSearchBarMode);
            integratedHeader.setSearchFocused(false);
            integratedHeader.getSearchInput().clearFocus();
            input.setActiveFrames(frames);
            input.renderFrames(frames);
            if (!searchFrame.isVisible() || !centeredLegitButton.isVisible()
                    || integratedLegitButton.isVisible()
                    || Math.abs(searchFrame.G$src$D$1b2f02a() + searchFrame.A() / 2.0 - screenCenterX) > 0.5) {
                throw new IllegalStateException("Integrated search without an open field did not use the centered original search frame");
            }
            IconButtonComponent searchButton = integratedHeader.getSearchFocusButton();
            moveToComponent(input, searchButton, 960, 600, 960, 600);
            input.onMouseButton(0, org.lwjgl.glfw.GLFW.GLFW_PRESS);
            input.onMouseButton(0, org.lwjgl.glfw.GLFW.GLFW_RELEASE);
            input.renderFrames(frames);
            if (!integratedHeader.isSearchFocused()) {
                throw new IllegalStateException("Clicking Integrated search did not focus its input");
            }
            if (!searchFrame.isVisible() || !centeredLegitButton.isVisible()
                    || integratedLegitButton.isVisible()
                    || Math.abs(searchFrame.G$src$D$1b2f02a() + searchFrame.A() / 2.0 - screenCenterX) > 0.5) {
                throw new IllegalStateException("Focused integrated search moved the centered Legit control: "
                        + "moduleFrame=" + searchFrame.isVisible() + ", inline="
                        + integratedLegitButton.isVisible() + ", centered="
                        + centeredLegitButton.isVisible());
            }
            GuiComponent integratedSearchInput = integratedHeader.getSearchInput();
            double expectedSearchInputWidth = integratedHeader.getComponentWidth() - 33.5;
            if (Math.abs(integratedSearchInput.getComponentWidth() - expectedSearchInputWidth) > 0.5) {
                throw new IllegalStateException("The integrated search field did not use the full header width"
                        + " (expected=" + expectedSearchInputWidth + ", actual="
                        + integratedSearchInput.getComponentWidth() + ")");
            }
            double searchInputX = integratedSearchInput.G$src$D$1b2f02a();
            double searchInputY = integratedSearchInput.n();
            double searchInputWidth = integratedSearchInput.A();
            double searchFrameX = integratedSearchMenu.G$src$D$1b2f02a();
            double searchFrameY = integratedSearchMenu.n();
            input.onCharacter('s');
            for (int i = 0; i < 10; i++) {
                input.renderFrames(frames);
            }
            if (!integratedHeader.isSearchFocused()
                    || !integratedSearchInput.isVisible()
                    || !"s".equals(integratedHeader.getSearchInput().getText())
                    || Math.abs(integratedSearchInput.G$src$D$1b2f02a() - searchInputX) > 0.5
                    || Math.abs(integratedSearchInput.n() - searchInputY) > 0.5
                    || Math.abs(integratedSearchInput.A() - searchInputWidth) > 0.5
                    || Math.abs(integratedSearchMenu.G$src$D$1b2f02a() - searchFrameX) > 0.5
                    || Math.abs(integratedSearchMenu.n() - searchFrameY) > 0.5
                    || !searchFrame.isVisible()
                    || !centeredLegitButton.isVisible()) {
                throw new IllegalStateException("Typing in integrated search changed its focused field or moved the centered Legit control");
            }
            integratedHeader.getSearchInput().clearFocus();
            integratedHeader.getSearchInput().setText("");
            ClientSettings.getFrame(ClientSettingsSearchFrame.class).rebuildContent();
            moveToComponent(input, centeredLegitButton, 960, 600, 960, 600);
            input.onMouseButton(0, org.lwjgl.glfw.GLFW.GLFW_PRESS);
            input.onMouseButton(0, org.lwjgl.glfw.GLFW.GLFW_RELEASE);
            if (ClientSettings.INSTANCE.getActiveStack() != ClientSettings.hudEditorStack) {
                throw new IllegalStateException("The centered integrated Legit control did not open the Legit modules UI");
            }
            input.setActiveFrames(ClientSettings.hudEditorStack.Y());
            input.renderFrames(ClientSettings.hudEditorStack.Y());
            moveToComponent(input, returnFrame.getHeader().getReturnButton(), 960, 600, 960, 600);
            input.onMouseButton(0, org.lwjgl.glfw.GLFW.GLFW_PRESS);
            input.onMouseButton(0, org.lwjgl.glfw.GLFW.GLFW_RELEASE);
            if (ClientSettings.INSTANCE.getActiveStack() != ClientSettings.mainStack) {
                throw new IllegalStateException("The integrated Legit return control did not restore the Frames menu");
            }
            integratedHeader.getSearchInput().clearFocus();
            integratedHeader.setSearchFocused(false);
        } finally {
            ClientSettings.INSTANCE.searchBarStyle.setValue(originalSearchStyle);
            ClientSettings.INSTANCE.switchFrameStack(ClientSettings.mainStack);
        }
        input.setActiveFrames(frames);
        input.renderFrames(frames);
        double restoredSearchHeaderWidth = originalSearchStyle.equals(ClientSettings.INSTANCE.floatingSearchBarMode)
                ? 110.0
                : 22.0;
        if (Math.abs(searchFrame.getHeader().getComponentWidth() - restoredSearchHeaderWidth) > 0.5) {
            throw new IllegalStateException("Returning from the Legit modules UI did not restore the search header width");
        }
        System.out.println("Frames floating and integrated search/Legit navigation passed.");
    }

    private static InteractiveComponent getSettingsHeaderButton(Frame frame, String fieldName)
            throws ReflectiveOperationException {
        Object header = frame.getHeaderComponent();
        if (!(header instanceof SettingsFrameHeaderComponent)) {
            throw new IllegalStateException("Settings frame has no settings header");
        }
        Field field = SettingsFrameHeaderComponent.class.getDeclaredField(fieldName);
        field.setAccessible(true);
        return (InteractiveComponent)field.get(header);
    }

    private static GuiComponent findComponent(GuiComponent component, Class<?> componentType) {
        if (componentType.isInstance(component)) {
            return component;
        }
        for (GuiComponent child : component.getChildren()) {
            GuiComponent match = findComponent(child, componentType);
            if (match != null) {
                return match;
            }
        }
        return null;
    }

    private static void verifyPointerMappings(OriginalUiInputAdapter input) {
        assertPointer(input, 960, 600, 960, 600, 300.0, 200.0, 150, 100);
        assertPointer(input, 960, 600, 1920, 1200, 300.0, 200.0, 300, 200);
        assertPointer(input, 1200, 800, 1500, 1000, 600.0, 400.0, 375, 250);
    }

    private static void verifyCharacterInput(OriginalUiInputAdapter input) {
        GuiComponent previous = ClientSettings.activeComponent;
        SmallTextInputComponent focusedInput = new SmallTextInputComponent("Search");
        focusedInput.setText("ab");
        try {
            ClientSettings.activeComponent = focusedInput;
            input.onCharacter('x');
            if (!"abx".equals(focusedInput.getText())) {
                throw new IllegalStateException("GLFW character input was not inserted into the focused text field");
            }
            input.onKey(org.lwjgl.glfw.GLFW.GLFW_KEY_BACKSPACE, org.lwjgl.glfw.GLFW.GLFW_PRESS);
            if (!"ab".equals(focusedInput.getText())) {
                throw new IllegalStateException("GLFW Backspace input did not edit the focused text field");
            }
            input.onKey(org.lwjgl.glfw.GLFW.GLFW_KEY_BACKSPACE, org.lwjgl.glfw.GLFW.GLFW_RELEASE);
            focusedInput.setText("hello world");
            input.onKey(org.lwjgl.glfw.GLFW.GLFW_KEY_LEFT_CONTROL, org.lwjgl.glfw.GLFW.GLFW_PRESS);
            input.onKey(org.lwjgl.glfw.GLFW.GLFW_KEY_BACKSPACE, org.lwjgl.glfw.GLFW.GLFW_PRESS);
            input.onKey(org.lwjgl.glfw.GLFW.GLFW_KEY_BACKSPACE, org.lwjgl.glfw.GLFW.GLFW_RELEASE);
            input.onKey(org.lwjgl.glfw.GLFW.GLFW_KEY_LEFT_CONTROL, org.lwjgl.glfw.GLFW.GLFW_RELEASE);
            if (!"hello ".equals(focusedInput.getText())) {
                throw new IllegalStateException("Ctrl+Backspace did not delete the preceding word");
            }
            focusedInput.setText("delete all");
            input.onKey(org.lwjgl.glfw.GLFW.GLFW_KEY_LEFT_CONTROL, org.lwjgl.glfw.GLFW.GLFW_PRESS);
            input.onKey(org.lwjgl.glfw.GLFW.GLFW_KEY_A, org.lwjgl.glfw.GLFW.GLFW_PRESS);
            input.onKey(org.lwjgl.glfw.GLFW.GLFW_KEY_A, org.lwjgl.glfw.GLFW.GLFW_RELEASE);
            input.onKey(org.lwjgl.glfw.GLFW.GLFW_KEY_LEFT_CONTROL, org.lwjgl.glfw.GLFW.GLFW_RELEASE);
            input.onKey(org.lwjgl.glfw.GLFW.GLFW_KEY_BACKSPACE, org.lwjgl.glfw.GLFW.GLFW_PRESS);
            input.onKey(org.lwjgl.glfw.GLFW.GLFW_KEY_BACKSPACE, org.lwjgl.glfw.GLFW.GLFW_RELEASE);
            if (!focusedInput.getText().isEmpty()) {
                throw new IllegalStateException("Ctrl+A followed by Backspace did not clear the selected text");
            }
            focusedInput.setText("replace all");
            input.onKey(org.lwjgl.glfw.GLFW.GLFW_KEY_LEFT_CONTROL, org.lwjgl.glfw.GLFW.GLFW_PRESS);
            input.onKey(org.lwjgl.glfw.GLFW.GLFW_KEY_A, org.lwjgl.glfw.GLFW.GLFW_PRESS);
            input.onKey(org.lwjgl.glfw.GLFW.GLFW_KEY_A, org.lwjgl.glfw.GLFW.GLFW_RELEASE);
            input.onKey(org.lwjgl.glfw.GLFW.GLFW_KEY_LEFT_CONTROL, org.lwjgl.glfw.GLFW.GLFW_RELEASE);
            input.onCharacter('x');
            if (!"x".equals(focusedInput.getText())) {
                throw new IllegalStateException("Typing after Ctrl+A did not replace the selected text");
            }
        } finally {
            ClientSettings.activeComponent = previous;
        }
        System.out.println("Text entry and Backspace passed.");
    }

    private static void verifyNotifications(OriginalUiInputAdapter input) {
        gg.vape.notification.NotificationManager notifications = Vape.INSTANCE.getNotificationManager();
        if (notifications == null) {
            throw new IllegalStateException("The standalone notification manager was not initialized");
        }
        notifications.showInfo("Notification probe", "Toast rendering is connected", 5000L);
        if (notifications.getNotifications().isEmpty()) {
            throw new IllegalStateException("The standalone notification manager rejected a normal notification");
        }
        input.renderNotifications();
        gg.vape.notification.INotification notification = notifications.getNotifications().peek();
        if (notification == null) {
            throw new IllegalStateException("The standalone notification disappeared before it could be tested");
        }
        double toastX = notification.getCurrentX() + 3.0 + Minecraft.J() / 2.0;
        double toastY = notification.getCurrentY() + Minecraft.h() / 2.0;
        new gg.vape.ui.click.GuiMouseEvent(
                (int)(toastX + notification.getWidth() / 2.0),
                (int)(toastY + notification.getHeight() / 2.0),
                gg.vape.ui.click.MouseButton.LEFT_CLICK).fire();
        if (notification.getTargetX() != 5.0) {
            throw new IllegalStateException("Clicking a standalone notification did not dismiss it");
        }
        System.out.println("Original notification toast rendering passed.");
    }

    private static void verifyNumberSliderTextInput(ClickGuiFrameManager frameManager,
            OriginalUiInputAdapter input) throws InterruptedException {
        gg.vape.value.NumberValue value = Vape.INSTANCE.getPublicProfileSettings().volume;
        double originalValue = value.getValue();
        GuiComponent previousActiveComponent = ClientSettings.activeComponent;
        Frame testFrame = new Frame() {
            @Override
            public String getName() {
                return "Number input probe";
            }
        };
        gg.vape.ui.click.component.value.NumberSliderComponent slider =
                new gg.vape.ui.click.component.value.NumberSliderComponent(value);
        slider.setExplicitWidth(180.0);
        testFrame.setExplicitWidth(220.0);
        testFrame.M(650.0, 350.0);
        testFrame.h(slider, new Object[0]);
        testFrame.setVisible(true);
        frameManager.q(testFrame);
        try {
            input.setActiveFrames(frameManager.Y());
            input.renderFrames(frameManager.Y());
            gg.vape.ui.click.component.value.SliderInputHandle inputHandle =
                    (gg.vape.ui.click.component.value.SliderInputHandle)slider.getChildren().stream()
                            .filter(gg.vape.ui.click.component.value.SliderInputHandle.class::isInstance)
                            .findFirst()
                            .orElseThrow(() -> new IllegalStateException("Number slider has no text input handle"));
            moveToComponent(input, inputHandle, 960, 600, 960, 600);
            input.onMouseButton(0, org.lwjgl.glfw.GLFW.GLFW_PRESS);
            input.onMouseButton(0, org.lwjgl.glfw.GLFW.GLFW_RELEASE);
            if (ClientSettings.activeComponent != inputHandle) {
                throw new IllegalStateException("Clicking the number display did not focus its input handle");
            }
            if (!inputHandle.isEditing()) {
                throw new IllegalStateException("Clicking the number display did not immediately enter edit mode");
            }
            String originalText = inputHandle.getText();
            for (int i = 0; i < originalText.length(); i++) {
                input.onKey(org.lwjgl.glfw.GLFW.GLFW_KEY_BACKSPACE, org.lwjgl.glfw.GLFW.GLFW_PRESS);
            }
            input.onKey(org.lwjgl.glfw.GLFW.GLFW_KEY_BACKSPACE, org.lwjgl.glfw.GLFW.GLFW_RELEASE);
            input.onCharacter('4');
            input.onCharacter('2');
            input.onCharacter('x');
            input.onCharacter('E');
            if (!"42".equals(inputHandle.getText())) {
                throw new IllegalStateException("Number input accepted a character outside its allowed set");
            }
            input.onKey(org.lwjgl.glfw.GLFW.GLFW_KEY_ENTER, org.lwjgl.glfw.GLFW.GLFW_PRESS);
            input.onKey(org.lwjgl.glfw.GLFW.GLFW_KEY_ENTER, org.lwjgl.glfw.GLFW.GLFW_RELEASE);
            if (value.getValue() != 42.0) {
                throw new IllegalStateException("Typing into the number display did not update its setting");
            }

            inputHandle.setText("");
            ClientSettings.activeComponent = inputHandle;
            for (char character : "-1e-3".toCharArray()) {
                input.onCharacter(character);
            }
            if (!"-1e-3".equals(inputHandle.getText())) {
                throw new IllegalStateException("Number input did not accept scientific notation: text="
                        + inputHandle.getText() + ", active="
                        + (ClientSettings.activeComponent == null
                                ? "none" : ClientSettings.activeComponent.getClass().getSimpleName()));
            }
            input.onKey(org.lwjgl.glfw.GLFW.GLFW_KEY_ENTER, org.lwjgl.glfw.GLFW.GLFW_PRESS);
            input.onKey(org.lwjgl.glfw.GLFW.GLFW_KEY_ENTER, org.lwjgl.glfw.GLFW.GLFW_RELEASE);
            if (value.getValue() != -0.001) {
                throw new IllegalStateException("Number input did not submit scientific notation");
            }
        } finally {
            ClientSettings.activeComponent = previousActiveComponent;
            frameManager.m(testFrame);
            value.setValue(originalValue);
        }
        System.out.println("Number slider text input passed.");
    }

    private static void verifyBindCapture(OriginalUiInputAdapter input) throws InterruptedException {
        InertSampleMod module = new InertSampleMod();
        BindCaptureTask keyCapture = new BindCaptureTask(module.getBind()) {
            @Override
            public void onCaptureComplete() {
            }
        };
        keyCapture.run();
        Thread.sleep(30L);
        input.onKey(org.lwjgl.glfw.GLFW.GLFW_KEY_A, org.lwjgl.glfw.GLFW.GLFW_PRESS);
        waitForCapture(keyCapture);
        input.onKey(org.lwjgl.glfw.GLFW.GLFW_KEY_A, org.lwjgl.glfw.GLFW.GLFW_RELEASE);
        if (module.getBind().getBoundInputs().size() != 1 || module.getBind().getBoundInputs().get(0) != 65) {
            throw new IllegalStateException("GLFW key input was not captured as a module bind");
        }

        BindCaptureTask clearCapture = new BindCaptureTask(module.getBind()) {
            @Override
            public void onCaptureComplete() {
            }
        };
        clearCapture.run();
        Thread.sleep(30L);
        MouseInput.getState().setButtonState(0, true);
        waitForCapture(clearCapture);
        MouseInput.getState().setButtonState(0, false);
        if (!module.getBind().getBoundInputs().isEmpty()) {
            throw new IllegalStateException("Left-click bind clearing did not remove the module bind");
        }
        System.out.println("Module bind capture and clearing passed.");
    }

    private static void waitForCapture(BindCaptureTask captureTask) throws InterruptedException {
        long deadline = System.nanoTime() + 1_000_000_000L;
        while (captureTask.isCapturing() && System.nanoTime() < deadline) {
            Thread.sleep(5L);
        }
        if (captureTask.isCapturing()) {
            throw new IllegalStateException("Standalone bind capture did not complete");
        }
    }

    private static void assertPointer(OriginalUiInputAdapter input, int windowWidth, int windowHeight,
            int framebufferWidth, int framebufferHeight, double cursorX, double cursorY,
            int expectedUiX, int expectedUiY) {
        input.updateWindowMetrics(windowWidth, windowHeight, framebufferWidth, framebufferHeight);
        input.onCursorPosition(cursorX, cursorY);
        MousePosition actual = RenderUtils.h();
        if (actual.O != expectedUiX || actual.H != expectedUiY
                || Minecraft.J() != framebufferWidth || Minecraft.h() != framebufferHeight) {
            throw new IllegalStateException("Cursor mapping did not match framebuffer/UI metrics: "
                    + actual.O + "," + actual.H + " expected " + expectedUiX + "," + expectedUiY);
        }
    }

    private static void assertHoveredAtComponent(OriginalUiInputAdapter input, ClickGuiMainFrame frame,
            GuiComponent component, int windowWidth, int windowHeight,
            int framebufferWidth, int framebufferHeight) {
        input.updateWindowMetrics(windowWidth, windowHeight, framebufferWidth, framebufferHeight);
        moveToComponent(input, component, windowWidth, windowHeight, framebufferWidth, framebufferHeight);
        frame.J();
        if (!component.isHovered()) {
            throw new IllegalStateException("Pointer did not hover the component at the supplied display scale");
        }
    }

    private static void moveToComponent(OriginalUiInputAdapter input, GuiComponent component,
            int windowWidth, int windowHeight, int framebufferWidth, int framebufferHeight) {
        double renderScale = 2.0 * Vape.INSTANCE.getClientSettings().getGuiScaleFactor();
        double windowX = (component.G$src$D$1b2f02a() + component.A() / 2.0)
                * renderScale * windowWidth / framebufferWidth;
        double windowY = (component.n() + component.L() / 2.0)
                * renderScale * windowHeight / framebufferHeight;
        input.onCursorPosition(windowX, windowY);
    }

    private static int capture(String filename) throws IOException {
        int width = 960;
        int height = 600;
        GL11.glFinish();
        ByteBuffer pixels = MemoryUtil.memAlloc(width * height * 4);
        int changedPixels = 0;
        try {
            GL11.glReadPixels(0, 0, width, height, GL11.GL_RGBA, GL11.GL_UNSIGNED_BYTE, pixels);
            for (int i = 0; i < pixels.capacity(); i += 4) {
                if (Math.abs(Byte.toUnsignedInt(pixels.get(i)) - 20) > 2
                        || Math.abs(Byte.toUnsignedInt(pixels.get(i + 1)) - 20) > 2
                        || Math.abs(Byte.toUnsignedInt(pixels.get(i + 2)) - 26) > 2) {
                    changedPixels++;
                }
            }
            writeCapture(pixels, width, height, filename);
        } finally {
            MemoryUtil.memFree(pixels);
        }
        System.out.printf("%s pixels differing from background: %d%n", filename, changedPixels);
        return changedPixels;
    }

    private static void writeCapture(ByteBuffer pixels, int width, int height, String filename) throws IOException {
        BufferedImage image = new BufferedImage(width, height, BufferedImage.TYPE_INT_ARGB);
        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                int offset = ((height - 1 - y) * width + x) * 4;
                int red = Byte.toUnsignedInt(pixels.get(offset));
                int green = Byte.toUnsignedInt(pixels.get(offset + 1));
                int blue = Byte.toUnsignedInt(pixels.get(offset + 2));
                int alpha = Byte.toUnsignedInt(pixels.get(offset + 3));
                image.setRGB(x, y, (alpha << 24) | (red << 16) | (green << 8) | blue);
            }
        }
        File capture = new File("build/" + filename);
        capture.getParentFile().mkdirs();
        ImageIO.write(image, "png", capture);
        System.out.println("Framebuffer capture: " + capture.getAbsolutePath());
    }
}
