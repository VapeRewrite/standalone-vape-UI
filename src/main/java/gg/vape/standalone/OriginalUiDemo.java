package gg.vape.standalone;

import gg.vape.Vape;
import gg.vape.config.PublicProfileSettings;
import gg.vape.module.Category;
import gg.vape.module.none.ClientSettings;
import gg.vape.module.render.NameTags;
import gg.vape.ui.click.component.GlyphIconComponent;
import gg.vape.ui.click.component.GuiComponent;
import gg.vape.ui.click.component.GuiClickListener;
import gg.vape.ui.click.frame.Frame;
import gg.vape.ui.click.frame.impl.ModuleCategoryFrame;
import gg.vape.ui.click.frame.impl.hud.HudOverlaySelectorFrame;
import gg.vape.ui.click.frame.impl.main.ClickGuiLayer;
import gg.vape.ui.click.frame.impl.main.ClickGuiFrameManager;
import gg.vape.ui.click.frame.impl.main.ClickGuiMainFrame;
import gg.vape.utils.render.GuiRenderPrimitives;
import gg.vape.wrapper.impl.ForgeVersion;
import org.lwjgl.glfw.GLFWErrorCallback;
import org.lwjgl.glfw.GLFWCharCallback;
import org.lwjgl.glfw.GLFWCursorPosCallback;
import org.lwjgl.glfw.GLFWKeyCallback;
import org.lwjgl.glfw.GLFWMouseButtonCallback;
import org.lwjgl.glfw.GLFWScrollCallback;
import org.lwjgl.opengl.GL;
import org.lwjgl.opengl.GL11;
import org.lwjgl.system.MemoryUtil;
import java.util.ArrayList;
import java.util.List;

import static org.lwjgl.glfw.GLFW.*;
import gg.vape.event.impl.EventPreRenderTick;

public final class OriginalUiDemo {
    private OriginalUiDemo() {
    }

    public static void main(String[] args) throws ReflectiveOperationException {
        if (System.getProperty("vape.standalone.traceMouse") == null) {
            System.setProperty("vape.standalone.traceMouse", "true");
        }
        GLFWErrorCallback.createPrint(System.err).set();
        if (!glfwInit()) {
            throw new IllegalStateException("GLFW initialization failed");
        }

        long window = MemoryUtil.NULL;
        GLFWCharCallback characterCallback = null;
        GLFWCursorPosCallback cursorCallback = null;
        GLFWKeyCallback keyCallback = null;
        GLFWMouseButtonCallback mouseButtonCallback = null;
        GLFWScrollCallback scrollCallback = null;
        try {
            glfwDefaultWindowHints();
            glfwWindowHint(GLFW_VISIBLE, GLFW_TRUE);
            glfwWindowHint(GLFW_CONTEXT_VERSION_MAJOR, 3);
            glfwWindowHint(GLFW_CONTEXT_VERSION_MINOR, 2);
            glfwWindowHint(GLFW_OPENGL_PROFILE, GLFW_OPENGL_COMPAT_PROFILE);
            glfwWindowHint(GLFW_OPENGL_FORWARD_COMPAT, GLFW_FALSE);
            window = glfwCreateWindow(960, 600, "Vape original UI — Central", MemoryUtil.NULL, MemoryUtil.NULL);
            if (window == MemoryUtil.NULL) {
                throw new IllegalStateException("Could not create an OpenGL 3.2 compatibility context");
            }

            glfwMakeContextCurrent(window);
            glfwSwapInterval(1);
            GL.createCapabilities();
            System.out.println("OpenGL: " + GL11.glGetString(GL11.GL_VERSION));

            InertVape vape = new InertVape();
            ForgeVersion.gameVersion = ForgeVersion.MC_1_7_10.getProtocolVersion();
            vape.initializeDemoServices();
            vape.initializeRender();
            vape.getNotificationManager().showInfo(
                    "Standalone demo", "Original notifications are active", 5000L);

            ClickGuiFrameManager frameManager = new ClickGuiFrameManager();
            ClientSettings.clickGuiFrameManager = frameManager;
            frameManager.A();
            ClickGuiMainFrame central = frameManager.getMainFrame();
            central.M(35.0, 45.0);
            ModuleCategoryFrame renderCategory = new ModuleCategoryFrame(Category.RENDER);
            if (StandaloneUiDemoLayout.compactModuleRow(renderCategory, NameTags.class) == null) {
                throw new IllegalStateException("Could not locate the registered NameTags module row");
            }
            installSettingsClickGuard(central);
            List<Frame> frames = StandaloneUiFrameBootstrap.initialize(renderCategory);
            frameManager.q(renderCategory);
            OriginalUiInputAdapter input = new OriginalUiInputAdapter();

            PublicProfileSettings profileSettings = Vape.INSTANCE.getPublicProfileSettings();
            boolean startInFrames = args.length > 0 && args[0].equals("--frames");
            profileSettings.guiStyle.setValue(startInFrames
                    ? profileSettings.framesGuiStyle
                    : profileSettings.centralGuiStyle);
            frameManager.showLayer(ClickGuiLayer.MAIN);
            StandaloneUiModeController modeController = new StandaloneUiModeController(
                    profileSettings, frameManager, central, frames, input, window);
            boolean oneFrame = args.length > 0 && "--one-frame".equals(args[0]);
            oneFrame |= args.length > 1 && "--one-frame".equals(args[1]);
            syncWindowMetrics(window, input, central, frames);
            cursorCallback = GLFWCursorPosCallback.create((handle, x, y) -> {
                syncWindowMetrics(handle, input, central, frames);
                input.onCursorPosition(x, y);
            });
            characterCallback = GLFWCharCallback.create((handle, codepoint) -> input.onCharacter(codepoint));
            keyCallback = GLFWKeyCallback.create((handle, key, scancode, action, modifiers) ->
                    input.onKey(key, action));
            mouseButtonCallback = GLFWMouseButtonCallback.create(
                    (handle, button, action, modifiers) -> {
                        syncWindowMetrics(handle, input, central, frames);
                        input.onMouseButton(button, action);
                    });
            scrollCallback = GLFWScrollCallback.create((handle, xOffset, yOffset) -> {
                syncWindowMetrics(handle, input, central, frames);
                input.onScroll(yOffset);
            });
            glfwSetCursorPosCallback(window, cursorCallback);
            glfwSetCharCallback(window, characterCallback);
            glfwSetKeyCallback(window, keyCallback);
            glfwSetMouseButtonCallback(window, mouseButtonCallback);
            glfwSetScrollCallback(window, scrollCallback);
            double[] cursorX = new double[1];
            double[] cursorY = new double[1];
            glfwGetCursorPos(window, cursorX, cursorY);
            input.onCursorPosition(cursorX[0], cursorY[0]);
            while (!glfwWindowShouldClose(window)) {
                glfwPollEvents();
                ClientSettings.INSTANCE.processPendingFrame(new EventPreRenderTick(0.0f));
                if (!syncWindowMetrics(window, input, central, frames)) {
                    glfwWaitEventsTimeout(0.1);
                    continue;
                }
                frameManager.A();

                GL11.glClearColor(0.08f, 0.08f, 0.10f, 1.0f);
                GL11.glClear(GL11.GL_COLOR_BUFFER_BIT | GL11.GL_DEPTH_BUFFER_BIT);
                GuiRenderPrimitives.Y();
                if (modeController.isShowingCentral()) {
                    Frame centralLayer = getActiveCentralLayer(frameManager, central);
                    input.setActiveFrame(centralLayer);
                    input.renderFrame(centralLayer);
                    input.renderOverlayFrames(ClientSettings.INSTANCE.getActiveStack().Y());
                } else {
                    List<Frame> activeFrames = ClientSettings.INSTANCE.getActiveStack().Y();
                    input.setActiveFrames(activeFrames);
                    input.renderFrames(activeFrames);
                }
                input.renderNotifications();
                GuiRenderPrimitives.D();
                glfwSwapBuffers(window);
                if (oneFrame) {
                    glfwSetWindowShouldClose(window, true);
                }
            }
        } finally {
            if (window != MemoryUtil.NULL) {
                glfwDestroyWindow(window);
            }
            if (cursorCallback != null) {
                cursorCallback.free();
            }
            if (keyCallback != null) {
                keyCallback.free();
            }
            if (characterCallback != null) {
                characterCallback.free();
            }
            if (mouseButtonCallback != null) {
                mouseButtonCallback.free();
            }
            if (scrollCallback != null) {
                scrollCallback.free();
            }
            glfwTerminate();
            GLFWErrorCallback callback = glfwSetErrorCallback(null);
            if (callback != null) {
                callback.free();
            }
        }
    }

    private static Frame getActiveCentralLayer(ClickGuiFrameManager manager, ClickGuiMainFrame central) {
        HudOverlaySelectorFrame overlaySelector = manager.getOverlaySelector();
        return overlaySelector != null && overlaySelector.isVisible()
                ? overlaySelector
                : central;
    }

    public static void installSettingsClickGuard(ClickGuiMainFrame frame) {
        GlyphIconComponent settings = findSettingsIcon(frame);
        if (settings == null) {
            throw new IllegalStateException("Could not locate the original Settings control");
        }
        List<GuiClickListener> originalListeners = new ArrayList<>(settings.getClickListeners());
        if (originalListeners.isEmpty()) {
            throw new IllegalStateException("The original Settings control has no click listener");
        }
        settings.setClickListener(() -> {
            if (frame.getActiveOverlaySpec() != null
                    && "Settings".equals(frame.getActiveOverlaySpec().getTitle())) {
                return;
            }
            for (GuiClickListener listener : originalListeners) {
                listener.onPrimaryClick();
            }
        });
    }

    private static GlyphIconComponent findSettingsIcon(ClickGuiMainFrame frame) {
        for (GuiComponent component : frame.getHeader().getChildren()) {
            if (component instanceof GlyphIconComponent
                    && "newsettings".equals(((GlyphIconComponent)component).getIconResource())) {
                return (GlyphIconComponent)component;
            }
        }
        return null;
    }

    private static boolean syncWindowMetrics(long window, OriginalUiInputAdapter input,
            ClickGuiMainFrame central, List<Frame> frames) {
        int[] windowWidth = new int[1];
        int[] windowHeight = new int[1];
        int[] framebufferWidth = new int[1];
        int[] framebufferHeight = new int[1];
        glfwGetWindowSize(window, windowWidth, windowHeight);
        glfwGetFramebufferSize(window, framebufferWidth, framebufferHeight);
        if (windowWidth[0] <= 0 || windowHeight[0] <= 0
                || framebufferWidth[0] <= 0 || framebufferHeight[0] <= 0) {
            return false;
        }
        boolean resized = input.updateWindowMetrics(
                windowWidth[0], windowHeight[0], framebufferWidth[0], framebufferHeight[0]);
        GL11.glViewport(0, 0, framebufferWidth[0], framebufferHeight[0]);
        if (resized) {
            central.refreshLayoutAfterChildrenChange();
            for (Frame frame : frames) {
                frame.refreshLayoutAfterChildrenChange();
            }
            for (Frame frame : ClientSettings.INSTANCE.getActiveStack().Y()) {
                if (!frames.contains(frame)) {
                    frame.refreshLayoutAfterChildrenChange();
                }
            }
        }
        return true;
    }
}
