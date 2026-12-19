package gg.vape.module.blatant;

import gg.vape.Vape;
import gg.vape.event.EventHandler;
import gg.vape.input.KeyBindingHelper;
import gg.vape.module.Category;
import gg.vape.module.Mod;
import gg.vape.unmap.ModeOption;
import gg.vape.unmap.ModeSelection;
import gg.vape.value.ModeValue;
import gg.vape.wrapper.impl.C03PacketPlayer;
import gg.vape.wrapper.impl.EntityPlayerSP;
import gg.vape.wrapper.impl.Minecraft;

public class NoFall
extends Mod {
    private final ModeValue mode;
    private static final long MODULE_ID = -4622334655389492929L;
    private final ModeOption antiCheatMode;
    private final ModeOption normalMode = new ModeOption("Normal");


    public NoFall() {
        super("NoFall", (int)MODULE_ID, Category.OTHER, "Prevents taking fall damage.\nThis may not bypass AntiCheats.");
        this.antiCheatMode = new ModeOption("AntiCheat");
        this.mode = ModeValue.create((Object)this, "Mode", "NoFall method to prevent you from taking fall damage.\nNormal - Works on vanilla/some anti-cheats (Does not Bypass AntiCheat)\nAntiCheat - Works and bypasses on various anti-cheats", (ModeSelection)this.normalMode, this.normalMode, this.antiCheatMode);
        this.addValue(this.mode);
    }
}
