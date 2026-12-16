package gg.vape.ui.click.frame;

import gg.vape.ui.click.frame.Frame;
import gg.vape.ui.click.frame.PopupFrame;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class FrameStackManager {
    private HashMap<Frame, Boolean> frameStateCache;
    private static String legacyStateToken;
    private List<Frame> frames = new ArrayList<Frame>();

    public static String getLegacyStateToken() {
        return legacyStateToken;
    }

    @Deprecated
    public static String i() {
        return FrameStackManager.getLegacyStateToken();
    }

    public void update() {
    }

    @Deprecated
    public void A() {
        this.update();
    }

    public void removeFrame(Frame frame) {
        this.frames.remove(frame);
    }

    @Deprecated
    public void m(Frame frame) {
        this.removeFrame(frame);
    }

    public void insertFrameAfter(Frame anchorFrame, Frame frame) {
        if (!this.frames.contains(anchorFrame) || !this.frames.contains(frame)) {
            return;
        }
        if (frame instanceof PopupFrame) {
            int n = this.frames.indexOf(anchorFrame);
            PopupFrame popupFrame = (PopupFrame)frame;
            ArrayList<PopupFrame> arrayList = popupFrame.getSourceFrame().s$src$Ljava_util_ArrayList_$1a2240q();
            for (int i = 0; i < arrayList.size(); ++i) {
                PopupFrame popupFrame2 = arrayList.get(i);
                this.frames.remove(popupFrame2);
                if (n + i + 1 > this.frames.size()) {
                    this.frames.add(popupFrame2);
                    continue;
                }
                this.frames.add(n + i + 1, popupFrame2);
            }
        } else {
            this.frames.remove(frame);
            int n = this.frames.indexOf(anchorFrame);
            this.frames.add(n + 1, frame);
        }
    }

    @Deprecated
    public void R(Frame anchorFrame, Frame frame) {
        this.insertFrameAfter(anchorFrame, frame);
    }

    public static void setLegacyStateToken(String value) {
        legacyStateToken = value;
    }

    @Deprecated
    public static void Y(String string) {
        FrameStackManager.setLegacyStateToken(string);
    }

    public void addFrame(Frame frame) {
        if (this.frames.contains(frame)) {
            return;
        }
        this.frames.add(frame);
    }

    @Deprecated
    public void q(Frame frame) {
        this.addFrame(frame);
    }

    public List<Frame> getFrames() {
        return this.frames;
    }

    @Deprecated
    public List<Frame> Y() {
        return this.getFrames();
    }

    public void bringToFront(Frame frame) {
        if (this.getFrames().contains(frame)) {
            this.removeFrame(frame);
            this.addFrame(frame);
        }
    }

    @Deprecated
    public void v(Frame frame) {
        this.bringToFront(frame);
    }

    public FrameStackManager() {
        this.frameStateCache = new HashMap<Frame, Boolean>();
    }

    static {
        if (FrameStackManager.getLegacyStateToken() == null) {
            FrameStackManager.setLegacyStateToken("uGuaM");
        }
    }
}

