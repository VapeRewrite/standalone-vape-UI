package gg.vape.ui.click.frame.impl;

import gg.vape.Vape;
import gg.vape.module.Macro;
import gg.vape.ui.click.GuiMouseEvent;
import gg.vape.ui.click.component.AnimatedIconButtonComponent;
import gg.vape.ui.click.component.FadingTruncatedTextComponent;
import gg.vape.ui.click.component.IconButtonComponent;
import gg.vape.ui.click.component.gui.InteractiveComponent;
import gg.vape.ui.click.component.gui.TextButton;
import gg.vape.ui.click.component.input.BindableInputComponent;
import gg.vape.ui.click.component.value.BooleanToggleComponent;
import gg.vape.ui.click.component.value.RandomRangeSliderComponent;
import gg.vape.ui.click.frame.impl.FrameMacros;
import gg.vape.ui.click.frame.impl.FrameMacrosEditorRefreshFrameMouseListener;
import gg.vape.ui.font.SmoothFontRenderer;
import gg.vape.utils.render.GuiRenderPrimitives;
import java.awt.Color;

public class FrameMacrosEditor
extends InteractiveComponent {
    private RandomRangeSliderComponent doubleClickDelaySlider;
    private Macro macro;
    private final TextButton cancelButton;
    private BooleanToggleComponent doubleClickToggle;
    private final AnimatedIconButtonComponent deleteButton;
    private RandomRangeSliderComponent delaySlider;
    private Macro originalMacroSnapshot;
    private BindableInputComponent bindableInput;
    private final IconButtonComponent settingsButton;
    private FrameMacros frameMacros;
    private FadingTruncatedTextComponent titleText;
    private final TextButton updateButton;
    private boolean expanded;

    @Override
    public void H() {
        double d;
        SmoothFontRenderer smoothFontRenderer = this.getFontRenderer(0.9);
        double d2 = smoothFontRenderer.d(this.macro.getName());
        double d3 = this.n() + 9.0 - d2 / 2.0;
        double d4 = this.n() + 9.0;
        double d5 = this.G$src$D$1b2f02a() + 10.0;
        this.titleText.K(d5);
        this.titleText.S(d3);
        this.titleText.setMaxWidth(this.expanded ? this.A() - 20.0 - 8.0 : 65.0 - this.bindableInput.A());
        if (this.expanded) {
            GuiRenderPrimitives.d(this.G$src$D$1b2f02a() + 5.0 - 0.5, this.n() + 0.5, this.A() - 10.0 + 1.0, this.L() - 1.0, FrameMacrosEditor.J.l);
        }
        GuiRenderPrimitives.d(this.G$src$D$1b2f02a() + 5.0, this.n() + 1.0, this.A() - 10.0, this.L() - 2.0, FrameMacrosEditor.J.m);
        if (this.expanded) {
            d = this.G$src$D$1b2f02a() + 5.0;
            double d6 = this.n() + 20.0;
            double d7 = this.A() - 10.0;
            this.delaySlider.K(d);
            this.delaySlider.S(d6);
            this.delaySlider.o(d7);
            this.doubleClickToggle.K(d);
            this.doubleClickToggle.S(d6 += this.delaySlider.L());
            this.doubleClickToggle.o(d7 - 6.0);
            d6 += this.doubleClickToggle.L();
            if (this.doubleClickToggle.getBooleanValue().getEffectiveValue().booleanValue()) {
                this.doubleClickDelaySlider.setVisible(true);
                this.doubleClickDelaySlider.K(d);
                this.doubleClickDelaySlider.S(d6);
                this.doubleClickDelaySlider.o(d7);
                d6 += this.doubleClickDelaySlider.L();
            } else {
                this.doubleClickDelaySlider.setVisible(false);
                d6 += 5.0;
            }
            double d8 = (this.A() - 25.0) / 5.0;
            double d9 = this.G$src$D$1b2f02a() + 10.0;
            if (this.deleteButton != null) {
                this.deleteButton.K(d9);
                this.deleteButton.S(d6);
                this.deleteButton.Y(18.0);
                this.deleteButton.o(d8);
            }
            this.cancelButton.K(d9 += d8 + 2.5);
            this.cancelButton.S(d6);
            this.cancelButton.Y(18.0);
            this.cancelButton.o(d8 * 2.0);
            this.updateButton.K(d9 += d8 * 2.0 + 2.5);
            this.updateButton.S(d6);
            this.updateButton.Y(18.0);
            this.updateButton.o(d8 * 2.0);
        }
        d = this.G$src$D$1b2f02a() + this.A() - 15.0;
        if (this.settingsButton.isVisible()) {
            this.settingsButton.setOverrideColor(this.expanded ? FrameMacrosEditor.J.f : null);
            this.settingsButton.K(d);
            this.settingsButton.S(this.n());
            this.settingsButton.Y(18.0);
            d -= 5.0;
        }
        if (!this.expanded) {
            this.bindableInput.getBindLabel().setMaxWidth(20.0);
            this.bindableInput.K(d -= this.bindableInput.A());
            this.bindableInput.S(this.n() + 4.0);
            GuiRenderPrimitives.F("newclock", d -= 9.0, d4, 8.0, 8.0, FrameMacrosEditor.J.K);
        }
    }

    @Override
    public void g(GuiMouseEvent guiMouseEvent) {
        if (this.frameMacros.getActiveEditor() != null && this.frameMacros.getActiveEditor().equals(this) && !this.getBounds().J(guiMouseEvent.getX(), guiMouseEvent.getY())) {
            if (!this.settingsButton.isVisible()) {
                this.frameMacros.setActiveEditor(null);
                return;
            }
            this.settingsButton.dispatchPrimaryClick();
            return;
        }
        super.g(guiMouseEvent);
    }

    @Override
    public void I() {
    }


    public Macro getMacro() {
        return this.macro;
    }

    @Deprecated
    public Macro z() {
        return this.getMacro();
    }

    public FrameMacrosEditor(FrameMacros frameMacros, Macro macro) {
        this.updateButton = new TextButton("Update", 0.8, FrameMacrosEditor.J.B).setTransparentBackgroundBorder(FrameMacrosEditor.J.l);
        this.cancelButton = new TextButton("Cancel", 0.8, FrameMacrosEditor.J.B).setTransparentBackgroundBorder(FrameMacrosEditor.J.l);
        this.deleteButton = new AnimatedIconButtonComponent("newtrash", 0.8, FrameMacrosEditor.J.d);
        this.settingsButton = new IconButtonComponent("settingdots");
        this.updateButton.setDeriveTextColorFromBackground(false);
        this.cancelButton.setDeriveTextColorFromBackground(false);
        this.frameMacros = frameMacros;
        this.macro = macro;
        this.bindableInput = new BindableInputComponent(macro);
        FrameMacrosEditor frameMacrosEditor = this;
        this.settingsButton.addClickListener(() -> {
            this.expanded = !this.expanded;
            if (this.expanded) {
                frameMacros.setActiveEditor(frameMacrosEditor);
                this.originalMacroSnapshot = Macro.create(macro.getName()).loadJson(macro.toJson());
                this.doubleClickToggle.setVisible(true);
                this.delaySlider.setVisible(true);
                this.doubleClickDelaySlider.setVisible(true);
                this.cancelButton.setVisible(true);
                this.updateButton.setVisible(true);
                this.deleteButton.setVisible(true);
                this.bindableInput.setVisible(false);
            } else {
                frameMacros.setActiveEditor(null);
                this.doubleClickToggle.setVisible(false);
                this.delaySlider.setVisible(false);
                this.doubleClickDelaySlider.setVisible(false);
                this.cancelButton.setVisible(false);
                this.updateButton.setVisible(false);
                this.deleteButton.setVisible(false);
                this.bindableInput.setVisible(true);
            }
            frameMacros.refreshLayoutAfterChildrenChange();
        });
        this.delaySlider = new RandomRangeSliderComponent(macro.getDelay());
        this.doubleClickDelaySlider = new RandomRangeSliderComponent(macro.getDoubleClickDelay());
        this.doubleClickToggle = new BooleanToggleComponent(macro.getDoubleClick());
        this.doubleClickToggle.addMouseListener(new FrameMacrosEditorRefreshFrameMouseListener(this, frameMacros));
        this.deleteButton.addClickListener(() -> {
            Vape.INSTANCE.getMacrosManager().removeMacro(macro);
            frameMacros.setActiveEditor(null);
        });
        this.cancelButton.addClickListener(() -> {
            if (this.originalMacroSnapshot != null) {
                macro.loadJson(this.originalMacroSnapshot.toJson());
            }
            this.settingsButton.dispatchPrimaryClick();
        });
        this.updateButton.addClickListener(() -> {
            if (!this.settingsButton.isVisible()) {
                frameMacros.setActiveEditor(null);
            } else {
                this.settingsButton.dispatchPrimaryClick();
            }
        });
        this.doubleClickToggle.setVisible(false);
        this.doubleClickToggle.setUseExplicitWidth(true);
        this.doubleClickToggle.setDisabledOverlayColor(FrameMacrosEditor.J.m);
        this.delaySlider.setVisible(false);
        this.delaySlider.setUseExplicitWidth(true);
        this.delaySlider.setDisabledOverlayColor(FrameMacrosEditor.J.m);
        this.doubleClickDelaySlider.setVisible(false);
        this.doubleClickDelaySlider.setUseExplicitWidth(true);
        this.doubleClickDelaySlider.setDisabledOverlayColor(FrameMacrosEditor.J.m);
        this.cancelButton.setVisible(false);
        this.updateButton.setVisible(false);
        this.deleteButton.setVisible(false);
        this.deleteButton.setDisabledOverlayColor(FrameMacrosEditor.J.m);
        this.titleText = new FadingTruncatedTextComponent(macro.getName(), 40.0, 0.9, FrameMacrosEditor.J.Z, FrameMacrosEditor.J.m, false, false);
        this.addChildren(this.titleText, this.settingsButton, this.bindableInput, this.doubleClickToggle, this.delaySlider, this.doubleClickDelaySlider, this.cancelButton, this.updateButton, this.deleteButton);
    }

    @Override
    public double C() {
        return this.expanded ? (this.doubleClickToggle.getBooleanValue().getEffectiveValue().booleanValue() ? 120.0 : 90.0) : 18.0;
    }

    private void lambda$setInitialMode$4() {
        this.setVisible(false);
        this.frameMacros.setActiveEditor(null);
    }

    private void lambda$setInitialMode$5() {
        this.macro = Macro.create(this.macro.getName()).loadJson(this.macro.toJson());
        Vape.INSTANCE.getMacrosManager().addMacro(this.macro);
        this.setVisible(false);
        this.frameMacros.setActiveEditor(null);
    }

    @Override
    public double x() {
        return 110.0;
    }

    @Override
    public void F() {
    }

    @Override
    public void u() {
    }

    public void configureAsInitialMacroEditor() {
        this.settingsButton.dispatchPrimaryClick();
        this.settingsButton.setVisible(false);
        this.bindableInput.setVisible(false);
        this.deleteButton.setVisible(false);
        this.cancelButton.setLabelText("Cancel");
        this.cancelButton.setBackgroundAnimationColors(new Color(0, 0, 0, 0), FrameMacrosEditor.J.d);
        this.updateButton.setLabelText("Add");
        this.updateButton.setBackgroundAnimationColors(new Color(0, 0, 0, 0), FrameMacrosEditor.J.B);
        this.cancelButton.setClickListener(this::lambda$setInitialMode$4);
        this.updateButton.setClickListener(this::lambda$setInitialMode$5);
    }
}
