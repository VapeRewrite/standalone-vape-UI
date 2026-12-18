package gg.vape.ui.click.frame;

import func.skidline.RectData;
import gg.vape.Vape;
import gg.vape.input.MouseInput;
import gg.vape.mapping.MappedClasses;
import gg.vape.module.none.ClientSettings;
import gg.vape.ui.click.GuiMouseEvent;
import gg.vape.ui.click.MouseButton;
import gg.vape.ui.click.MousePosition;
import gg.vape.ui.click.animation.ColorAnimation;
import gg.vape.ui.click.component.ColorDividerComponent;
import gg.vape.ui.click.component.GuiComponent;
import gg.vape.ui.click.frame.FrameHeaderComponent;
import gg.vape.ui.click.frame.FrameScrollbarPlacement;
import gg.vape.ui.click.layout.ComponentLayout;
import gg.vape.utils.render.GuiRenderPrimitives;
import gg.vape.utils.render.RenderUtils;
import gg.vape.wrapper.impl.Util;
import java.awt.Color;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import org.jetbrains.annotations.Nullable;
import org.lwjgl.opengl.GLContext;

public abstract class FrameComponent
extends GuiComponent {
    private static final String DEFAULT_HEADER_LAYOUT_CONSTRAINTS = "wrap";
    private FrameHeaderComponent headerComponent;
    private static int legacyIntegerState;
    @Nullable
    private Color backgroundColorOverride;
    private boolean usesPositiveScrollOffsets;
    private boolean includeSuppressedChildrenOnPendingRefresh;
    private double scrollOffset;
    private static final int DEFAULT_SHADOW_SIZE = 67;
    private boolean layoutRefreshPending;
    private boolean clipChildrenToViewport;
    protected RectData scrollbarThumbBounds;
    private double scrollBottomOverlayHeight;
    protected boolean scrollableState;
    private boolean highlightOutlineEnabled;
    private boolean refreshRequested;
    private boolean scrollbarDragging;
    private FrameScrollbarPlacement scrollbarPlacement;
    private boolean headerBottomPaddingEnabled;
    private boolean headerBackgroundWhenFrameBackgroundDisabled;
    private boolean scrollbarTrackVisible;
    private ComponentLayout componentLayout;
    protected RectData scrollbarTrackBounds;
    private boolean scrollBottomOverlayEnabled;
    private boolean blatantMod;
    private int shadowSize;
    private boolean usesDisabledOverlayColorsForScrollbar;
    private double viewportHeight = 300.0;
    private boolean headerBackgroundEnabled;
    private ColorAnimation scrollbarThumbColorAnimation;
    private RectData clipBounds;
    private MousePosition lastScrollbarMousePosition;
    private ColorAnimation scrollbarTrackColorAnimation;
    private ColorDividerComponent scrollbarDivider;
    private boolean includeSuppressedChildrenOnRequestedRefresh;

    public void offsetChildrenVertically(double offset) {
        for (GuiComponent guiComponent : this.getChildren()) {
            if (guiComponent instanceof FrameHeaderComponent) continue;
            guiComponent.setY(this.getComponentLayout().getComponentBounds().get(guiComponent).W() + offset);
        }
    }

    @Deprecated
    public void T(double offset) {
        this.offsetChildrenVertically(offset);
    }

    public RectData getScrollbarTrackBounds() {
        return this.scrollbarTrackBounds;
    }

    @Deprecated
    public RectData s$src$Lfunc_skidline_RectData_$1a7j2ql() {
        return this.getScrollbarTrackBounds();
    }

    public void setScrollbarPlacement(FrameScrollbarPlacement frameScrollbarPlacement) {
        this.scrollbarPlacement = frameScrollbarPlacement;
    }

    @Deprecated
    public void F(FrameScrollbarPlacement frameScrollbarPlacement) {
        this.setScrollbarPlacement(frameScrollbarPlacement);
    }

    public void setDisabledOverlayColorsForScrollbar(boolean enabled) {
        this.usesDisabledOverlayColorsForScrollbar = enabled;
        this.updateScrollbarColors();
    }

    @Deprecated
    public void I(boolean bl) {
        this.setDisabledOverlayColorsForScrollbar(bl);
    }

    public void setBackgroundColorOverride(@Nullable Color color) {
        this.backgroundColorOverride = color;
    }

    @Deprecated
    public void g(@Nullable Color color) {
        this.setBackgroundColorOverride(color);
    }

    public static int getLegacyIntegerState() {
        return legacyIntegerState;
    }

    @Deprecated
    public static int k$src$I$if6wzo() {
        return FrameComponent.getLegacyIntegerState();
    }

    public void moveChild(GuiComponent guiComponent, GuiComponent guiComponent2) {
        this.componentLayout.replaceComponent(guiComponent, guiComponent2);
        this.refreshLayoutAfterChildrenChange();
    }

    @Deprecated
    public void m(GuiComponent guiComponent, GuiComponent guiComponent2) {
        this.moveChild(guiComponent, guiComponent2);
    }

    public void setScrollbarTrackVisible(boolean visible) {
        this.scrollbarTrackVisible = visible;
    }

    @Deprecated
    public void T(boolean bl) {
        this.setScrollbarTrackVisible(bl);
    }

    public void refreshLayoutAndChildren(boolean includeSuppressedChildren) {
        try {
            if (GuiRenderPrimitives.V()) {
                long l = Util.glfwGetCurrentContext();
                if (l == 0L) {
                    throw new Exception("");
                }
            } else if (MappedClasses.Y2 != null) {
                GLContext.getCapabilities();
            }
        }
        catch (Exception exception) {
            this.requestLayoutRefresh(includeSuppressedChildren);
            return;
        }
        this.getComponentLayout().resetLayout();
        this.getComponentLayout().layoutComponents();
        this.updateScrollableState();
        if (this.scrollableState) {
            this.setScrollOffset(this.getScrollOffset());
        }
        for (GuiComponent guiComponent : this.getChildren()) {
            if (!(guiComponent instanceof FrameComponent)) continue;
            FrameComponent frameComponent = (FrameComponent)guiComponent;
            frameComponent.updateChildClipping();
            if (frameComponent.isChildRenderingSuppressed() && !includeSuppressedChildren) continue;
            frameComponent.refreshLayoutAndChildren(includeSuppressedChildren);
        }
    }

    @Deprecated
    public void H(boolean includeSuppressedChildren) {
        this.refreshLayoutAndChildren(includeSuppressedChildren);
    }

    public void setComponentLayout(ComponentLayout componentLayout) {
        this.componentLayout = componentLayout;
    }

    @Deprecated
    public void N(ComponentLayout componentLayout) {
        this.setComponentLayout(componentLayout);
    }

    public Color getBackgroundColor() {
        return this.backgroundColorOverride != null ? this.backgroundColorOverride : FrameComponent.J.s;
    }

    @Deprecated
    public Color v$src$Ljava_awt_Color_$1s755as() {
        return this.getBackgroundColor();
    }

    @Deprecated
    public void X(boolean bl) {
        this.setIncludeSuppressedChildrenOnPendingRefresh(bl);
    }

    public void setIncludeSuppressedChildrenOnPendingRefresh(boolean enabled) {
        this.includeSuppressedChildrenOnPendingRefresh = enabled;
    }

    @Deprecated
    public void E(boolean bl) {
        this.setScrollBottomOverlayEnabled(bl);
    }

    public void setScrollBottomOverlayEnabled(boolean enabled) {
        this.scrollBottomOverlayEnabled = enabled;
    }

    public void setHeaderBottomPaddingEnabled(boolean enabled) {
        this.headerBottomPaddingEnabled = enabled;
    }

    @Deprecated
    public void r(boolean enabled) {
        this.setHeaderBottomPaddingEnabled(enabled);
    }

    static {
        FrameComponent.setLegacyIntegerState(67);
    }

    @Deprecated
    public boolean s$src$Z$ijla57() {
        return this.includesSuppressedChildrenOnPendingRefresh();
    }

    public boolean includesSuppressedChildrenOnPendingRefresh() {
        return this.includeSuppressedChildrenOnPendingRefresh;
    }

    public void setScrollable(boolean scrollable) {
        this.scrollableState = scrollable;
    }

    @Deprecated
    public void D(boolean bl) {
        this.setScrollable(bl);
    }

    public boolean hasHeaderBottomPadding() {
        return this.headerBottomPaddingEnabled;
    }

    @Deprecated
    public boolean g$src$Z$iczr0v() {
        return this.hasHeaderBottomPadding();
    }

    public void setHeaderBackgroundEnabled(boolean enabled) {
        this.headerBackgroundEnabled = enabled;
    }

    @Deprecated
    public void s(boolean enabled) {
        this.setHeaderBackgroundEnabled(enabled);
    }

    public boolean isHeaderBackgroundEnabled() {
        return this.headerBackgroundEnabled;
    }

    public void setHeaderBackgroundWhenFrameBackgroundDisabled(boolean enabled) {
        this.headerBackgroundWhenFrameBackgroundDisabled = enabled;
    }

    public boolean isHeaderBackgroundWhenFrameBackgroundDisabled() {
        return this.headerBackgroundWhenFrameBackgroundDisabled;
    }

    public boolean usesPositiveScrollOffsets() {
        return this.usesPositiveScrollOffsets;
    }

    public int getShadowSize() {
        return this.shadowSize;
    }

    @Deprecated
    public int u$src$I$ikouxa() {
        return this.getShadowSize();
    }

    public double getScrollOffset() {
        return this.scrollOffset;
    }

    @Deprecated
    public double J$src$D$hx1pag() {
        return this.getScrollOffset();
    }

    public void setHighlightOutlineEnabled(boolean bl) {
        this.highlightOutlineEnabled = bl;
    }

    @Deprecated
    public void a(boolean bl) {
        this.setHighlightOutlineEnabled(bl);
    }

    @Override
    public boolean containsPoint(double x, double y) {
        return this.getBounds().J(x, y);
    }

    @Deprecated
    public boolean G(double x, double y) {
        return this.containsPoint(x, y);
    }

    public void requestLayoutRefresh(boolean includeSuppressedChildren) {
        this.refreshRequested = true;
        this.includeSuppressedChildrenOnRequestedRefresh = includeSuppressedChildren;
    }

    @Deprecated
    public void F(boolean includeSuppressedChildren) {
        this.requestLayoutRefresh(includeSuppressedChildren);
    }

    public void setHeaderComponent(FrameHeaderComponent frameHeaderComponent) {
        this.headerComponent = frameHeaderComponent;
        this.addChildWithLayout(frameHeaderComponent, DEFAULT_HEADER_LAYOUT_CONSTRAINTS);
    }

    @Deprecated
    public void Y(FrameHeaderComponent frameHeaderComponent) {
        this.setHeaderComponent(frameHeaderComponent);
    }

    public boolean isScrollable() {
        return this.scrollableState;
    }

    @Deprecated
    public boolean k$src$Z$if6xeb() {
        return this.isScrollable();
    }

    public boolean isHighlightOutlineEnabled() {
        return this.highlightOutlineEnabled;
    }

    @Deprecated
    public boolean Q$src$Z$i0w9yx() {
        return this.isHighlightOutlineEnabled();
    }

    private void refreshDescendantFrameLayouts(GuiComponent guiComponent, boolean includeSuppressedChildren) {
        for (GuiComponent guiComponent2 : guiComponent.getChildren()) {
            if (!(guiComponent2 instanceof FrameComponent)) continue;
            FrameComponent frameComponent = (FrameComponent)guiComponent2;
            frameComponent.updateChildClipping();
            if (frameComponent.isChildRenderingSuppressed() && !includeSuppressedChildren) continue;
            frameComponent.refreshLayoutAndChildren(includeSuppressedChildren);
            this.refreshDescendantFrameLayouts(frameComponent, includeSuppressedChildren);
        }
    }

    @Override
    public void addChildren(GuiComponent ... guiComponentArray) {
        for (GuiComponent guiComponent : guiComponentArray) {
            this.addChildWithLayout(guiComponent, new Object[0]);
        }
    }

    @Override
    public void F() {
    }

    public ComponentLayout getComponentLayout() {
        return this.componentLayout;
    }

    @Deprecated
    public ComponentLayout l$src$Lgg_vape_ui_click_layout_ComponentLayout_$di1tij() {
        return this.getComponentLayout();
    }

    public double getScrollBottomOverlayHeight() {
        return this.scrollBottomOverlayHeight;
    }

    @Deprecated
    public double O$src$D$hzso99() {
        return this.getScrollBottomOverlayHeight();
    }

    public void setLayoutRefreshPending(boolean pending) {
        this.layoutRefreshPending = pending;
    }

    @Deprecated
    public void k(boolean bl) {
        this.setLayoutRefreshPending(bl);
    }

    @Override
    public void removeMarkedChildren() {
        CopyOnWriteArrayList<GuiComponent> copyOnWriteArrayList = new CopyOnWriteArrayList<GuiComponent>(this.getChildren());
        for (GuiComponent guiComponent : copyOnWriteArrayList) {
            if (!guiComponent.isRemovable()) continue;
            this.removeChild(guiComponent);
        }
    }

    private void updateScrollableState() {
        this.scrollableState = this.getComponentLayout().getContentHeight() >= this.getViewportHeight() && this.clipChildrenToViewport;
    }

    public void setUsesPositiveScrollOffsets(boolean enabled) {
        this.usesPositiveScrollOffsets = enabled;
    }

    @Deprecated
    public void w(boolean enabled) {
        this.setUsesPositiveScrollOffsets(enabled);
    }

    @Override
    public List<GuiComponent> getChildren() {
        return this.componentLayout.getComponents();
    }

    @Deprecated
    @Override
    public List<GuiComponent> f() {
        return this.getChildren();
    }

    private void updateScrollbarDrag() {
        if (!this.scrollbarDragging) {
            return;
        }
        if (!MouseInput.isButtonDown(MouseButton.LEFT_CLICK.ordinal())) {
            this.scrollbarDragging = false;
            return;
        }
        double d = this.getComponentLayout().getContentHeight();
        MousePosition mousePosition = RenderUtils.h();
        double d2 = mousePosition.screenY - this.lastScrollbarMousePosition.screenY;
        this.lastScrollbarMousePosition = mousePosition;
        this.setScrollOffset(this.scrollOffset - (d2 *= d / this.getViewportHeight()));
    }

    public FrameHeaderComponent getHeaderComponent() {
        return this.headerComponent;
    }

    @Deprecated
    public FrameHeaderComponent j$src$Lgg_vape_ui_click_frame_FrameHeaderComponent_$175vsfc() {
        return this.getHeaderComponent();
    }

    public boolean isScrollbarTrackVisible() {
        return this.scrollbarTrackVisible;
    }

    @Deprecated
    public boolean v$src$Z$il8nxa() {
        return this.isScrollbarTrackVisible();
    }

    public static int R$src$I$i1g25n() {
        int n = FrameComponent.k$src$I$if6wzo();
        return 0;
    }

    public RectData getScrollbarThumbBounds() {
        return this.scrollbarThumbBounds;
    }

    @Deprecated
    public RectData N$src$Lfunc_skidline_RectData_$1o0utwi() {
        return this.getScrollbarThumbBounds();
    }

    private void updateScrollbarColors() {
        if (this.usesDisabledOverlayColorsForScrollbar) {
            Color color = this.getDisabledOverlayColor();
            Color color2 = color.darker();
            Color color3 = color.brighter();
            this.scrollbarTrackColorAnimation = new ColorAnimation(0.15, new Color(Math.min(color.getRed(), 255), Math.min(color.getGreen(), 255), Math.min(color.getBlue(), 255), 0), color2);
            this.scrollbarThumbColorAnimation = new ColorAnimation(0.15, new Color(Math.min(color.getRed() + 5, 255), Math.min(color.getGreen() + 5, 255), Math.min(color.getBlue() + 5, 255), 30), color3);
        } else {
            this.scrollbarTrackColorAnimation = new ColorAnimation(0.15, new Color(FrameComponent.J.m.getRed(), FrameComponent.J.m.getGreen(), FrameComponent.J.m.getBlue(), 0), FrameComponent.J.m);
            this.scrollbarThumbColorAnimation = new ColorAnimation(0.15, new Color(FrameComponent.J.l.getRed(), FrameComponent.J.l.getGreen(), FrameComponent.J.l.getBlue(), 30), FrameComponent.J.l);
        }
    }

    protected void renderScrollBottomOverlay() {
        double d = this.getComponentWidth();
        double d2 = this.scrollBottomOverlayHeight;
        double d3 = this.getY() + this.getRenderedHeight() - d2;
        Color color = this.getBackgroundColor();
        GuiRenderPrimitives.C(this.getX(), d3, d, d2, color);
    }

    @Deprecated
    protected void R$src$V$i1g2gu() {
        this.renderScrollBottomOverlay();
    }

    public void translateChildren(double d, double d2) {
        for (GuiComponent guiComponent : this.getChildren()) {
            guiComponent.setX(guiComponent.getX() + d);
            guiComponent.setY(guiComponent.getY() + d2);
            if (!(guiComponent instanceof FrameComponent)) continue;
            ((FrameComponent)guiComponent).translateChildren(d, d2);
        }
    }

    @Deprecated
    public void R(double d, double d2) {
        this.translateChildren(d, d2);
    }

    public boolean isLayoutRefreshPending() {
        return this.layoutRefreshPending;
    }

    @Deprecated
    public boolean z$src$Z$infuaq() {
        return this.isLayoutRefreshPending();
    }

    public boolean usesDisabledOverlayColorsForScrollbar() {
        return this.usesDisabledOverlayColorsForScrollbar;
    }

    @Deprecated
    public boolean F$src$Z$huujfy() {
        return this.usesDisabledOverlayColorsForScrollbar();
    }

    public void setBlatantMod(boolean blatantMod) {
        this.blatantMod = blatantMod;
    }

    @Deprecated
    public void m(boolean bl) {
        this.setBlatantMod(bl);
    }

    @Override
    public void dispatchMouseEvent(GuiMouseEvent guiMouseEvent) {
        if (this.scrollbarThumbBounds.J(guiMouseEvent.getX(), guiMouseEvent.getY())) {
            this.lastScrollbarMousePosition = RenderUtils.h();
            this.scrollbarDragging = true;
            return;
        }
        if (this.scrollbarTrackBounds.J(guiMouseEvent.getX(), guiMouseEvent.getY())) {
            this.lastScrollbarMousePosition = (double)guiMouseEvent.getY() > this.scrollbarThumbBounds.W() ? new MousePosition((int)this.scrollbarThumbBounds.o(), (int)(this.scrollbarThumbBounds.W() + this.scrollbarThumbBounds.R())) : new MousePosition((int)this.scrollbarThumbBounds.o(), (int)this.scrollbarThumbBounds.W());
            this.scrollbarDragging = true;
            return;
        }
        super.dispatchMouseEvent(guiMouseEvent);
    }

    public void setClipBounds(RectData rectData) {
        this.clipBounds = rectData;
    }

    @Deprecated
    public void h(RectData rectData) {
        this.setClipBounds(rectData);
    }

    @Override
    public RectData getBounds() {
        if (this.scrollableState) {
            return new RectData(this.getX(), this.getY(), this.getComponentWidth(), this.getViewportHeight());
        }
        return new RectData(this.getX(), this.getY(), this.getComponentWidth(), this.getRenderedHeight());
    }

    @Override
    public void u() {
        this.renderFrameContents();
    }

    public void onFrameComponentUpdate() {
        this.Y();
    }

    @Deprecated
    public void Y() {
    }

    public static void setLegacyIntegerState(int value) {
        legacyIntegerState = value;
    }

    @Deprecated
    public static void C(int value) {
        FrameComponent.setLegacyIntegerState(value);
    }

    public boolean isScrollBottomOverlayEnabled() {
        return this.scrollBottomOverlayEnabled;
    }

    @Deprecated
    public boolean H$src$Z$hvy4mo() {
        return this.isScrollBottomOverlayEnabled();
    }

    @Override
    public void I() {
        if (this.refreshRequested) {
            this.refreshLayoutAndChildren(this.includeSuppressedChildrenOnRequestedRefresh);
            this.refreshRequested = false;
        }
        this.updateFrameState();
    }

    public ArrayList<GuiComponent> appendDescendants(ArrayList<GuiComponent> components, int startIndex) {
        int previousSize = components.size();
        for (int i = startIndex; i < previousSize; ++i) {
            components.addAll(components.get(i).getChildren());
        }
        if (components.size() > previousSize) {
            return this.appendDescendants(components, previousSize - 1);
        }
        return components;
    }

    @Deprecated
    public ArrayList<GuiComponent> X(ArrayList<GuiComponent> components, int startIndex) {
        return this.appendDescendants(components, startIndex);
    }

    public void setViewportHeightToContent() {
        this.setViewportHeight(Double.MAX_VALUE);
    }

    @Deprecated
    public void C$src$V$nadrmg() {
        this.setViewportHeightToContent();
    }

    public void setScrollBottomOverlayHeight(double height) {
        this.scrollBottomOverlayHeight = height;
    }

    @Deprecated
    public void f(double height) {
        this.setScrollBottomOverlayHeight(height);
    }

    public void applyScrollOffset(double d) {
        double d2 = this.getComponentLayout().getContentHeight();
        if (this.usesPositiveScrollOffsets) {
            if (d < 0.0) {
                d = 0.0;
            }
            if (d > d2 - this.getViewportHeight()) {
                d = d2 - this.getViewportHeight();
            }
        } else {
            if (d > 0.0) {
                d = 0.0;
            }
            if (d < -(d2 - this.getViewportHeight())) {
                d = -(d2 - this.getViewportHeight());
            }
        }
        if (this.usesPositiveScrollOffsets) {
            if (d < 0.0) {
                d = 0.0;
            }
        } else if (d > 0.0) {
            d = 0.0;
        }
        this.scrollOffset = d;
        for (GuiComponent guiComponent : this.getChildren()) {
            if (guiComponent instanceof FrameHeaderComponent) continue;
            double d3 = this.getComponentLayout().getComponentBounds().get(guiComponent).W();
            double d4 = d3 + d;
            guiComponent.setY(d4);
        }
        this.updateChildClipping();
    }

    @Deprecated
    public void b(double d) {
        this.applyScrollOffset(d);
    }

    public void setClipChildrenToViewport(boolean enabled) {
        this.clipChildrenToViewport = enabled;
    }

    @Deprecated
    public void N(boolean bl) {
        this.setClipChildrenToViewport(bl);
    }

    public void renderFrameBackground(boolean useViewportHeight) {
        double d = this.headerBottomPaddingEnabled ? 2.0 : 0.0;
        GuiRenderPrimitives.p(this.getX(), this.getY(), this.getComponentWidth(), useViewportHeight ? this.getViewportHeight() + d : this.getComponentHeight() + d, this.getDisabledOverlayColor(), this.headerBackgroundEnabled && this.getHeaderComponent() != null, 1.5f, 1.0f, 8.0f, FrameComponent.J.u, this.shadowSize);
    }

    private void renderFrameHeaderBackground() {
        FrameHeaderComponent header = this.getHeaderComponent();
        if (header == null || !header.isVisible()) {
            return;
        }
        double padding = this.headerBottomPaddingEnabled ? 2.0 : 0.0;
        GuiRenderPrimitives.p(this.getX(), this.getY(), this.getComponentWidth(),
                header.getRenderedHeight() + padding, this.getDisabledOverlayColor(),
                this.headerBackgroundEnabled, 1.5f, 1.0f, 8.0f, FrameComponent.J.u,
                this.shadowSize);
    }

    private void renderFrameBackgroundOrHeader(boolean useViewportHeight) {
        if (this.isShowDisabledOverlay()) {
            this.renderFrameBackground(useViewportHeight);
        } else if (this.headerBackgroundWhenFrameBackgroundDisabled) {
            this.renderFrameHeaderBackground();
        }
    }

    @Deprecated
    public void z(boolean useViewportHeight) {
        this.renderFrameBackground(useViewportHeight);
    }

    public void renderFrameContents() {
        this.V();
    }

    @Deprecated
    public void V() {
    }

    public void requestLayoutRefreshAfterStateChange() {
        this.requestLayoutRefresh(false);
    }

    @Deprecated
    public void P$src$V$i0cha4() {
        this.requestLayoutRefreshAfterStateChange();
    }

    public void addChildWithLayout(GuiComponent guiComponent, Object ... objectArray) {
        guiComponent.setParentFrameComponent(this);
        this.componentLayout.addComponent(guiComponent, objectArray);
        this.refreshLayoutAfterChildrenChange();
    }

    @Deprecated
    public void h(GuiComponent guiComponent, Object ... objectArray) {
        this.addChildWithLayout(guiComponent, objectArray);
    }

    public void updateChildClipping() {
        for (GuiComponent guiComponent : this.getChildren()) {
            if (guiComponent instanceof FrameHeaderComponent || guiComponent.isIgnoreFrameClipping()) continue;
            double d = guiComponent.getY();
            boolean bl = d + guiComponent.getRenderedHeight() < this.getY() || d > this.getY() + this.getViewportHeight();
            guiComponent.setChildRenderingSuppressed(bl && this.clipChildrenToViewport);
        }
    }

    @Deprecated
    public void z$src$V$infu7a() {
        this.updateChildClipping();
    }

    public void refreshLayoutAfterChildrenChange() {
        this.refreshLayoutAndChildren(false);
    }

    @Deprecated
    public void l$src$V$1mibm4x() {
        this.refreshLayoutAfterChildrenChange();
    }

    @Deprecated
    public void S(int n) {
        this.setShadowSize(n);
    }

    public void setShadowSize(int shadowSize) {
        this.shadowSize = shadowSize;
    }

    public FrameComponent() {
        this.scrollbarDivider = new ColorDividerComponent(FrameComponent.J.l);
        this.componentLayout = new ComponentLayout(this);
        this.scrollbarThumbBounds = new RectData(0.0, 0.0, 0.0, 0.0);
        this.scrollbarTrackBounds = new RectData(0.0, 0.0, 0.0, 0.0);
        this.clipChildrenToViewport = true;
        this.scrollbarPlacement = FrameScrollbarPlacement.INSIDE;
        this.scrollbarTrackVisible = true;
        this.usesDisabledOverlayColorsForScrollbar = false;
        this.usesPositiveScrollOffsets = false;
        this.highlightOutlineEnabled = false;
        this.layoutRefreshPending = false;
        this.includeSuppressedChildrenOnPendingRefresh = false;
        this.headerBackgroundEnabled = true;
        this.headerBottomPaddingEnabled = true;
        this.shadowSize = DEFAULT_SHADOW_SIZE;
        this.scrollBottomOverlayEnabled = false;
        this.backgroundColorOverride = null;
        this.scrollBottomOverlayHeight = 0.5;
        this.updateScrollbarColors();
    }

    public double getViewportHeight() {
        return this.viewportHeight;
    }

    @Deprecated
    public double d$src$D$ibccpu() {
        return this.getViewportHeight();
    }
    public boolean isBlatantMod() {
        return this.blatantMod;
    }

    private boolean isScrollOffsetOutOfBounds() {
        double d = this.getComponentLayout().getContentHeight() - this.getViewportHeight();
        if (d <= 0.0) {
            return false;
        }
        double d2 = 0.001;
        if (this.usesPositiveScrollOffsets) {
            return this.scrollOffset < d - 0.001;
        }
        return this.scrollOffset > -d + 0.001;
    }

    public void renderScrollbar() {
        boolean bl = this.isHovered() || this.scrollbarDragging;
        this.scrollbarThumbColorAnimation.u(bl);
        this.scrollbarTrackColorAnimation.u(bl);
        if (this.scrollbarTrackVisible) {
            GuiRenderPrimitives.e(this.scrollbarTrackBounds.o(), this.scrollbarTrackBounds.W(), this.scrollbarTrackBounds.e(), this.scrollbarTrackBounds.R(), this.scrollbarTrackColorAnimation.getInterpolatedColor(), false, 1.0f, 0.5f);
        }
        GuiRenderPrimitives.e(this.scrollbarThumbBounds.o(), this.scrollbarThumbBounds.W(), this.scrollbarThumbBounds.e(), this.scrollbarThumbBounds.R(), this.scrollbarThumbColorAnimation.getInterpolatedColor(), false, 1.0f, 0.5f);
    }

    @Deprecated
    public void M() {
        this.renderScrollbar();
    }

    @Override
    @Deprecated
    public void J() {
        this.activateHoveredFrame();
    }

    public void activateHoveredFrame() {
        if (this.scrollableState) {
            MousePosition mousePosition;
            int n = MouseInput.getScrollDelta();
            if (n != 0) {
                this.setScrollOffset(this.getScrollOffset() + (double)(n / 15));
            }
            if (this.scrollbarThumbBounds.Z(mousePosition = RenderUtils.h())) {
                return;
            }
        }
        super.J();
    }

    @Override
    public void c() {
        double d;
        double d2;
        double d3;
        double d4;
        int n;
        this.deactivateIfPointerOutside();
        if (this.refreshRequested) {
            this.refreshLayoutAndChildren(this.includeSuppressedChildrenOnRequestedRefresh);
            this.refreshRequested = false;
        }
        if (this.layoutRefreshPending) {
            this.refreshLayoutAndChildren(this.includeSuppressedChildrenOnPendingRefresh);
            this.refreshRequested = false;
        }
        this.updateScrollableState();
        this.H();
        if (this.clipBounds == null) {
            this.renderFrameBackgroundOrHeader(this.scrollableState);
        }
        int n2 = n = this.scrollableState && this.headerComponent != null ? 3 : 0;
        if (!this.isVisible()) {
            return;
        }
        boolean bl = false;
        if (this.scrollableState || this.clipBounds != null) {
            if (this.clipBounds != null) {
                RenderUtils.m(this.clipBounds.o(), this.clipBounds.W(), this.clipBounds.e(), this.clipBounds.R());
            } else {
                double d5 = this.getX() + this.getComponentWidth();
                d4 = this.scrollbarThumbBounds.o() + this.scrollbarThumbBounds.e();
                d3 = 0.0;
                if (d4 > d5) {
                    d3 = d4 - d5;
                }
                d2 = this.getY() + (double)n;
                d = this.getViewportHeight() - (double)n;
                if (this.headerComponent == null) {
                    d2 -= 1.0;
                    d += 1.0;
                }
                RenderUtils.m(this.getX(), d2, this.getComponentWidth() + d3, d);
            }
            bl = true;
        }
        try {
            if (this.clipBounds != null) {
                this.renderFrameBackgroundOrHeader(this.scrollableState);
            }
            this.updateChildClipping();
            for (GuiComponent guiComponent : this.getChildren()) {
                if (!guiComponent.isVisible() || guiComponent.isChildRenderingSuppressed()) continue;
                try {
                    guiComponent.updateComponent();
                }
                catch (Exception exception) {
                    Vape.logThrowable(exception);
                }
            }
            if (this.getScrollOffset() != 0.0 && this.scrollableState && this.headerComponent != null) {
                GuiRenderPrimitives.d(this.headerComponent.getX(), this.headerComponent.getY() + (double)n, this.headerComponent.getComponentWidth(), this.headerComponent.getRenderedHeight() - (double)n, this.getDisabledOverlayColor());
                GuiRenderPrimitives.C(this.headerComponent.getX(), this.headerComponent.getY(), this.headerComponent.getComponentWidth(), this.headerComponent.getRenderedHeight(), this.getDisabledOverlayColor());
                this.headerComponent.updateComponent();
                this.scrollbarDivider.setX(this.getX());
                this.scrollbarDivider.setY(this.headerComponent.getY() + this.headerComponent.getRenderedHeight());
                this.scrollbarDivider.c();
            }
            if (this.scrollableState) {
                this.updateScrollbarDrag();
                if (this.usesPositiveScrollOffsets) {
                    double d6 = this.scrollbarPlacement == FrameScrollbarPlacement.INSIDE ? 3.0 : 0.0;
                    d4 = this.headerComponent != null ? this.headerComponent.getRenderedHeight() : 0.0;
                    d3 = this.getComponentLayout().getContentHeight();
                    d2 = (this.getViewportHeight() - d4) / d3 * this.getViewportHeight();
                    d = this.getY() + this.getViewportHeight() - d2 - this.scrollOffset / d3 * (this.getViewportHeight() - d4);
                    this.scrollbarThumbBounds = new RectData(this.getX() + this.getComponentWidth() - d6, d, 2.0, d2);
                    this.scrollbarTrackBounds = new RectData(this.getX() + this.getComponentWidth() - d6, this.getY() + d4, 2.0, this.getViewportHeight() - d4);
                } else {
                    double d7 = this.headerComponent != null ? this.headerComponent.getRenderedHeight() : 0.0;
                    d4 = this.getComponentLayout().getContentHeight();
                    d3 = this.getY() + d7 - this.scrollOffset / d4 * (this.getViewportHeight() - d7);
                    d2 = (this.getViewportHeight() - d7) / d4 * this.getViewportHeight();
                    d = this.scrollbarPlacement == FrameScrollbarPlacement.INSIDE ? 3.0 : 0.0;
                    this.scrollbarThumbBounds = new RectData(this.getX() + this.getComponentWidth() - d, d3, 2.0, d2);
                    this.scrollbarTrackBounds = new RectData(this.getX() + this.getComponentWidth() - d, this.getY() + d7, 2.0, this.getViewportHeight() - d7);
                }
                this.renderScrollbar();
            }
        }
        catch (Exception exception) {
            Vape.logThrowable(exception);
        }
        if (bl) {
            RenderUtils.T();
        }
        if (this.scrollableState && this.isScrollBottomOverlayEnabled() && this.isScrollOffsetOutOfBounds()) {
            this.renderScrollBottomOverlay();
        }
        if (this.highlightOutlineEnabled) {
            GuiRenderPrimitives.P(this.getX() - 0.5, this.getY() - 0.5, this.getComponentWidth() + 1.0, (bl ? this.getViewportHeight() + 1.0 : this.getRenderedHeight() + 1.0) + 2.0, this.getDisabledOverlayColor().brighter(), 2.0f, 1.0f, 1.0f);
        }
    }

    @Override
    public void removeChild(GuiComponent guiComponent) {
        this.componentLayout.removeComponent(guiComponent);
        this.refreshLayoutAfterChildrenChange();
    }

    @Override
    public void H() {
        this.onFrameComponentUpdate();
    }

    public void setViewportHeight(double d) {
        this.viewportHeight = d;
    }

    @Deprecated
    public void t(double d) {
        this.setViewportHeight(d);
    }

    public void removeAllChildren() {
        CopyOnWriteArrayList<GuiComponent> copyOnWriteArrayList = new CopyOnWriteArrayList<GuiComponent>(this.getChildren());
        for (GuiComponent guiComponent : copyOnWriteArrayList) {
            this.removeChild(guiComponent);
        }
    }

    @Deprecated
    public void t$src$V$zbu1jn() {
        this.removeAllChildren();
    }

    public void setScrollOffset(double d) {
        double d2 = this.getComponentLayout().getContentHeight();
        if (ClientSettings.activeComponent != null || d2 < this.getViewportHeight() || !this.clipChildrenToViewport) {
            // empty if block
        }
        this.applyScrollOffset(d);
    }

    @Deprecated
    public void W(double d) {
        this.setScrollOffset(d);
    }

    public void updateFrameState() {
        this.v();
    }

    @Deprecated
    public void v() {
    }

    @Override
    public GuiComponent setDisabledOverlayColor(Color color) {
        GuiComponent guiComponent = super.setDisabledOverlayColor(color);
        this.updateScrollbarColors();
        return guiComponent;
    }
}
