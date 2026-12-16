package gg.vape.ui.click.frame;

import com.google.gson.JsonObject;

public interface FrameStateSerializable {
    default public void loadFrameState(JsonObject state) {
        this.t(state);
    }

    default public JsonObject saveFrameState() {
        return this.Z();
    }

    @Deprecated
    public void t(JsonObject var1);

    @Deprecated
    public JsonObject Z();
}

