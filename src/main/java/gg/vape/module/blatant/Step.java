package gg.vape.module.blatant;

import gg.vape.Vape;
import gg.vape.event.EventHandler;
import gg.vape.module.Category;
import gg.vape.module.Mod;
import gg.vape.threads.ResetTimerThread;
import gg.vape.wrapper.impl.CPacketPlayerPosition;
import gg.vape.wrapper.impl.EntityPlayerSP;
import gg.vape.wrapper.impl.Minecraft;
import java.awt.Color;

public class Step
extends Mod {
    private static final String NAME = "Step";

    public Step() {
        super(NAME, new Color(42, 175, 224).getRGB(), Category.OTHER);
    }
}
