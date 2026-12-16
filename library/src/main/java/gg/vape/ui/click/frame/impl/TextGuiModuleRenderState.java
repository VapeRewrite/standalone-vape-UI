package gg.vape.ui.click.frame.impl;

import func.skidline.RectData;
import gg.vape.module.Mod;

public class TextGuiModuleRenderState {
    private float opacity;
    private boolean animationComplete;
    private Mod module;
    private RectData bounds;
    private boolean enabled;

    public static RectData setBounds(TextGuiModuleRenderState state, RectData bounds) {
        state.bounds = bounds;
        return state.bounds;
    }

    public void setBounds(double d, double d2, double d3, double d4) {
        if (this.bounds == null) {
            this.bounds = new RectData(d, d2, d3, d4);
        }
        this.bounds.M(d);
        this.bounds.O(d2);
        this.bounds.A(d3);
        this.bounds.U(d4);
    }

    public void setAnimationComplete(boolean animationComplete) {
        this.animationComplete = animationComplete;
    }

    public void setEnabled(boolean enabled) {
        this.enabled = enabled;
    }

    public TextGuiModuleRenderState(Mod mod) {
        this.module = mod;
    }

    public boolean isAnimationComplete() {
        return this.animationComplete;
    }

    public boolean isEnabled() {
        return this.enabled;
    }

    public RectData getBounds() {
        return this.bounds;
    }

    public float getOpacity() {
        return this.opacity;
    }

    public void setOpacity(float opacity) {
        this.opacity = opacity;
    }

    public Mod getModule() {
        return this.module;
    }

    @Deprecated
    public static RectData H(TextGuiModuleRenderState state, RectData bounds) {
        return TextGuiModuleRenderState.setBounds(state, bounds);
    }

    @Deprecated
    public void a(double x, double y, double width, double height) {
        this.setBounds(x, y, width, height);
    }

    @Deprecated
    public void T(boolean complete) {
        this.setAnimationComplete(complete);
    }

    @Deprecated
    public void w(boolean enabled) {
        this.setEnabled(enabled);
    }

    @Deprecated
    public boolean W() {
        return this.isAnimationComplete();
    }

    @Deprecated
    public static boolean a(TextGuiModuleRenderState state) {
        return state.isEnabled();
    }

    @Deprecated
    public static RectData J(TextGuiModuleRenderState state) {
        return state.getBounds();
    }

    @Deprecated
    public float L() {
        return this.getOpacity();
    }

    @Deprecated
    public static float f(TextGuiModuleRenderState state, float opacity) {
        state.setOpacity(opacity);
        return state.getOpacity();
    }

    @Deprecated
    public static float G(TextGuiModuleRenderState state) {
        return state.getOpacity();
    }

    @Deprecated
    public void f(float opacity) {
        this.setOpacity(opacity);
    }

    @Deprecated
    public static boolean h(TextGuiModuleRenderState state) {
        return state.isAnimationComplete();
    }
}

