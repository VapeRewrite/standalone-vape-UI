package gg.vape.module.world;

import gg.vape.Vape;
import gg.vape.event.EventHandler;
import gg.vape.module.Category;
import gg.vape.module.Mod;
import gg.vape.value.BooleanValue;
import gg.vape.value.NumberValue;
import gg.vape.value.OptionalLimitValue;
import gg.vape.wrapper.impl.Block;
import gg.vape.wrapper.impl.EntityPlayerSP;
import gg.vape.wrapper.impl.EnumWorldBlockLayer;
import gg.vape.wrapper.impl.Minecraft;
import java.util.ArrayList;
import java.util.List;
import gg.vape.event.impl.EventBlockFluidRender;
import gg.vape.event.impl.EventBlockLayerOverride;
import gg.vape.event.impl.EventBlockLayerRender;
import gg.vape.event.impl.EventBlockModelRender;
import gg.vape.event.impl.EventBlockRenderBounds;
import gg.vape.event.impl.EventBlockRenderColorOpacity;
import gg.vape.event.impl.EventBlockShouldRender;
import gg.vape.event.impl.EventChunkRenderRebuild;
import gg.vape.event.impl.EventPreRenderTick;
import gg.vape.event.impl.EventPreTick;
import gg.vape.event.impl.EventRenderWorldPassExecutorDrain;

public class XRay
extends Mod {
    private final NumberValue opacityValue;
    private static final long MODULE_ID_KEY = -2807609302372515841L;
    private final OptionalLimitValue blocksValue = OptionalLimitValue.create(this, "xray-blocks", "Xray Blocks", OptionalLimitValue.ALLOW_LIST_COLOR, "Gold Ore", "Iron Ore", "Diamond Ore", "Emerald Ore", "Lapis Lazuli Ore", "Gold Block", "Iron Block", "Diamond Block", "Emerald Block");
    private final BooleanValue caveModeValue;

    public XRay() {
        super("Xray", (int)MODULE_ID_KEY, Category.WORLD, "Renders whitelisted blocks through walls.");
        this.opacityValue = NumberValue.create((Object)this, "Opacity", "#", "", 0.0, 60.0, 255.0, 1.0);
        this.caveModeValue = BooleanValue.create(this, "Cave Mode", false, "Only shows ores that are exposed to air.");
        this.addValue(this.opacityValue, this.caveModeValue, this.blocksValue);
        this.opacityValue.addChangeListener(this::onOpacityChanged);
    }

    public int getOpacity() { return 0; }

    public boolean isTargetBlock(Block block) { return false; }

    public void onAmbientOcclusion(EventBlockRenderBounds eventBlockRenderBounds) {}

    public void onBlockFluidRender(EventBlockFluidRender eventBlockFluidRender) {}

    public void onBlockModelRender(EventBlockModelRender eventBlockModelRender) {}

    public void onBlockRenderColorOpacity(EventBlockRenderColorOpacity eventBlockRenderColorOpacity) {}

    public void onBlockRenderDecision(EventBlockLayerOverride eventBlockLayerOverride) {}

    public void onBlockRenderLayer(EventBlockLayerRender eventBlockLayerRender) {}

    public void onBlockSideRender(EventBlockShouldRender eventBlockShouldRender) {}

    public void onChunkRenderRebuild(EventChunkRenderRebuild eventChunkRenderRebuild) {}

    private void onOpacityChanged(NumberValue numberValue) {}
}
