package gg.vape.module.render;

import gg.vape.module.Category;
import gg.vape.module.Mod;
import gg.vape.value.BooleanValue;
import gg.vape.value.LimitValue;
import gg.vape.value.NumberValue;
import java.util.Collections;

public class ItemESP
extends Mod {
    private final LimitValue allowedItems;
    private final BooleanValue autoScale;
    private final NumberValue scale;
    private final BooleanValue whitelistOnly;
    private final BooleanValue groupItems;
    private final BooleanValue showDistance = BooleanValue.create(this, "Distance", false, "Shows the distance of the item.");

    public ItemESP() {
        super("ItemESP", 48779, Category.RENDER, "Renders tags on dropped items.");
        this.groupItems = BooleanValue.create(this, "Group Items", false, "Groups items into easier to read tags.");
        this.autoScale = BooleanValue.create(this, "Auto Scale", true, "Automatically scales up tags\nthe further the distance.");
        this.whitelistOnly = BooleanValue.create(this, "Whitelist Only", false, "Only renders whitelisted items.");
        this.allowedItems = LimitValue.create(this, "itemesp-alloweditems", "Allowed Items", LimitValue.ALLOW_LIST_COLOR, Collections.emptyList());
        this.scale = NumberValue.create((Object)this, "Scale", "#.#", "", 0.1, 1.0, 1.5, 0.1);
        this.whitelistOnly.addDependentValues(this.allowedItems);
        this.addValue(this.showDistance, this.groupItems, this.autoScale, this.scale, this.whitelistOnly, this.allowedItems);
    }
}
