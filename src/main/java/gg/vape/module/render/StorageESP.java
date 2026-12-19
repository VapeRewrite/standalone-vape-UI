package gg.vape.module.render;

import gg.vape.event.EventHandler;
import gg.vape.mapping.MappedClasses;
import gg.vape.module.Category;
import gg.vape.module.Mod;
import gg.vape.utils.datas.HSBAData;
import gg.vape.utils.datas.HSBData;
import gg.vape.utils.render.OpenGlBackendHolder;
import gg.vape.utils.render.RenderUtil;
import gg.vape.utils.render.RenderUtils;
import gg.vape.value.BooleanValue;
import gg.vape.value.ColorValue;
import gg.vape.wrapper.impl.ForgeVersion;
import gg.vape.wrapper.impl.Minecraft;
import gg.vape.wrapper.impl.RenderManager;
import gg.vape.wrapper.impl.TileEntity;
import gg.vape.wrapper.impl.TileEntityChest;
import gg.vape.wrapper.impl.TileEntityOpenedChest;
import java.awt.Color;
import org.lwjgl.opengl.GL11;

public class StorageESP
extends Mod {
    private final ColorValue chestColor;
    private final BooleanValue renderDropper;
    private final ColorValue hopperColor;
    private final BooleanValue renderHopper;
    private final BooleanValue renderEnderchests;
    private final BooleanValue renderTrappedChests;
    private final ColorValue enderChestColor;
    private static final long MODULE_ID = -6638498230915768526L;
    private final BooleanValue renderChests;
    private final ColorValue dispenserColor;
    private final ColorValue trappedChestColor;
    private final BooleanValue renderFurnace;
    private final ColorValue shulkerColor;
    private final BooleanValue renderDispenser;
    private final BooleanValue renderShulker;
    private final ColorValue furnaceColor;
    private final ColorValue dropperColor;
    private final BooleanValue outlineOpen = BooleanValue.create(this, "Outline open", true, "Outlines open chests by contrasting color");

    public StorageESP() {
        super("StorageESP", (int)MODULE_ID, Category.RENDER);
        this.renderChests = BooleanValue.create(this, "Render Chests", true);
        this.renderTrappedChests = BooleanValue.create(this, "Render Trapped Chests", true);
        this.renderEnderchests = BooleanValue.create(this, "Render Enderchests", false);
        this.renderHopper = BooleanValue.create(this, "Render Hopper", false);
        this.renderFurnace = BooleanValue.create(this, "Render Furnace", false);
        this.renderDispenser = BooleanValue.create(this, "Render Dispenser", false);
        this.renderDropper = BooleanValue.create(this, "Render Dropper", false);
        this.renderShulker = BooleanValue.create(this, "Render Shulker", false);
        this.chestColor = ColorValue.create(this, "Chest Color", new Color(1, 255, 146, 100));
        this.trappedChestColor = ColorValue.create(this, "Chest Color", new Color(255, 0, 0, 100));
        this.enderChestColor = ColorValue.create(this, "Ender Chest Color", new Color(126, 21, 156, 100));
        this.hopperColor = ColorValue.create(this, "Hopper Color", new Color(138, 138, 138, 255));
        this.furnaceColor = ColorValue.create(this, "Furnace Color", new Color(90, 90, 90, 255));
        this.dispenserColor = ColorValue.create(this, "Dispenser Color", new Color(1, 20, 200, 100));
        this.dropperColor = ColorValue.create(this, "Dropper Color", new Color(70, 200, 200, 100));
        this.shulkerColor = ColorValue.create(this, "Shulker Color", new Color(255, 255, 255, 100));
        this.renderChests.addDependentValues(this.chestColor);
        this.renderTrappedChests.addDependentValues(this.trappedChestColor);
        this.renderEnderchests.addDependentValues(this.enderChestColor);
        this.renderHopper.addDependentValues(this.hopperColor);
        this.renderFurnace.addDependentValues(this.furnaceColor);
        this.renderDispenser.addDependentValues(this.dispenserColor);
        this.renderDropper.addDependentValues(this.dropperColor);
        this.renderShulker.addDependentValues(this.shulkerColor);
        this.addValue(this.outlineOpen, this.renderChests, this.chestColor, this.renderTrappedChests, this.trappedChestColor, this.renderEnderchests, this.enderChestColor, this.renderHopper, this.hopperColor, this.renderFurnace, this.furnaceColor, this.renderDispenser, this.dispenserColor, this.renderDropper, this.dropperColor);
    }

}
