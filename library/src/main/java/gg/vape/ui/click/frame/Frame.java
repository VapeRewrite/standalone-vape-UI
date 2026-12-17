package gg.vape.ui.click.frame;

import com.google.gson.JsonObject;
import gg.vape.Vape;
import gg.vape.config.ConfigJsonUtils;
import gg.vape.input.MouseInput;
import gg.vape.module.none.ClientSettings;
import gg.vape.ui.click.GuiMouseEvent;
import gg.vape.ui.click.MouseButton;
import gg.vape.ui.click.MousePosition;
import gg.vape.ui.click.component.GuiComponent;
import gg.vape.ui.click.component.gui.TextButton;
import gg.vape.ui.click.component.value.ListValueDropdownLayer;
import gg.vape.ui.click.component.value.SearchBlockListDropdownLayer;
import gg.vape.ui.click.frame.DimmedCenteredPopupFrame;
import gg.vape.ui.click.frame.FrameCloseButtonClickHandler;
import gg.vape.ui.click.frame.FrameComponent;
import gg.vape.ui.click.frame.FrameHeaderComponent;
import gg.vape.ui.click.frame.FrameStateSerializable;
import gg.vape.ui.click.frame.FrameToolbarComponent;
import gg.vape.ui.click.frame.FrameValueDropdownLayer;
import gg.vape.ui.click.frame.PopupFrame;
import gg.vape.ui.click.frame.impl.profile.PublicProfileOverlayPopupFrame;
import gg.vape.utils.render.RenderUtils;
import gg.vape.wrapper.impl.Minecraft;
import java.util.ArrayList;

public abstract class Frame
extends FrameComponent
implements FrameStateSerializable {
    private boolean loadVisibilityFromConfig = true;
    private ArrayList<PopupFrame> popups;
    protected boolean dragging;
    private static GuiComponent[] legacyComponents;
    protected MousePosition dragOrigin;
    private boolean centerOnNextOpen;
    protected boolean movable = true;
    private boolean defaultVisible;
    private TextButton titleButton;
    private boolean pinned;
    /** Compatibility aliases for integrated subclasses compiled against the recovered hierarchy. */
    @Deprecated protected boolean IU;
    @Deprecated protected MousePosition Io;
    @Deprecated protected boolean I2 = true;

    public double getMinimumXPosition() {
        return -(this.getComponentWidth() * 0.75);
    }

    @Deprecated
    public double a$src$D$1f30pmc() {
        return this.getMinimumXPosition();
    }

    public static void setLegacyFrameComponents(GuiComponent[] guiComponentArray) {
        legacyComponents = guiComponentArray;
    }

    @Deprecated
    public static void J(GuiComponent[] guiComponentArray) {
        Frame.setLegacyFrameComponents(guiComponentArray);
    }

    @Override
    public void setY(double y) {
        super.setY(Math.floor(y));
    }

    @Override
    @Deprecated
    public void S(double y) {
        this.setY(y);
    }

    public static GuiComponent[] getLegacyFrameComponents() {
        return legacyComponents;
    }

    @Deprecated
    public static GuiComponent[] c$src$ALgg_vape_ui_click_component_GuiComponent_$19bazfq() {
        return Frame.getLegacyFrameComponents();
    }

    public void centerOnScreen(boolean force) {
        int n = (int)((double)Minecraft.J() / 4.0 / Vape.INSTANCE.getClientSettings().getGuiScaleFactor() - this.getComponentWidth() / 2.0);
        int n2 = (int)((double)Minecraft.h() / 4.0 / Vape.INSTANCE.getClientSettings().getGuiScaleFactor() - this.getRenderedHeight() / 2.0);
        if (force || this.getX() != (double)n || this.getY() != (double)n2) {
            this.M(n, n2);
            this.refreshLayoutAndChildren(true);
        }
    }

    @Deprecated
    public void j(boolean force) {
        this.centerOnScreen(force);
    }

    public void setCenterOnNextOpen(boolean centerOnNextOpen) {
        this.centerOnNextOpen = centerOnNextOpen;
    }

    @Deprecated
    public void g(boolean centerOnNextOpen) {
        this.setCenterOnNextOpen(centerOnNextOpen);
    }

    public boolean shouldCenterOnNextOpen() {
        return this.centerOnNextOpen;
    }

    @Deprecated
    public boolean n$src$Z$1fa61uz() {
        return this.shouldCenterOnNextOpen();
    }

    public abstract String getName();

    public void closePopups() {
        ArrayList<PopupFrame> arrayList = new ArrayList<PopupFrame>(this.popups);
        for (PopupFrame popupFrame : arrayList) {
            ClientSettings.removePopup(popupFrame);
        }
    }

    @Deprecated
    public void a() {
        this.closePopups();
    }

    public double getMinimumYPosition() {
        return -(this.getHeaderComponent().L() * 0.75);
    }

    @Deprecated
    public double I$src$D$1eptndo() {
        return this.getMinimumYPosition();
    }

    @Deprecated
    public Frame Y(double x, double y) {
        this.setX(x);
        this.setY(y);
        return this;
    }

    public void setDragging(boolean dragging) {
        this.dragging = dragging;
        this.IU = dragging;
    }

    @Deprecated
    public void q(boolean dragging) {
        this.setDragging(dragging);
    }

    public double getClampedXPosition() {
        double d = this.getMaximumXPosition();
        double d2 = this.getMinimumXPosition();
        if (this.getX() < d2) {
            return d2;
        }
        if (this.getX() > d) {
            return d;
        }
        return this.getX();
    }

    @Deprecated
    public double y$src$D$1fg7rv0() {
        return this.getClampedXPosition();
    }

    @Override
    @Deprecated
    public void I() {
        this.updateFrameIfPinned();
    }

    public void updateFrameIfPinned() {
        if (!this.isPinned()) {
            return;
        }
        super.I();
    }

    @Override
    public double getIntrinsicHeight() {
        return this.getComponentLayout().getContentHeight();
    }

    @Override
    @Deprecated
    public double C() {
        return this.getIntrinsicHeight();
    }

    @Override
    public void loadFrameState(JsonObject jsonObject) {
        Boolean bl;
        Double d;
        Double d2 = ConfigJsonUtils.getDouble(jsonObject, "x");
        if (d2 != null) {
            this.setX(d2);
            this.requestLayoutRefreshAfterStateChange();
        }
        if ((d = ConfigJsonUtils.getDouble(jsonObject, "y")) != null) {
            this.setY(d);
            this.requestLayoutRefreshAfterStateChange();
        }
        if ((bl = ConfigJsonUtils.getBoolean(jsonObject, "pinned")) != null) {
            this.setPinned(bl);
        }
        if (this.loadVisibilityFromConfig) {
            Boolean bl2 = ConfigJsonUtils.getBoolean(jsonObject, "visible");
            if (bl2 != null) {
                this.setVisible(jsonObject.get("visible").getAsBoolean(), false);
                ClientSettings.markFramePositioned(this);
            }
        } else {
            this.setVisible(this.defaultVisible, false);
        }
    }

    @Override
    @Deprecated
    public void t(JsonObject jsonObject) {
        this.loadFrameState(jsonObject);
    }

    public ArrayList<PopupFrame> getPopups() {
        return this.popups;
    }

    @Deprecated
    public ArrayList<PopupFrame> s$src$Ljava_util_ArrayList_$1a2240q() {
        return this.getPopups();
    }

    @Override
    public void J() {
        if (!this.getPopups().isEmpty()) {
            for (PopupFrame popupFrame : this.getPopups()) {
                if (!popupFrame.isHovered() && !(popupFrame instanceof PublicProfileOverlayPopupFrame) && !(popupFrame instanceof DimmedCenteredPopupFrame)) continue;
                return;
            }
        }
        super.J();
    }

    public double getClampedYPosition() {
        double d = this.getMinimumYPosition();
        double d2 = this.getMaximumYPosition();
        if (this.getY() < d) {
            return d;
        }
        if (this.getY() > d2) {
            return d2;
        }
        return this.getY();
    }

    @Deprecated
    public double R$src$D$1eurspx() {
        return this.getClampedYPosition();
    }

    public void centerIfNeeded() {
        this.centerOnScreen(false);
    }

    @Deprecated
    public void b$src$V$1f3kin7() {
        this.centerIfNeeded();
    }

    public boolean isMovable() {
        return this.movable && this.I2;
    }

    @Deprecated
    public boolean J$src$Z$1eqdghz() {
        return this.isMovable();
    }

    public void setPosition(double x, double y) {
        this.setX(x);
        this.setY(y);
        this.refreshLayoutAfterChildrenChange();
    }

    @Deprecated
    public void M(double x, double y) {
        this.setPosition(x, y);
    }

    public boolean isVerticallyOutOfBounds() {
        double d = this.getMinimumYPosition();
        double d2 = this.getMaximumYPosition();
        return this.getY() < d || this.getY() > d2;
    }

    @Deprecated
    public boolean E$src$Z$1enmhj6() {
        return this.isVerticallyOutOfBounds();
    }

    @Override
    public void setVisible(boolean bl) {
        this.setVisible(bl, true);
    }

    static {
        Frame.setLegacyFrameComponents(new GuiComponent[4]);
    }

    public void clampVerticalPosition() {
        if (this.getHeaderComponent() == null) {
            return;
        }
        if (this.isVerticallyOutOfBounds()) {
            this.setY(this.getClampedYPosition());
        }
    }

    @Deprecated
    public void j$src$V$1f7yve3() {
        this.clampVerticalPosition();
    }

    public void clampHorizontalPosition() {
        if (this.getHeaderComponent() == null) {
            return;
        }
        if (this.isHorizontallyOutOfBounds()) {
            this.setX(this.getClampedXPosition());
        }
    }

    @Deprecated
    public void L$src$V$1erh1l9() {
        this.clampHorizontalPosition();
    }

    public void setVisible(boolean visible, boolean save) {
        if (this.isVisible() != visible && save) {
            Vape.INSTANCE.saveAndStop();
        }
        if (visible && save) {
            ClientSettings.positionFrameIfNeeded(this);
        }
        super.setVisible(visible);
        this.dragging = false;
        this.IU = false;
        if (this.shouldCenterOnNextOpen()) {
            this.centerIfNeeded();
        }
    }

    @Deprecated
    public void t(boolean visible, boolean save) {
        this.setVisible(visible, save);
    }

    public TextButton getTitleButton() {
        return this.titleButton;
    }

    @Deprecated
    public TextButton t$src$Lgg_vape_ui_click_component_gui_TextButton_$p5ute3() {
        return this.getTitleButton();
    }

    public boolean isPinned() {
        return this.pinned;
    }

    @Deprecated
    public boolean y$src$Z$1f55jvh() {
        return this.isPinned();
    }

    public double getMaximumYPosition() {
        double d = (double)Minecraft.h() / Vape.INSTANCE.getClientSettings().getGuiScaleFactor();
        return d / 2.0 - this.getHeaderComponent().L() * 0.5;
    }

    @Deprecated
    public double g$src$D$1f6bh6i() {
        return this.getMaximumYPosition();
    }

    @Override
    public void setX(double x) {
        super.setX(Math.floor(x));
    }

    @Override
    @Deprecated
    public void K(double x) {
        this.setX(x);
    }

    public void bringPopupToFront(PopupFrame popupFrame) {
        if (this.popups.contains(popupFrame)) {
            this.popups.remove(popupFrame);
            this.popups.add(popupFrame);
        }
    }

    @Deprecated
    public void c(PopupFrame popupFrame) {
        this.bringPopupToFront(popupFrame);
    }

    public void refreshPopupState() {
    }

    @Deprecated
    public void A$src$V$4ceaf0() {
        this.refreshPopupState();
    }

    public boolean isHorizontallyOutOfBounds() {
        double d = this.getMaximumXPosition();
        double d2 = this.getMinimumXPosition();
        return this.getX() < d2 || this.getX() > d;
    }

    @Deprecated
    public boolean G$src$Z$1eoq2pw() {
        return this.isHorizontallyOutOfBounds();
    }

    public double getMaximumXPosition() {
        double d = (double)Minecraft.J() / Vape.INSTANCE.getClientSettings().getGuiScaleFactor();
        return d / 2.0 - this.getComponentWidth() * 0.25;
    }

    @Deprecated
    public double T$src$D$1evvdwn() {
        return this.getMaximumXPosition();
    }

    @Override
    @Deprecated
    public void H() {
        this.updateFramePositionAndTitle();
    }

    public void updateFramePositionAndTitle() {
        if (!this.isVisible()) {
            return;
        }
        if (this.shouldCenterOnNextOpen()) {
            this.centerIfNeeded();
        }
        this.updateDragging();
        super.H();
        if (this.getHeaderComponent() != null && this.titleButton.isVisible()) {
            this.titleButton.setLabelText(this.getName());
            this.titleButton.o(this.titleButton.A() + 10.0 + 6.0);
            this.titleButton.Y(12.0);
            this.titleButton.K(this.getClampedXPosition() - this.titleButton.A() / 4.0);
            this.titleButton.S(this.getClampedYPosition());
        }
    }

    @Override
    public double getIntrinsicWidth() {
        return this.getComponentLayout().getContentWidth();
    }

    @Override
    @Deprecated
    public double x() {
        return this.getIntrinsicWidth();
    }

    public void setVisibilityPolicy(boolean loadVisibilityFromConfig, boolean defaultVisible) {
        this.loadVisibilityFromConfig = loadVisibilityFromConfig;
        this.defaultVisible = defaultVisible;
    }

    @Deprecated
    public void L(boolean loadVisibilityFromConfig, boolean defaultVisible) {
        this.setVisibilityPolicy(loadVisibilityFromConfig, defaultVisible);
    }

    public void setMovable(boolean movable) {
        this.movable = movable;
        this.I2 = movable;
    }

    @Deprecated
    public void Y(boolean movable) {
        this.setMovable(movable);
    }

    public Frame() {
        this.titleButton = new TextButton("Frame", Frame.J.i, Frame.J.i.brighter()).setBorderAndBackgroundColor(Frame.J.l, Frame.J.i);
        this.popups = new ArrayList();
        this.titleButton.addClickListener(new FrameCloseButtonClickHandler(this));
        this.titleButton.Y(10.0);
    }

    public void setPinned(boolean pinned) {
        if (this.pinned != pinned) {
            Vape.INSTANCE.saveAndStop();
        }
        this.pinned = pinned;
    }

    @Deprecated
    public void c(boolean pinned) {
        this.setPinned(pinned);
    }

    public boolean isInActiveStack() {
        return ClientSettings.INSTANCE.getActiveStack().getFrames().contains(this);
    }

    @Deprecated
    public boolean i$src$Z$1f7f2w6() {
        return this.isInActiveStack();
    }

    public boolean isVisibilityLoadedFromConfiguration() {
        return this.loadVisibilityFromConfig;
    }

    @Deprecated
    public boolean l$src$Z$193vdc5() {
        return this.isVisibilityLoadedFromConfiguration();
    }

    public boolean d$src$Z$1lx9d06() {
        return true;
    }

    protected void translateFrameAndChildren(double xOffset, double yOffset) {
        this.setX(this.getX() + xOffset);
        this.setY(this.getY() + yOffset);
        for (GuiComponent guiComponent : this.getChildren()) {
            guiComponent.K(guiComponent.G$src$D$1b2f02a() + xOffset);
            guiComponent.S(guiComponent.n() + yOffset);
            if (guiComponent instanceof Frame) {
                ((Frame)guiComponent).translateFrameAndChildren(xOffset, yOffset);
            }
            if (guiComponent instanceof FrameComponent) {
                ((FrameComponent)guiComponent).translateChildren(xOffset, yOffset);
            }
            if (!(guiComponent instanceof FrameToolbarComponent)) continue;
            ((FrameHeaderComponent)guiComponent).K(xOffset, yOffset);
        }
    }

    @Deprecated
    protected void T(double xOffset, double yOffset) {
        this.translateFrameAndChildren(xOffset, yOffset);
    }

    public boolean isOutOfBounds() {
        if (this instanceof ListValueDropdownLayer || this instanceof FrameValueDropdownLayer || this instanceof SearchBlockListDropdownLayer) {
            return false;
        }
        if (this.getHeaderComponent() == null) {
            return false;
        }
        return this.isHorizontallyOutOfBounds() || this.isVerticallyOutOfBounds();
    }

    @Deprecated
    public boolean a$src$Z$1f30q5a() {
        return this.isOutOfBounds();
    }

    private void updateDragging() {
        if (!this.dragging || !this.isMovable()) {
            return;
        }
        boolean bl = MouseInput.isButtonDown(MouseButton.LEFT_CLICK.ordinal());
        if (!bl) {
            this.dragging = false;
            this.IU = false;
            this.N(true);
            this.refreshLayoutAfterChildrenChange();
            Vape.INSTANCE.saveAndStop();
            return;
        }
        MousePosition mousePosition = RenderUtils.h();
        double d = mousePosition.screenX - this.dragOrigin.screenX;
        double d2 = mousePosition.screenY - this.dragOrigin.screenY;
        this.dragOrigin = mousePosition;
        this.Io = mousePosition;
        this.translateFrameAndChildren(d, d2);
    }

    @Deprecated
    private void n$src$V$1fa61rj() {
        this.updateDragging();
    }

    public void open() {
        ClientSettings.queueFrameOpen(this);
    }

    @Deprecated
    public void U() {
        this.open();
    }

    @Override
    @Deprecated
    public void g(GuiMouseEvent guiMouseEvent) {
        this.handleFrameDragStart(guiMouseEvent);
    }

    public void handleFrameDragStart(GuiMouseEvent guiMouseEvent) {
        if (this.getHeaderComponent() == null || !this.isVisible()) {
            return;
        }
        if (this.isMovable() && guiMouseEvent.getAction().equals((Object)MouseButton.LEFT_CLICK) && this.getHeaderComponent().D(guiMouseEvent.getX(), guiMouseEvent.getY())) {
            this.dragOrigin = RenderUtils.h();
            this.Io = this.dragOrigin;
            this.dragging = true;
            this.IU = true;
            this.D(true);
        }
    }

    @Override
    public JsonObject saveFrameState() {
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("title", this.getName());
        jsonObject.addProperty("x", (Number)this.getX());
        jsonObject.addProperty("y", (Number)this.getY());
        jsonObject.addProperty("visible", Boolean.valueOf(this.isVisible()));
        jsonObject.addProperty("pinned", Boolean.valueOf(this.isPinned()));
        return jsonObject;
    }

    @Override
    @Deprecated
    public JsonObject Z() {
        return this.saveFrameState();
    }
}

