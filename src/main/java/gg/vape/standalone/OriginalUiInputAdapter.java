package gg.vape.standalone;

import gg.vape.Vape;
import gg.vape.input.InputEventDispatcher;
import gg.vape.input.KeyboardInputState;
import gg.vape.input.MouseInput;
import gg.vape.module.none.ClientSettings;
import gg.vape.notification.NotificationManager;
import gg.vape.ui.click.component.DropdownSelectComponent;
import gg.vape.ui.click.component.GuiKeyTypedDispatcher;
import gg.vape.ui.click.component.GuiComponent;
import gg.vape.ui.click.component.PanelComponent;
import gg.vape.ui.click.component.TextInputComponentBase;
import gg.vape.ui.click.component.value.NumberSliderInputHandle;
import gg.vape.ui.click.component.value.SliderInputHandle;
import gg.vape.ui.click.component.ToolTips;
import gg.vape.ui.click.frame.Frame;
import gg.vape.ui.click.frame.PopupFrame;
import gg.vape.ui.click.frame.impl.hud.AnchoredHudModuleConfigFrame;
import gg.vape.ui.click.frame.impl.hud.HudModuleConfigFrame;
import gg.vape.ui.click.frame.impl.hud.HudModuleFrameBase;
import gg.vape.utils.ClipboardUtil;
import gg.vape.utils.render.RenderUtils;
import gg.vape.wrapper.impl.Minecraft;
import java.awt.Point;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import gg.vape.event.impl.EventPreRenderTick;

public final class OriginalUiInputAdapter {
    private static final long UI_TICK_INTERVAL_NANOS = 50_000_000L;
    private final KeyboardInputState keyboardState;
    private final Map<Integer, Boolean> keyStates;
    private final Field lastKeyField;
    private final Field lastKeyDownField;
    private final Field lastChangeTimeField;
    private final Field textInputCursorPositionField;
    private List<Frame> activeFrames = Collections.emptyList();
    private TextInputComponentBase selectedAllTextInput;
    private Frame lastUpdatedFrame;
    private long lastComponentUpdateNanos;
    private boolean hasComponentUpdate;
    private int mouseX;
    private int mouseY;
    private double scrollRemainder;
    private double cursorX;
    private double cursorY;
    private int windowWidth = 960;
    private int windowHeight = 600;
    private int framebufferWidth = 960;
    private int framebufferHeight = 600;

    public OriginalUiInputAdapter() {
        this.keyboardState = InputEventDispatcher.getInstance().getKeyboardState();
        try {
            Field keyStatesField = KeyboardInputState.class.getDeclaredField("keyStates");
            this.lastKeyField = KeyboardInputState.class.getDeclaredField("lastKey");
            this.lastKeyDownField = KeyboardInputState.class.getDeclaredField("lastKeyDown");
            this.lastChangeTimeField = KeyboardInputState.class.getDeclaredField("lastChangeTime");
            this.textInputCursorPositionField = TextInputComponentBase.class.getDeclaredField("cursorPosition");
            keyStatesField.setAccessible(true);
            this.lastKeyField.setAccessible(true);
            this.lastKeyDownField.setAccessible(true);
            this.lastChangeTimeField.setAccessible(true);
            this.textInputCursorPositionField.setAccessible(true);
            @SuppressWarnings("unchecked")
            Map<Integer, Boolean> states = (Map<Integer, Boolean>)keyStatesField.get(this.keyboardState);
            this.keyStates = states;
        } catch (ReflectiveOperationException exception) {
            throw new IllegalStateException("Could not initialize standalone keyboard state", exception);
        }
    }

    public void setActiveFrame(Frame frame) {
        if (frame == null) {
            this.setActiveFrames(Collections.<Frame>emptyList());
            return;
        }
        ArrayList<Frame> activeFrames = new ArrayList<Frame>();
        activeFrames.add(frame);
        for (Frame activeFrame : ClientSettings.INSTANCE.getActiveStack().Y()) {
            if (activeFrame instanceof PopupFrame
                    && activeFrame.isVisible()
                    && !activeFrames.contains(activeFrame)) {
                activeFrames.add(activeFrame);
            }
        }
        this.setActiveFrames(activeFrames);
    }

    public void setActiveFrames(List<Frame> frames) {
        ArrayList<Frame> nextFrames = new ArrayList<>(frames);
        if (!new HashSet<>(this.activeFrames).equals(new HashSet<>(nextFrames))) {
            ClientSettings.activeTooltips = null;
            if (ClientSettings.activeComponent != null
                    && !containsComponentInFrames(ClientSettings.activeComponent, nextFrames)) {
                ClientSettings.activeComponent = null;
            }
            if (this.selectedAllTextInput != null
                    && !containsComponentInFrames(this.selectedAllTextInput, nextFrames)) {
                this.selectedAllTextInput = null;
            }
        }
        this.activeFrames = nextFrames;
    }

    private static boolean containsComponentInFrames(GuiComponent component, List<Frame> frames) {
        for (Frame frame : frames) {
            if (containsComponent(frame, component)) {
                return true;
            }
        }
        return false;
    }

    private static boolean containsComponent(GuiComponent parent, GuiComponent target) {
        if (parent == target) {
            return true;
        }
        for (GuiComponent child : parent.getChildren()) {
            if (containsComponent(child, target)) {
                return true;
            }
        }
        return false;
    }

    public boolean updateWindowMetrics(int windowWidth, int windowHeight, int framebufferWidth, int framebufferHeight) {
        if (windowWidth <= 0 || windowHeight <= 0 || framebufferWidth <= 0 || framebufferHeight <= 0) {
            return false;
        }
        boolean changed = this.windowWidth != windowWidth || this.windowHeight != windowHeight
                || this.framebufferWidth != framebufferWidth || this.framebufferHeight != framebufferHeight;
        this.windowWidth = windowWidth;
        this.windowHeight = windowHeight;
        this.framebufferWidth = framebufferWidth;
        this.framebufferHeight = framebufferHeight;
        Minecraft.setDemoFramebufferSize(framebufferWidth, framebufferHeight);
        this.updateCursorPosition();
        return changed;
    }

    public void onCursorPosition(double x, double y) {
        this.cursorX = x;
        this.cursorY = y;
        this.updateCursorPosition();
    }

    public void onScroll(double yOffset) {
        if (!Double.isFinite(yOffset)) {
            return;
        }
        this.scrollRemainder += yOffset * 120.0;
        int scrollSteps = (int)(this.scrollRemainder / 15.0);
        if (scrollSteps != 0) {
            MouseInput.getState().addStandaloneScrollDelta(scrollSteps * 15);
            this.scrollRemainder -= scrollSteps * 15.0;
        }
    }

    public void onCharacter(int codepoint) {
        if (!Character.isValidCodePoint(codepoint) || codepoint >= Character.MIN_SURROGATE
                && codepoint <= Character.MAX_SURROGATE) {
            return;
        }
        this.clearSelectionIfFocusChanged();
        TextInputComponentBase selectedInput = this.getSelectedAllTextInput();
        boolean controlDown = this.keyStates.getOrDefault(162, false)
                || this.keyStates.getOrDefault(163, false);
        if (selectedInput != null) {
            if (controlDown && (codepoint == 0x01 || codepoint == 'a' || codepoint == 'A')) {
                return;
            }
            if (controlDown && codepoint == 0x03) {
                ClipboardUtil.setText(selectedInput.getText());
                return;
            }
            if (controlDown && codepoint == 0x16) {
                String pastedText = ClipboardUtil.getText();
                if (selectedInput instanceof NumberSliderInputHandle) {
                    StringBuilder sanitizedText = new StringBuilder();
                    for (int character : pastedText.codePoints().toArray()) {
                        if (isAllowedNumberCharacter(character)) {
                            sanitizedText.appendCodePoint(character);
                        }
                    }
                    pastedText = sanitizedText.toString();
                }
                this.replaceSelectedText(selectedInput, pastedText);
                return;
            }
            if (!Character.isISOControl(codepoint)) {
                this.replaceSelectedText(selectedInput, new String(Character.toChars(codepoint)));
            }
            return;
        }
        if (ClientSettings.activeComponent instanceof NumberSliderInputHandle) {
            NumberSliderInputHandle numberInput = (NumberSliderInputHandle)ClientSettings.activeComponent;
            if (codepoint == 0x16 && controlDown) {
                StringBuilder pastedText = new StringBuilder();
                for (int character : ClipboardUtil.getText().codePoints().toArray()) {
                    if (isAllowedNumberCharacter(character)) {
                        pastedText.appendCodePoint(character);
                    }
                }
                numberInput.setText(pastedText.toString());
                try {
                    this.textInputCursorPositionField.setInt(numberInput, pastedText.length());
                } catch (IllegalAccessException exception) {
                    throw new IllegalStateException("Could not position the number input cursor after paste", exception);
                }
                return;
            }
            if (codepoint == 0x03 && controlDown) {
                GuiKeyTypedDispatcher.dispatch((char)codepoint, '\u0000');
                return;
            }
            if (!isAllowedNumberCharacter(codepoint)) {
                return;
            }
            try {
                String text = numberInput.getText();
                int cursor = this.textInputCursorPositionField.getInt(numberInput);
                String updatedText = text.substring(0, cursor) + Character.toChars(codepoint)[0]
                        + text.substring(cursor);
                numberInput.setText(updatedText);
                return;
            } catch (IllegalAccessException exception) {
                throw new IllegalStateException("Could not insert a character into the number input", exception);
            }
        }
        for (char character : Character.toChars(codepoint)) {
            GuiKeyTypedDispatcher.dispatch(character, '\u0000');
        }
    }

    private static boolean isAllowedNumberCharacter(int codepoint) {
        return codepoint >= '0' && codepoint <= '9'
                || codepoint == '.' || codepoint == '-' || codepoint == 'e';
    }

    public void onKey(int key, int action) {
        int keyCode = toKeyboardCode(key);
        if (keyCode == 0) {
            return;
        }
        if (action == org.lwjgl.glfw.GLFW.GLFW_RELEASE) {
            this.updateKeyboardState(keyCode, false);
            return;
        }
        if (action != org.lwjgl.glfw.GLFW.GLFW_PRESS && action != org.lwjgl.glfw.GLFW.GLFW_REPEAT) {
            return;
        }
        this.updateKeyboardState(keyCode, true);
        this.clearSelectionIfFocusChanged();
        TextInputComponentBase activeTextInput = this.getActiveTextInput();
        boolean controlDown = this.keyStates.getOrDefault(162, false)
                || this.keyStates.getOrDefault(163, false);
        if (activeTextInput != null && controlDown && key == org.lwjgl.glfw.GLFW.GLFW_KEY_A) {
            this.selectedAllTextInput = activeTextInput;
            this.setTextCursorPosition(activeTextInput, activeTextInput.getText().length());
            return;
        }
        TextInputComponentBase selectedInput = this.getSelectedAllTextInput();
        if (selectedInput != null) {
            if (controlDown && key == org.lwjgl.glfw.GLFW.GLFW_KEY_C) {
                ClipboardUtil.setText(selectedInput.getText());
                return;
            }
            if (controlDown && key == org.lwjgl.glfw.GLFW.GLFW_KEY_X) {
                ClipboardUtil.setText(selectedInput.getText());
                this.deleteSelectedText(selectedInput);
                return;
            }
            if (key == org.lwjgl.glfw.GLFW.GLFW_KEY_BACKSPACE
                    || key == org.lwjgl.glfw.GLFW.GLFW_KEY_DELETE) {
                this.deleteSelectedText(selectedInput);
                return;
            }
            if (key == org.lwjgl.glfw.GLFW.GLFW_KEY_LEFT
                    || key == org.lwjgl.glfw.GLFW.GLFW_KEY_HOME) {
                this.setTextCursorPosition(selectedInput, 0);
                this.selectedAllTextInput = null;
                return;
            }
            if (key == org.lwjgl.glfw.GLFW.GLFW_KEY_RIGHT
                    || key == org.lwjgl.glfw.GLFW.GLFW_KEY_END) {
                this.setTextCursorPosition(selectedInput, selectedInput.getText().length());
                this.selectedAllTextInput = null;
                return;
            }
            if (key != org.lwjgl.glfw.GLFW.GLFW_KEY_LEFT_CONTROL
                    && key != org.lwjgl.glfw.GLFW.GLFW_KEY_RIGHT_CONTROL
                    && key != org.lwjgl.glfw.GLFW.GLFW_KEY_LEFT_SHIFT
                    && key != org.lwjgl.glfw.GLFW.GLFW_KEY_RIGHT_SHIFT) {
                this.selectedAllTextInput = null;
            }
        }
        if (key == org.lwjgl.glfw.GLFW.GLFW_KEY_BACKSPACE
                && controlDown
                && this.dispatchWordBackspace()) {
            return;
        }
        int textInputKey = toTextInputKey(key);
        if (textInputKey != 0) {
            GuiKeyTypedDispatcher.dispatch('\u0000', textInputKey);
        }
    }

    private TextInputComponentBase getActiveTextInput() {
        return ClientSettings.activeComponent instanceof TextInputComponentBase
                ? (TextInputComponentBase)ClientSettings.activeComponent
                : null;
    }

    private TextInputComponentBase getSelectedAllTextInput() {
        return this.selectedAllTextInput == ClientSettings.activeComponent
                ? this.selectedAllTextInput
                : null;
    }

    private void clearSelectionIfFocusChanged() {
        if (this.selectedAllTextInput != null
                && this.selectedAllTextInput != ClientSettings.activeComponent) {
            this.selectedAllTextInput = null;
        }
    }

    private void setTextCursorPosition(TextInputComponentBase textInput, int position) {
        try {
            this.textInputCursorPositionField.setInt(textInput, position);
        } catch (IllegalAccessException exception) {
            throw new IllegalStateException("Could not position the selected text input cursor", exception);
        }
    }

    private void deleteSelectedText(TextInputComponentBase textInput) {
        textInput.setText("");
        this.setTextCursorPosition(textInput, 0);
        this.selectedAllTextInput = null;
    }

    private void replaceSelectedText(TextInputComponentBase textInput, String replacement) {
        textInput.setText(replacement);
        this.setTextCursorPosition(textInput, replacement.length());
        this.selectedAllTextInput = null;
    }

    private boolean dispatchWordBackspace() {
        GuiComponent activeComponent = ClientSettings.activeComponent;
        if (!(activeComponent instanceof TextInputComponentBase)) {
            return false;
        }
        TextInputComponentBase textInput = (TextInputComponentBase)activeComponent;
        try {
            String text = textInput.getText();
            int cursor = this.textInputCursorPositionField.getInt(textInput);
            int wordStart = cursor;
            while (wordStart > 0 && Character.isWhitespace(text.charAt(wordStart - 1))) {
                wordStart--;
            }
            while (wordStart > 0 && !Character.isWhitespace(text.charAt(wordStart - 1))) {
                wordStart--;
            }
            for (int count = cursor - wordStart; count > 0; count--) {
                GuiKeyTypedDispatcher.dispatch('\u0000', 8);
            }
            return true;
        } catch (IllegalAccessException exception) {
            throw new IllegalStateException("Could not read focused text input cursor", exception);
        }
    }

    private void updateKeyboardState(int keyCode, boolean down) {
        if (this.keyStates.getOrDefault(keyCode, false) == down) {
            return;
        }
        this.keyStates.put(keyCode, down);
        try {
            this.lastKeyField.setInt(this.keyboardState, keyCode);
            this.lastKeyDownField.setBoolean(this.keyboardState, down);
            this.lastChangeTimeField.setLong(this.keyboardState, System.nanoTime());
        } catch (IllegalAccessException exception) {
            throw new IllegalStateException("Could not update standalone keyboard state", exception);
        }
    }

    private void updateCursorPosition() {
        // GLFW and the UI projection both use a top-left origin; scale to framebuffer pixels first.
        Point framebufferPosition = mapCursorToFramebuffer(this.cursorX, this.cursorY,
                this.windowWidth, this.windowHeight, this.framebufferWidth, this.framebufferHeight);
        this.mouseX = framebufferPosition.x;
        this.mouseY = framebufferPosition.y;
        MouseInput.getState().updateCursorPosition(this.mouseX, this.mouseY);
        RenderUtils.C();
    }

    public static Point mapCursorToFramebuffer(double cursorX, double cursorY,
            int windowWidth, int windowHeight, int framebufferWidth, int framebufferHeight) {
        if (windowWidth <= 0 || windowHeight <= 0 || framebufferWidth <= 0 || framebufferHeight <= 0) {
            throw new IllegalArgumentException("Window and framebuffer dimensions must be positive");
        }
        return new Point(
                (int)Math.round(cursorX * framebufferWidth / windowWidth),
                (int)Math.round(cursorY * framebufferHeight / windowHeight));
    }

    public void onMouseButton(int button, int action) {
        this.traceMouse("GLFW " + (action == org.lwjgl.glfw.GLFW.GLFW_PRESS ? "press"
                : action == org.lwjgl.glfw.GLFW.GLFW_RELEASE ? "release" : "action-" + action)
                + " button=" + button + " cursor=" + this.mouseX + "," + this.mouseY
                + " activeFrames=" + this.activeFrameNames()
                + " activeStack=" + ClientSettings.INSTANCE.getActiveStack().getClass().getSimpleName()
                + "[" + ClientSettings.INSTANCE.getActiveStack().Y().size() + "]"
                + " inputEnabled=" + ClientSettings.INSTANCE.isInputEnabled()
                + " activeComponent=" + this.componentName(ClientSettings.activeComponent));
        boolean stateEventCancelled = false;
        if (action == org.lwjgl.glfw.GLFW.GLFW_PRESS) {
            stateEventCancelled = MouseInput.getState().setButtonState(button, true);
        } else if (action == org.lwjgl.glfw.GLFW.GLFW_RELEASE) {
            stateEventCancelled = MouseInput.getState().setButtonState(button, false);
        }
        this.traceMouse("MouseInput state updated button=" + button + " down="
                + MouseInput.getState().isButtonDown(button) + " eventCancelled=" + stateEventCancelled);
        if (action != org.lwjgl.glfw.GLFW.GLFW_PRESS) {
            return;
        }
        if (this.activeFrames.isEmpty()) {
            this.traceMouse("dispatch skipped: activeFrames is empty");
            return;
        }

        RenderUtils.C(this.mouseX, this.mouseY);
        for (Frame frame : this.activeFrames) {
            for (PopupFrame popup : new ArrayList<PopupFrame>(frame.s$src$Ljava_util_ArrayList_$1a2240q())) {
                if (popup.isVisible()) {
                    popup.J();
                    GuiComponent popupContent =
                            popup.getPopupContentComponent();
                    if (popupContent != null) {
                        popupContent.J();
                    }
                }
            }
        }
        for (Frame frame : this.activeFrames) {
            if (frame.isVisible() && frame.t()) {
                frame.J();
            }
        }
        ClientSettings.INSTANCE.handleMouseButton(button, this.mouseX, this.mouseY);
        if (ClientSettings.activeComponent instanceof SliderInputHandle) {
            ((SliderInputHandle)ClientSettings.activeComponent).u();
        }
        this.selectedAllTextInput = null;
        this.traceMouse("dispatch returned activeComponent=" + this.componentName(ClientSettings.activeComponent)
                + " activeStack=" + ClientSettings.INSTANCE.getActiveStack().getClass().getSimpleName());
    }

    private void traceMouse(String message) {
        if (Boolean.getBoolean("vape.standalone.traceMouse")) {
            System.out.println("[UI-MOUSE] " + message);
        }
    }

    private String componentName(GuiComponent component) {
        return component == null ? "none" : component.getClass().getSimpleName();
    }

    private String activeFrameNames() {
        StringBuilder names = new StringBuilder("[");
        for (Frame frame : this.activeFrames) {
            if (names.length() > 1) {
                names.append(", ");
            }
            names.append(frame.getName()).append(frame.isVisible() ? "*" : "");
        }
        return names.append("]").toString();
    }

    private static int toKeyboardCode(int key) {
        if (key >= org.lwjgl.glfw.GLFW.GLFW_KEY_A && key <= org.lwjgl.glfw.GLFW.GLFW_KEY_Z
                || key >= org.lwjgl.glfw.GLFW.GLFW_KEY_0 && key <= org.lwjgl.glfw.GLFW.GLFW_KEY_9) {
            return key;
        }
        if (key >= org.lwjgl.glfw.GLFW.GLFW_KEY_F1 && key <= org.lwjgl.glfw.GLFW.GLFW_KEY_F12) {
            return 112 + key - org.lwjgl.glfw.GLFW.GLFW_KEY_F1;
        }
        switch (key) {
            case org.lwjgl.glfw.GLFW.GLFW_KEY_SPACE: return 32;
            case org.lwjgl.glfw.GLFW.GLFW_KEY_APOSTROPHE: return 222;
            case org.lwjgl.glfw.GLFW.GLFW_KEY_COMMA: return 188;
            case org.lwjgl.glfw.GLFW.GLFW_KEY_MINUS: return 189;
            case org.lwjgl.glfw.GLFW.GLFW_KEY_PERIOD: return 190;
            case org.lwjgl.glfw.GLFW.GLFW_KEY_SLASH: return 191;
            case org.lwjgl.glfw.GLFW.GLFW_KEY_SEMICOLON: return 186;
            case org.lwjgl.glfw.GLFW.GLFW_KEY_EQUAL: return 187;
            case org.lwjgl.glfw.GLFW.GLFW_KEY_LEFT_BRACKET: return 219;
            case org.lwjgl.glfw.GLFW.GLFW_KEY_BACKSLASH: return 220;
            case org.lwjgl.glfw.GLFW.GLFW_KEY_RIGHT_BRACKET: return 221;
            case org.lwjgl.glfw.GLFW.GLFW_KEY_GRAVE_ACCENT: return 192;
            case org.lwjgl.glfw.GLFW.GLFW_KEY_ESCAPE: return 27;
            case org.lwjgl.glfw.GLFW.GLFW_KEY_ENTER:
            case org.lwjgl.glfw.GLFW.GLFW_KEY_KP_ENTER: return 13;
            case org.lwjgl.glfw.GLFW.GLFW_KEY_TAB: return 9;
            case org.lwjgl.glfw.GLFW.GLFW_KEY_BACKSPACE: return 8;
            case org.lwjgl.glfw.GLFW.GLFW_KEY_INSERT: return 45;
            case org.lwjgl.glfw.GLFW.GLFW_KEY_DELETE: return 46;
            case org.lwjgl.glfw.GLFW.GLFW_KEY_RIGHT: return 39;
            case org.lwjgl.glfw.GLFW.GLFW_KEY_LEFT: return 37;
            case org.lwjgl.glfw.GLFW.GLFW_KEY_DOWN: return 40;
            case org.lwjgl.glfw.GLFW.GLFW_KEY_UP: return 38;
            case org.lwjgl.glfw.GLFW.GLFW_KEY_PAGE_UP: return 33;
            case org.lwjgl.glfw.GLFW.GLFW_KEY_PAGE_DOWN: return 34;
            case org.lwjgl.glfw.GLFW.GLFW_KEY_HOME: return 36;
            case org.lwjgl.glfw.GLFW.GLFW_KEY_END: return 35;
            case org.lwjgl.glfw.GLFW.GLFW_KEY_CAPS_LOCK: return 20;
            case org.lwjgl.glfw.GLFW.GLFW_KEY_LEFT_SHIFT: return 160;
            case org.lwjgl.glfw.GLFW.GLFW_KEY_RIGHT_SHIFT: return 161;
            case org.lwjgl.glfw.GLFW.GLFW_KEY_LEFT_CONTROL: return 162;
            case org.lwjgl.glfw.GLFW.GLFW_KEY_RIGHT_CONTROL: return 163;
            case org.lwjgl.glfw.GLFW.GLFW_KEY_LEFT_ALT: return 164;
            case org.lwjgl.glfw.GLFW.GLFW_KEY_RIGHT_ALT: return 165;
            case org.lwjgl.glfw.GLFW.GLFW_KEY_KP_0: return 96;
            case org.lwjgl.glfw.GLFW.GLFW_KEY_KP_1: return 97;
            case org.lwjgl.glfw.GLFW.GLFW_KEY_KP_2: return 98;
            case org.lwjgl.glfw.GLFW.GLFW_KEY_KP_3: return 99;
            case org.lwjgl.glfw.GLFW.GLFW_KEY_KP_4: return 100;
            case org.lwjgl.glfw.GLFW.GLFW_KEY_KP_5: return 101;
            case org.lwjgl.glfw.GLFW.GLFW_KEY_KP_6: return 102;
            case org.lwjgl.glfw.GLFW.GLFW_KEY_KP_7: return 103;
            case org.lwjgl.glfw.GLFW.GLFW_KEY_KP_8: return 104;
            case org.lwjgl.glfw.GLFW.GLFW_KEY_KP_9: return 105;
            default: return 0;
        }
    }

    private static int toTextInputKey(int key) {
        switch (key) {
            case org.lwjgl.glfw.GLFW.GLFW_KEY_ESCAPE: return 27;
            case org.lwjgl.glfw.GLFW.GLFW_KEY_ENTER:
            case org.lwjgl.glfw.GLFW.GLFW_KEY_KP_ENTER: return 13;
            case org.lwjgl.glfw.GLFW.GLFW_KEY_TAB: return 9;
            case org.lwjgl.glfw.GLFW.GLFW_KEY_BACKSPACE: return 8;
            case org.lwjgl.glfw.GLFW.GLFW_KEY_RIGHT: return 39;
            case org.lwjgl.glfw.GLFW.GLFW_KEY_LEFT: return 37;
            case org.lwjgl.glfw.GLFW.GLFW_KEY_HOME: return 36;
            case org.lwjgl.glfw.GLFW.GLFW_KEY_END: return 35;
            default: return 0;
        }
    }

    public void renderFrame(Frame frame) {
        if (frame == null) {
            return;
        }
        ClientSettings.UI_EXECUTOR.runPending();
        ClientSettings.INSTANCE.processPendingFrame(new EventPreRenderTick(0.0f));
        this.renderFrameContents(frame);
        ToolTips tooltip = ClientSettings.activeTooltips;
        if (tooltip != null) {
            tooltip.c();
        }
        MouseInput.getState().resetScrollDelta();
    }

    public void renderFrames(List<Frame> frames) {
        ClientSettings.UI_EXECUTOR.runPending();
        ClientSettings.INSTANCE.processPendingFrame(new EventPreRenderTick(0.0f));
        this.bringVisibleSettingsFramesToFront();
        for (Frame frame : new ArrayList<Frame>(frames)) {
            if (frame != null && frame.isVisible()) {
                this.renderFrameContents(frame);
            }
        }
        this.bringVisibleSettingsFramesToFront();
        ToolTips tooltip = ClientSettings.activeTooltips;
        if (tooltip != null) {
            tooltip.c();
        }
        MouseInput.getState().resetScrollDelta();
    }

    public void renderOverlayFrames(List<Frame> frames) {
        ClientSettings.UI_EXECUTOR.runPending();
        ClientSettings.INSTANCE.processPendingFrame(new EventPreRenderTick(0.0f));
        this.bringVisibleSettingsFramesToFront();
        ArrayList<Frame> overlayFrames = new ArrayList<Frame>();
        for (Frame frame : frames) {
            if (frame != null && (frame instanceof HudModuleFrameBase
                    || frame instanceof AnchoredHudModuleConfigFrame
                    || StandaloneOverlayDemoData.isOverlayFrame(frame))) {
                overlayFrames.add(frame);
            }
        }

        this.renderFrames(overlayFrames);
        this.renderActivePopupFrames();
        ToolTips tooltip = ClientSettings.activeTooltips;
        if (tooltip != null) {
            tooltip.c();
        }
    }

    private void bringVisibleSettingsFramesToFront() {
        for (Frame frame : new ArrayList<Frame>(ClientSettings.INSTANCE.getActiveStack().Y())) {
            if ((frame instanceof HudModuleConfigFrame || frame instanceof AnchoredHudModuleConfigFrame)
                    && frame.isVisible()) {
                ClientSettings.INSTANCE.getActiveStack().v(frame);
            }
        }
    }

    public void renderNotifications() {
        NotificationManager notificationManager = Vape.INSTANCE.getNotificationManager();
        if (notificationManager == null) {
            throw new IllegalStateException("The standalone notification manager was not initialized");
        }
        Minecraft.setDemoOverlayMockMode(true, true);
        try {
            notificationManager.renderNotifications();
        } finally {
            Minecraft.setDemoOverlayMockMode(false, false);
        }
    }

    private void renderActivePopupFrames() {
        for (Frame frame : new ArrayList<Frame>(ClientSettings.INSTANCE.getActiveStack().Y())) {
            if (frame instanceof PopupFrame && frame.isVisible()) {
                GuiComponent owner = ((PopupFrame)frame).getAnchorComponent();
                GuiComponent content = ((PopupFrame)frame).getPopupContentComponent();
                boolean dropdownPopup = owner instanceof DropdownSelectComponent && content instanceof PanelComponent;
                boolean previousOverlay = dropdownPopup && content.isShowDisabledOverlay();
                if (dropdownPopup) {
                    content.setShowDisabledOverlay(true);
                }
                try {
                    this.renderFrameContents(frame);
                } finally {
                    if (dropdownPopup) {
                        content.setShowDisabledOverlay(previousOverlay);
                    }
                }
            }
        }
    }

    private void renderFrameContents(Frame frame) {
        boolean overlayFrame = StandaloneOverlayDemoData.isOverlayFrame(frame);
        boolean offlineFriendsFrame = frame instanceof gg.vape.friend.ui.OnlineFriendsFrame;
        boolean inputEnabled = StandaloneOverlayDemoData.beginRender(frame);
        try {
            if (!overlayFrame && !offlineFriendsFrame) {
                this.tickComponents(frame);
            }
            RenderUtils.C();
            ArrayList<PopupFrame> popups = new ArrayList<PopupFrame>(frame.s$src$Ljava_util_ArrayList_$1a2240q());
            for (PopupFrame popup : popups) {
                popup.refreshPopupState();
            }
            if (!overlayFrame && !offlineFriendsFrame) {
                frame.u();
            }
            frame.c();
            for (PopupFrame popup : popups) {
                if (popup.isVisible()) {
                    popup.J();
                    GuiComponent popupContent =
                            popup.getPopupContentComponent();
                    if (popupContent != null) {
                        popupContent.J();
                    }
                }
            }
            if (frame.t()) {
                frame.J();
            }
        } finally {
            StandaloneOverlayDemoData.endRender(frame, inputEnabled);
        }
    }

    private void tickComponents(Frame frame) {
        long now = System.nanoTime();
        if (frame != this.lastUpdatedFrame) {
            this.lastUpdatedFrame = frame;
            this.hasComponentUpdate = false;
        }
        if (!this.hasComponentUpdate || now - this.lastComponentUpdateNanos >= UI_TICK_INTERVAL_NANOS) {
            frame.renderComponentTree();
            this.lastComponentUpdateNanos = now;
            this.hasComponentUpdate = true;
        }
    }
}
