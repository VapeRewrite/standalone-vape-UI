package gg.vape.ui.click.frame.impl.main;

import java.awt.Color;
import org.jetbrains.annotations.Nullable;

public final class ClickGuiModuleCardRenderState {
    private final Color color;
    private final String text;

    public boolean hasText() {
        return this.text != null;
    }

    @Deprecated
    public boolean boolean_n() {
        return this.hasText();
    }

    public boolean hasColor() {
        return this.color != null;
    }

    @Deprecated
    public boolean R() {
        return this.hasColor();
    }

    @Nullable
    public String getText() {
        return this.text;
    }

    @Deprecated
    public String java_lang_String_n() {
        return this.getText();
    }

    public static ClickGuiModuleCardRenderState withColor(Color color) {
        return new ClickGuiModuleCardRenderState(null, color);
    }

    @Deprecated
    public static ClickGuiModuleCardRenderState b(Color color) {
        return ClickGuiModuleCardRenderState.withColor(color);
    }

    public static ClickGuiModuleCardRenderState withText(String text) {
        return new ClickGuiModuleCardRenderState(text, null);
    }

    @Deprecated
    public static ClickGuiModuleCardRenderState j(String text) {
        return ClickGuiModuleCardRenderState.withText(text);
    }

    @Nullable
    public Color getColor() {
        return this.color;
    }

    @Deprecated
    public Color u() {
        return this.getColor();
    }

    private ClickGuiModuleCardRenderState(@Nullable String text, @Nullable Color color) {
        this.text = text;
        this.color = color;
    }

    @Deprecated
    public /* synthetic */ String n() {
        return this.getText();
    }

    @Deprecated
    public /* synthetic */ boolean n$src$Z$1c2q0zn() {
        return this.hasText();
    }
}

