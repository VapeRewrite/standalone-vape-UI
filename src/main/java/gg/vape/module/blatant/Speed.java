package gg.vape.module.blatant;

import gg.vape.Vape;
import gg.vape.event.EventHandler;
import gg.vape.event.EventPriority;
import gg.vape.module.Category;
import gg.vape.module.Mod;
import gg.vape.module.blatant.speed.BhopSpeed;
import gg.vape.module.blatant.speed.MineplexSpeed;
import gg.vape.unmap.ModeSelection;
import gg.vape.value.ModeValue;
import gg.vape.value.SubModuleValue;
import gg.vape.wrapper.impl.EntityPlayerSP;
import gg.vape.wrapper.impl.Minecraft;
import gg.vape.wrapper.impl.PotionRegistry;
import gg.vape.event.impl.EventMove;
import gg.vape.event.impl.EventPreMotion;

public class Speed
extends Mod {
    private final SubModuleValue antiCheatBMode = new MineplexSpeed(this, "AntiCheat B").getSelectionValue();
    private final ModeValue mode;
    private final SubModuleValue bhopMode = new BhopSpeed(this, "Bhop").getSelectionValue();

    public Speed() {
        super("Speed", 49630, Category.HIDDEN, "Increases your movement with various methods.");
        this.mode = ModeValue.create((Object)this, "Mode", "Speed mode to use.\nAntiCheat B works on various servers\nBhop - Bypasses Old NCP", (ModeSelection)this.bhopMode, this.antiCheatBMode, this.bhopMode);
        this.addValue(this.mode);
    }


    public double lastHorizontalDistance;

    public double moveSpeed;

    public int stage;

    public double defaultSpeed() { return 0.0d; }

    public void strafe(EventMove eventMove, double speed, EntityPlayerSP player) {}
}
