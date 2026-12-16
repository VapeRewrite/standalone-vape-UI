package gg.vape.ui.click.frame.impl;

import gg.vape.module.Mod;
import gg.vape.ui.click.frame.impl.TextGuiOverlayComponent;
import java.util.Comparator;

public class TextGuiModuleComparator
implements Comparator<Mod> {
    final TextGuiOverlayComponent j;

    @Override
    public int compare(Mod mod, Mod mod2) {
        return this.W(mod, mod2);
    }


    public TextGuiModuleComparator(TextGuiOverlayComponent textGuiOverlayComponent) {
        this.j = textGuiOverlayComponent;
    }

    public int W(Mod mod, Mod mod2) {
        String string = mod.getName();
        String string2 = mod.getSuffixForMode(TextGuiOverlayComponent.getSettings(this.j).getSuffixModeIndex());
        double d = this.j.regularFontRenderer.Y(string, TextGuiOverlayComponent.usesSmoothFontRendering(this.j)) + this.j.boldFontRenderer.Y(string2.isEmpty() ? "" : string2 + " ", TextGuiOverlayComponent.usesSmoothFontRendering(this.j));
        String string3 = mod2.getName();
        String string4 = mod2.getSuffixForMode(TextGuiOverlayComponent.getSettings(this.j).getSuffixModeIndex());
        double d2 = this.j.regularFontRenderer.Y(string3, TextGuiOverlayComponent.usesSmoothFontRendering(this.j)) + this.j.boldFontRenderer.Y(string4.isEmpty() ? "" : string4 + " ", TextGuiOverlayComponent.usesSmoothFontRendering(this.j));
        return Double.compare(d2, d);
    }
}
