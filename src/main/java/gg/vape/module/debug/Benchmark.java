package gg.vape.module.debug;

import gg.vape.Vape;
import gg.vape.event.EventHandler;
import gg.vape.module.Category;
import gg.vape.module.Mod;
import gg.vape.value.NumberValue;
import gg.vape.wrapper.impl.Minecraft;
import java.util.ArrayList;
import java.util.List;

public class Benchmark
extends Mod {
    private final NumberValue testAmount;
    private final NumberValue benchmarkTime = NumberValue.create((Object)this, "Benchmark Time", "#", "s", 10.0, 30.0, 60.0, 1.0);

    public Benchmark() {
        super("Benchmark", -1, Category.UTILITY);
        this.testAmount = NumberValue.create(this, "Test Amount", "#", "", 1.0, 5.0, 10.0, 1.0, "Amount of times it should benchmark to give an average");
        this.addValue(this.benchmarkTime, this.testAmount);
    }
}
