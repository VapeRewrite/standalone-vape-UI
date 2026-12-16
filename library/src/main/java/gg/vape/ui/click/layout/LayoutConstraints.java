package gg.vape.ui.click.layout;

import gg.vape.ui.click.layout.LayoutAnchor;
import gg.vape.ui.click.layout.LayoutDock;

public class LayoutConstraints {
    private int verticalOffset;
    private LayoutDock dock = LayoutDock.NONE;
    private boolean fillWidth;
    private LayoutAnchor anchor = LayoutAnchor.NONE;
    private int spanX;
    private double weight = 0.0;
    private boolean alignRight;
    private boolean allowWrapping = true;
    private boolean wrap;
    private static String legacyState;
    private int horizontalOffset;
    private int spanY;

    public void setAlignRight(boolean alignRight) {
        this.alignRight = alignRight;
    }

    @Deprecated
    public void U(boolean alignRight) {
        this.setAlignRight(alignRight);
    }

    public void setVerticalOffset(int verticalOffset) {
        this.verticalOffset = verticalOffset;
        this.anchor = LayoutAnchor.OFFSET;
    }

    @Deprecated
    public void X(int verticalOffset) {
        this.setVerticalOffset(verticalOffset);
    }

    public int getSpanX() {
        return this.spanX;
    }

    @Deprecated
    public int c() {
        return this.getSpanX();
    }

    public void setAnchor(LayoutAnchor anchor) {
        this.anchor = anchor;
    }

    @Deprecated
    public void v(LayoutAnchor anchor) {
        this.setAnchor(anchor);
    }

    public int getHorizontalOffset() {
        return this.horizontalOffset;
    }

    @Deprecated
    public int int_m() {
        return this.getHorizontalOffset();
    }

    @Deprecated
    public static String java_lang_String_m() {
        return LayoutConstraints.getLegacyState();
    }

    public static String getLegacyState() {
        return LayoutConstraints.legacyState;
    }

    public double getWeight() {
        return this.weight;
    }

    @Deprecated
    public double double_G() {
        return this.getWeight();
    }

    public LayoutAnchor getAnchor() {
        return this.anchor;
    }

    @Deprecated
    public LayoutAnchor P() {
        return this.getAnchor();
    }

    public void setSpanY(int spanY) {
        this.spanY = spanY;
    }

    @Deprecated
    public void M(int spanY) {
        this.setSpanY(spanY);
    }

    public int getSpanY() {
        return this.spanY;
    }

    @Deprecated
    public int L() {
        return this.getSpanY();
    }

    public LayoutDock getDock() {
        return this.dock;
    }

    @Deprecated
    public LayoutDock t() {
        return this.getDock();
    }

    public boolean isAlignedRight() {
        return this.alignRight;
    }

    @Deprecated
    public boolean boolean_G() {
        return this.isAlignedRight();
    }

    public boolean hasWeight() {
        return this.weight > 0.0;
    }

    @Deprecated
    public static void f(String string) {
        LayoutConstraints.setLegacyState(string);
    }

    public static void setLegacyState(String legacyState) {
        LayoutConstraints.legacyState = legacyState;
    }

    public void setWeight(double weight) {
        this.weight = weight;
    }

    @Deprecated
    public void Q(double weight) {
        this.setWeight(weight);
    }

    @Deprecated
    public boolean K() {
        return this.hasWeight();
    }

    public void setFillWidth(boolean fillWidth) {
        this.fillWidth = fillWidth;
    }

    @Deprecated
    public void b(boolean fillWidth) {
        this.setFillWidth(fillWidth);
    }

    public void setWrap(boolean wrap) {
        this.wrap = wrap;
    }

    @Deprecated
    public void O(boolean wrap) {
        this.setWrap(wrap);
    }

    public boolean hasAnchor() {
        return this.anchor != LayoutAnchor.NONE;
    }

    @Deprecated
    public boolean boolean_a() {
        return this.hasAnchor();
    }

    public boolean wrapsAfter() {
        return this.wrap;
    }

    @Deprecated
    public boolean V() {
        return this.wrapsAfter();
    }

    public void setHorizontalOffset(int horizontalOffset) {
        this.horizontalOffset = horizontalOffset;
        this.anchor = LayoutAnchor.OFFSET;
    }

    @Deprecated
    public void Q(int horizontalOffset) {
        this.setHorizontalOffset(horizontalOffset);
    }

    public boolean isFillWidth() {
        return this.fillWidth;
    }

    @Deprecated
    public boolean Y() {
        return this.isFillWidth();
    }

    public void setDock(LayoutDock dock) {
        this.dock = dock;
    }

    @Deprecated
    public void s(LayoutDock dock) {
        this.setDock(dock);
    }

    public boolean allowsWrapping() {
        return this.allowWrapping;
    }

    @Deprecated
    public boolean h() {
        return this.allowsWrapping();
    }

    public void setSpanX(int spanX) {
        this.spanX = spanX;
    }

    @Deprecated
    public void B(int spanX) {
        this.setSpanX(spanX);
    }

    public void setAllowsWrapping(boolean allowWrapping) {
        this.allowWrapping = allowWrapping;
    }

    @Deprecated
    public void N(boolean allowWrapping) {
        this.setAllowsWrapping(allowWrapping);
    }

    static {
        if (LayoutConstraints.getLegacyState() == null) {
            LayoutConstraints.setLegacyState("S8QZvb");
        }
    }

    @Deprecated
    public double G() {
        return this.getWeight();
    }

    @Deprecated
    public /* synthetic */ boolean G$src$Z$1xi35hg() {
        return this.isAlignedRight();
    }

    @Deprecated
    public /* synthetic */ int a() {
        return this.getVerticalOffset();
    }

    public int getVerticalOffset() {
        return this.verticalOffset;
    }

    @Deprecated
    public /* synthetic */ boolean a$src$Z$1xwdswu() {
        return this.hasAnchor();
    }

    @Deprecated
    public /* synthetic */ int m() {
        return this.getHorizontalOffset();
    }

    @Deprecated
    public int int_a() {
        return this.getVerticalOffset();
    }
}

