package gg.vape.module.world;

import gg.vape.module.Category;
import gg.vape.module.Mod;
import gg.vape.value.BooleanValue;
import gg.vape.value.LimitValue;
import gg.vape.value.RandomValue;
import java.util.Collections;

public class ChestSteal
extends Mod {
    private final BooleanValue shuffle;
    private final LimitValue blacklist;
    private final BooleanValue keepOpen;
    private final RandomValue clickDelay;
    private final BooleanValue checkMenu = BooleanValue.create(this, "Check in menu", false, "This will attempt to ignore Menus such as\nServer selectors, and settings inventory menus\nThis may not work 100% on all servers");
    private final BooleanValue bestOnly = BooleanValue.create(this, "Best only", false, "Only takes an item if it is better than what you have equipped.");

    public ChestSteal() {
        super("ChestSteal", -208, Category.WORLD, "Take items upon opening a chest");
        this.keepOpen = BooleanValue.create(this, "Keep open", false, "Keep chest open after clearing");
        this.shuffle = BooleanValue.create(this, "Shuffle", false, "Take items in a random order");
        this.clickDelay = RandomValue.createWithIncrement(this, "Click delay", "#", "", 50.0, 150.0, 200.0, 300.0, 5.0);
        this.blacklist = LimitValue.create(this, "cheatsteal-blacklisted", "Blacklisted", LimitValue.BLOCK_LIST_COLOR, Collections.emptyList());
        this.addValue(this.checkMenu, this.bestOnly, this.keepOpen, this.shuffle, this.clickDelay, this.blacklist);
    }
}
