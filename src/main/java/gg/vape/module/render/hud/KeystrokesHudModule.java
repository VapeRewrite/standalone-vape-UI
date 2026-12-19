package gg.vape.module.render.hud;

import gg.vape.unmap.ModeOption;
import gg.vape.value.BooleanValue;
import gg.vape.value.ModeValue;

public class KeystrokesHudModule
extends HudModule {
    public final ModeOption keyboardKeyStyle = new ModeOption("Keyboard");
    public final ModeOption mouseIconStyle;
    public final ModeValue mouseStyle;
    public final ModeValue keyStyle;
    public final BooleanValue showCpsOnly;
    public final ModeOption mouseButtonStyle;
    public final BooleanValue showSpacebar;
    public final ModeOption arrowKeyStyle = new ModeOption("Arrow");

    public KeystrokesHudModule() {
        super("Keystrokes", HudModuleGroup.HUD, "keystrokes");
        this.keyStyle = ModeValue.create((Object)this, "Key Style", this.keyboardKeyStyle, this.keyboardKeyStyle, this.arrowKeyStyle);
        this.mouseButtonStyle = new ModeOption("Button");
        this.mouseIconStyle = new ModeOption("Icon");
        this.mouseStyle = ModeValue.create((Object)this, "Mouse Style", this.mouseButtonStyle, this.mouseButtonStyle, this.mouseIconStyle);
        this.showSpacebar = BooleanValue.create(this, "Show Spacebar", true);
        this.showCpsOnly = BooleanValue.create(this, "Show CPS Only", false);
        this.setSuffix("Shows when your movement keys or mouse buttons are pressed\nAs well as mouse clicks per second");
        this.addValue(this.keyStyle, this.mouseStyle, this.showSpacebar, this.showCpsOnly);
    }
}
