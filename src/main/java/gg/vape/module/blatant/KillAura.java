package gg.vape.module.blatant;

import gg.vape.Vape;
import gg.vape.config.ClientSettings;
import gg.vape.event.EventHandler;
import gg.vape.event.EventPriority;
import gg.vape.mapping.MappedClasses;
import gg.vape.module.Category;
import gg.vape.module.Mod;
import gg.vape.unmap.ModeOption;
import gg.vape.unmap.ModeSelection;
import gg.vape.utils.EntityAngleComparator;
import gg.vape.utils.EntityArmorValueComparator;
import gg.vape.utils.EntityDistanceComparator;
import gg.vape.utils.EntityEquipmentValueComparator;
import gg.vape.utils.EntityHealthComparator;
import gg.vape.utils.RotationUtil;
import gg.vape.utils.render.RenderUtil;
import gg.vape.utils.render.RenderUtils;
import gg.vape.value.BooleanValue;
import gg.vape.value.ColorValue;
import gg.vape.value.EntityTargetFilterValue;
import gg.vape.value.LimitValue;
import gg.vape.value.ModeValue;
import gg.vape.value.NumberValue;
import gg.vape.value.RandomClickDelayValue;
import gg.vape.value.Value;
import gg.vape.wrapper.impl.Entity;
import gg.vape.wrapper.impl.EntityLivingBase;
import gg.vape.wrapper.impl.EntityPlayerSP;
import gg.vape.wrapper.impl.ForgeVersion;
import gg.vape.wrapper.impl.Item;
import gg.vape.wrapper.impl.ItemStack;
import gg.vape.wrapper.impl.KeyBinding;
import gg.vape.wrapper.impl.Minecraft;
import gg.vape.wrapper.impl.Screen;
import gg.vape.wrapper.impl.TitledScreen;
import gg.vape.wrapper.impl.WorldClient;
import java.awt.Color;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import gg.vape.event.impl.EventPrePlayerTick;
import gg.vape.event.impl.EventRender3D;

public class KillAura
extends Mod {
    public final LimitValue allowedItems;
    public final BooleanValue guiCheck;
    public final ModeOption yawMode;
    public final NumberValue swingRange;
    public final BooleanValue showTarget;
    public final NumberValue attackRange;
    public final BooleanValue disableOnDeath;
    public final NumberValue maxAngle;
    public final NumberValue maxTargets;
    public final ModeOption armorMode;
    private final ColorValue attackColor;
    public final BooleanValue perfectSwing;
    public final RandomClickDelayValue attackRate;
    public final ModeOption healthMode;
    private static final long MODULE_ID = 3138688411160482102L;
    public final EntityTargetFilterValue targetFilter = EntityTargetFilterValue.createForModule(this);
    public ModeValue targetMode;
    public final BooleanValue requireMouseDown;
    public final ModeOption threatMode;
    private final ColorValue targetColor;
    private final ModeOption distanceMode;
    public final BooleanValue limitToItems;

    public KillAura() {
        super("Killaura", (int)MODULE_ID, Category.OTHER, "Attack players around you\nwithout aiming at them.");
        this.swingRange = NumberValue.create(this, "Swing range", "#.#", "", 0.0, 4.0, 6.0);
        this.attackRange = NumberValue.create(this, "Attack range", "#.#", "", 0.0, 3.5, 6.0);
        this.requireMouseDown = BooleanValue.create(this, "Require mouse down", false);
        this.disableOnDeath = BooleanValue.create(this, "Disable on death", false);
        this.showTarget = BooleanValue.create(this, "Show target", false);
        this.limitToItems = BooleanValue.create(this, "Limit to items", false, "Killaura functions only while holding selected items");
        this.guiCheck = BooleanValue.create(this, "GUI check", true, "Does not attack when inside of a GUI.");
        this.perfectSwing = BooleanValue.create(this, "Perfect swing", false, "Attacks perfectly on 1.9+ combat servers.\n(1.12.2 Only)");
        this.attackRate = RandomClickDelayValue.create(this, "Attacks per Second", "#.#", "", 1.0, 6.0, 13.0, 20.0);
        this.maxAngle = NumberValue.create((Object)this, "Max angle", "#", "", 1.0, 90.0, 360.0, 5.0);
        this.maxTargets = NumberValue.create((Object)this, "Max targets", "#", "", 1.0, 1.0, 6.0, 1.0);
        this.targetColor = ColorValue.createWithAlpha(this, "Target Color", new Color(255, 200, 112), 50);
        this.attackColor = ColorValue.create(this, "Attack Color", new Color(255, 0, 0, 100));
        this.distanceMode = new ModeOption("Distance");
        this.yawMode = new ModeOption("Yaw");
        this.armorMode = new ModeOption("Armor");
        this.threatMode = new ModeOption("Threat");
        this.healthMode = new ModeOption("Health");
        this.allowedItems = LimitValue.create(this, "killaura-alloweditems", "Allowed Items", LimitValue.ALLOW_LIST_COLOR, Collections.emptyList());
        this.targetMode = ModeValue.create((Object)this, "Target Mode", "How Killaura should prioritize targets.\nArmor/Threat will default to Distance for non player targets.", (ModeSelection)this.distanceMode, this.distanceMode, this.yawMode, this.armorMode, this.threatMode, this.healthMode);
        this.addValue(this.targetFilter, this.attackRate, this.swingRange, this.attackRange,
                this.maxAngle, this.maxTargets, this.targetMode);
        this.showTarget.addDependentValues(this.targetColor, this.attackColor);
        this.addValue(new Value[]{this.disableOnDeath, this.requireMouseDown, this.guiCheck,
                this.showTarget, this.targetColor, this.attackColor,
                this.limitToItems.addDependentValues(this.allowedItems), this.allowedItems});
        this.swingRange.addChangeListener(numberValue -> {
            if (!atomicBoolean.get() && (Double)numberValue.getValue() < (Double)this.attackRange.getValue()) {
                atomicBoolean.set(true);
                numberValue.setValue((Double)this.attackRange.getValue() + numberValue.getIncrement());
                atomicBoolean.set(false);
            }
        });
        this.attackRange.addChangeListener(numberValue -> {
            if (!atomicBoolean.get() && (Double)numberValue.getValue() > (Double)this.swingRange.getValue()) {
                atomicBoolean.set(true);
                numberValue.setValue((Double)this.swingRange.getValue() - numberValue.getIncrement());
                atomicBoolean.set(false);
            }
        });
    }

    AtomicBoolean atomicBoolean;

    public List<EntityLivingBase> targets;
}
