package gg.vape.module.render.hud;

import gg.vape.module.Mod;
import gg.vape.module.render.hud.HudModuleGroup;
import gg.vape.ui.click.frame.Frame;

public class HudModule
extends Mod {
    private final HudModuleGroup group;
    private final String key;
    private boolean showKeybindSetting;
    private Class<? extends Frame> configFrameClass;

    public String getKey() {
        return this.key;
    }

    public boolean shouldShowKeybindSetting() {
        return this.showKeybindSetting;
    }

    public HudModule(String name, HudModuleGroup group, String key) {
        this(name, group, key, null);
    }

    public HudModule(String name, HudModuleGroup group, String key, int color) {
        this(name, group, key, null, color);
    }

    public HudModule(String name, HudModuleGroup group, String key, Class<? extends Frame> configFrameClass) {
        this(name, group, key, configFrameClass, 0);
    }

    public HudModule(String name, HudModuleGroup group, String key, Class<? extends Frame> configFrameClass, int color) {
        super(name, color);
        this.group = group;
        this.key = key;
        this.configFrameClass = configFrameClass;
    }

    public HudModuleGroup getGroup() {
        return this.group;
    }

    public Class<? extends Frame> getConfigFrameClass() {
        return this.configFrameClass;
    }

    public void setShowKeybindSetting(boolean showKeybindSetting) {
        this.showKeybindSetting = showKeybindSetting;
    }
}
