package gg.vape.standalone;

import gg.vape.config.PublicProfileSettings;
import gg.vape.module.none.ClientSettings;
import gg.vape.ui.click.frame.Frame;
import gg.vape.ui.click.frame.impl.main.ClickGuiFrameManager;
import gg.vape.ui.click.frame.impl.main.ClickGuiLayer;
import gg.vape.ui.click.frame.impl.main.ClickGuiMainFrame;
import java.util.ArrayList;
import java.util.List;

import static org.lwjgl.glfw.GLFW.glfwSetWindowTitle;

public final class StandaloneUiModeController {
    private final PublicProfileSettings settings;
    private final ClickGuiFrameManager frameManager;
    private final ClickGuiMainFrame centralFrame;
    private final List<Frame> frames;
    private final List<Boolean> frameVisibility;
    private final OriginalUiInputAdapter input;
    private final long window;
    private boolean showingCentral;

    public StandaloneUiModeController(PublicProfileSettings settings, ClickGuiFrameManager frameManager,
            ClickGuiMainFrame centralFrame, List<Frame> frames,
            OriginalUiInputAdapter input, long window) {
        this.settings = settings;
        this.frameManager = frameManager;
        this.centralFrame = centralFrame;
        this.frames = new ArrayList<>(frames);
        this.frameVisibility = new ArrayList<>(frames.size());
        for (Frame frame : this.frames) {
            this.frameVisibility.add(frame.V$src$Z$1xhop3l());
        }
        this.input = input;
        this.window = window;
        this.showingCentral = !this.settings.centralGuiStyle.isSelected();
        this.settings.guiStyle.addChangeListener(ignored -> this.applySelectedMode());
        this.applySelectedMode();
    }

    public boolean isShowingCentral() {
        return this.showingCentral;
    }

    private void applySelectedMode() {
        boolean centralMode = this.settings.centralGuiStyle.isSelected();
        if (this.showingCentral == centralMode) {
            return;
        }
        this.showingCentral = centralMode;
        this.centralFrame.t(centralMode, false);
        if (centralMode) {
            for (int i = 0; i < this.frames.size(); i++) {
                Frame frame = this.frames.get(i);
                this.frameVisibility.set(i, frame.V$src$Z$1xhop3l());
                frame.t(false, false);
            }
            this.frameManager.showLayer(ClickGuiLayer.MAIN);
            ClientSettings.INSTANCE.switchFrameStack(this.frameManager);
            this.input.setActiveFrame(this.centralFrame);
        } else {
            for (int i = 0; i < this.frames.size(); i++) {
                this.frames.get(i).t(this.frameVisibility.get(i), false);
            }
            ClientSettings.INSTANCE.switchFrameStack(ClientSettings.mainStack);
            this.input.setActiveFrames(this.frames);
        }
        glfwSetWindowTitle(this.window, centralMode
                ? "Vape original UI — Central"
                : "Vape original UI — Frames");
    }
}
