package gg.vape.module.render;

import gg.vape.event.EventHandler;
import gg.vape.module.Category;
import gg.vape.module.Mod;
import gg.vape.module.render.search.SearchBlockChunkScanner;
import gg.vape.module.render.search.SearchBlockRenderEntry;
import gg.vape.rotation.LocalPlayerRotationUtil;
import gg.vape.ui.unmap.SearchBlock;
import gg.vape.utils.RotationUtil;
import gg.vape.utils.TimerUtil;
import gg.vape.utils.Vec3d;
import gg.vape.utils.datas.SearchResultData;
import gg.vape.utils.datas.SearchResultDataPool;
import gg.vape.utils.processors.SearchProcessor;
import gg.vape.utils.render.BufferedGuiRenderPrimitives;
import gg.vape.utils.render.BufferedRenderPrimitives;
import gg.vape.utils.render.GuiRenderPrimitives;
import gg.vape.utils.render.OpenGlBackendHolder;
import gg.vape.utils.render.RenderBatchState;
import gg.vape.utils.render.RenderUtil;
import gg.vape.utils.render.RenderUtils;
import gg.vape.value.BooleanValue;
import gg.vape.value.NumberValue;
import gg.vape.wrapper.impl.ActiveRenderInfo;
import gg.vape.wrapper.impl.EntityPlayerSP;
import gg.vape.wrapper.impl.ForgeVersion;
import gg.vape.wrapper.impl.Minecraft;
import gg.vape.wrapper.impl.RenderManager;
import java.awt.Color;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import org.lwjgl.opengl.GL11;
import gg.vape.event.impl.EventRender3D;
import gg.vape.event.impl.EventRenderTracers3D;

public class Search
extends Mod {
    private static final long MODULE_HASH = -323757894669395457L;
    private final NumberValue range;
    private final NumberValue dummyRange;
    private final BooleanValue onlyCaves;
    private final BooleanValue useTracers;

    public Search() {
        super("Search", (int)MODULE_HASH, Category.RENDER, "Draws outline around selected blocks\nAdd blocks in Search frame");
        this.range = NumberValue.create((Object)this, "Range", "#", "", 1.0, 50.0, 100.0, 1.0);
        this.dummyRange = NumberValue.create((Object)this, "-", "-", "-", 5.0, 5.0, 5.0, 1.0);
        this.onlyCaves = BooleanValue.create(this, "Only caves", false, "Only looks for ores exposed to air");
        this.useTracers = BooleanValue.create(this, "Use tracers", false, "Add tracers to search blocks");
        this.addValue(this.range, this.onlyCaves, this.useTracers);
        this.onlyCaves.addChangeListener(this::onOnlyCavesChanged);
    }

    public void addSearchBlock(SearchBlock searchBlock) {}

    private void onOnlyCavesChanged(BooleanValue booleanValue) {}

    public void removeSearchBlock(SearchBlock searchBlock) {}
}
