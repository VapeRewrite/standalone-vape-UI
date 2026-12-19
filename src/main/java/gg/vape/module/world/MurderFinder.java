package gg.vape.module.world;

import gg.vape.event.EventHandler;
import gg.vape.mapping.MappedClasses;
import gg.vape.module.Category;
import gg.vape.module.Mod;
import gg.vape.unmap.ItemLimitData;
import gg.vape.utils.TimerUtil;
import gg.vape.value.BooleanValue;
import gg.vape.value.LimitValue;
import gg.vape.value.NumberValue;
import gg.vape.value.OptionalLimitValue;
import gg.vape.wrapper.impl.EntityLivingBase;
import gg.vape.wrapper.impl.EntityPlayer;
import gg.vape.wrapper.impl.FontRenderer;
import gg.vape.wrapper.impl.Minecraft;
import gg.vape.wrapper.impl.ScaledResolution;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;

public class MurderFinder
extends Mod {
    private final OptionalLimitValue messages;
    private final BooleanValue callout;
    private final NumberValue delay;
    private final LimitValue murdererItems;

    public MurderFinder() {
        super("MurdererFinder", -11859, Category.WORLD, "Shows a list of suspected Murderers.");
        this.callout = BooleanValue.create(this, "Callout", false, "Calls out who the suspected murderer is in chat.");
        this.messages = OptionalLimitValue.createWithDescription(this, "murder-messages", "Messages", "Use %s to use the murderer's name", OptionalLimitValue.NEUTRAL_LIST_COLOR, Arrays.asList("%s is the murderer!", "i saw that %s!"));
        this.delay = NumberValue.createWithDescription(this, "Delay", "#", "ms", 0.0, 3100.0, 5000.0, "Delay between murderer callouts.");
        this.murdererItems = LimitValue.create(this, "murderer-items", "Murderer Items", LimitValue.BLOCK_LIST_COLOR, Arrays.asList(new ItemLimitData("swords"), new ItemLimitData("shovels"), new ItemLimitData("axes"), new ItemLimitData("pickaxes"), new ItemLimitData(288), new ItemLimitData(396), new ItemLimitData(421), new ItemLimitData(398), new ItemLimitData(369), new ItemLimitData(75), new ItemLimitData(50), new ItemLimitData(352)));
        this.callout.addDependentValues(this.delay, this.messages);
        this.addValue(this.callout, this.delay, this.messages, this.murdererItems);
    }
}
