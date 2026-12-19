package gg.vape.module.world.fakelag;

import gg.vape.module.Mod;
import gg.vape.module.SubModule;
import gg.vape.module.world.FakeLag;
import gg.vape.value.NumberValue;

public class FakeLagPacketDelaySubModule
extends SubModule<FakeLag> {
    public final NumberValue transmissionOffset = NumberValue.create((Object)this, "Transmission offset", "#", "", 0.0, 5.0, 50.0, 1.0);
    public FakeLagPacketDelaySubModule(Mod parent, String name) {
        super(parent, name);
        this.addValue(this.transmissionOffset);
    }

    @Override
    public String getDetailedSuffix() {
        return "Dynamic " + ((FakeLag)this.getParent()).delay.getDisplayValue() + "ms";
    }
}
