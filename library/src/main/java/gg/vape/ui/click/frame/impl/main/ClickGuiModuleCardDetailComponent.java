package gg.vape.ui.click.frame.impl.main;

import gg.vape.Vape;
import gg.vape.ui.click.GuiMouseEvent;
import gg.vape.ui.click.component.GuiComponent;
import gg.vape.ui.click.frame.impl.main.ClickGuiModuleCardRenderState;
import gg.vape.ui.font.SmoothFontRenderer;
import gg.vape.utils.StringUtils;
import gg.vape.utils.render.GuiRenderPrimitives;
import java.awt.Color;
import java.util.Collections;
import java.util.List;

public class ClickGuiModuleCardDetailComponent
extends GuiComponent {
    private static final double ELLIPSIS_CHARACTER_WIDTH = 3.0;
    private Color detailColor;
    private static final double MINIMUM_DETAIL_WIDTH = 1.0;
    private double maximumDetailWidth = 50.0;
    private float detailOpacity;
    private List<ClickGuiModuleCardRenderState> renderStates = Collections.emptyList();
    private static final double COLOR_MARKER_WIDTH = 2.5;
    private double fontScale = 0.7;
    private static final String ELLIPSIS = "...";

    public void setFontScale(double fontScale) {
        this.fontScale = fontScale;
    }

    @Deprecated
    public void O$src$V$wbyi9r(double fontScale) {
        this.setFontScale(fontScale);
    }

    @Override
    public double C() {
        return 0.0;
    }

    @Override
    public void H() {
        if (this.renderStates.isEmpty()) {
            return;
        }
        SmoothFontRenderer smoothFontRenderer = this.getFontRenderer(this.fontScale);
        double ellipsisWidth = smoothFontRenderer.N(ELLIPSIS);
        double lineHeight = smoothFontRenderer.d("A");
        double componentX = this.getX();
        double componentY = this.getY();
        double componentHeight = this.getRenderedHeight();
        double textY = componentY + componentHeight / 2.0 - lineHeight / 2.0;
        double textX = componentX;
        double remainingWidth = this.maximumDetailWidth;
        for (int stateIndex = 0; stateIndex < this.renderStates.size(); ++stateIndex) {
            ClickGuiModuleCardRenderState renderState = this.renderStates.get(stateIndex);
            if (renderState.hasColor()) {
                double markerWidth = 5.5;
                if (markerWidth <= remainingWidth) {
                    double markerX = textX + 1.5;
                    double markerY = componentY + componentHeight / 2.0 - 1.25;
                    Color color = this.applyDetailOpacity(renderState.getColor());
                    GuiRenderPrimitives.V(markerX, markerY, COLOR_MARKER_WIDTH, 1.0 / Vape.INSTANCE.getClientSettings().getGuiScaleFactor(), color);
                    textX += markerWidth;
                    remainingWidth -= markerWidth;
                    continue;
                }
                if (ellipsisWidth <= remainingWidth) {
                    smoothFontRenderer.d(ELLIPSIS, textX, textY, this.detailColor);
                }
                return;
            }
            if (!renderState.hasText()) continue;
            String text = renderState.getText();
            if (text.isEmpty()) continue;
            String displayText = StringUtils.l(text);
            if (displayText.isEmpty()) continue;
            double displayTextWidth = smoothFontRenderer.N(displayText);
            if (displayTextWidth <= remainingWidth) {
                smoothFontRenderer.d(displayText, textX, textY, this.detailColor);
                textX += displayTextWidth;
                remainingWidth -= displayTextWidth;
                continue;
            }
            String truncatedText = truncateTextToWidth(smoothFontRenderer, displayText, remainingWidth, ellipsisWidth);
            if (truncatedText != null) {
                smoothFontRenderer.d(truncatedText + ELLIPSIS, textX, textY, this.detailColor);
            } else if (ellipsisWidth <= remainingWidth) {
                smoothFontRenderer.d(ELLIPSIS, textX, textY, this.detailColor);
            }
            return;
        }
    }

    @Override
    public void g(GuiMouseEvent guiMouseEvent) {
    }

    private static String truncateTextToWidth(
            SmoothFontRenderer fontRenderer,
            String text,
            double availableWidth,
            double ellipsisWidth) {
        if (ellipsisWidth > availableWidth) {
            return null;
        }
        double textWidth = availableWidth - ellipsisWidth;
        int lowerBound = 0;
        int upperBound = text.length();
        int fittingCharacterCount = -1;
        while (lowerBound <= upperBound) {
            int midpoint = lowerBound + upperBound >>> 1;
            double candidateWidth = midpoint == 0 ? 0.0 : fontRenderer.N(text.substring(0, midpoint));
            if (candidateWidth <= textWidth) {
                fittingCharacterCount = midpoint;
                lowerBound = midpoint + 1;
                continue;
            }
            upperBound = midpoint - 1;
        }
        if (fittingCharacterCount <= 0) {
            return null;
        }
        return text.substring(0, fittingCharacterCount);
    }

    public ClickGuiModuleCardDetailComponent() {
        this.detailColor = ClickGuiModuleCardDetailComponent.J.A;
        this.detailOpacity = 1.0f;
    }

    @Override
    public double x() {
        return 0.0;
    }

    public boolean hasNoVisibleDetails() {
        if (this.renderStates.isEmpty()) {
            return true;
        }
        for (ClickGuiModuleCardRenderState renderState : this.renderStates) {
            if (renderState.hasColor()) {
                return false;
            }
            if (!renderState.hasText() || renderState.getText().isEmpty()) continue;
            return false;
        }
        return true;
    }

    @Deprecated
    public boolean a$src$Z$86w47b() {
        return this.hasNoVisibleDetails();
    }

    public void setRenderStates(List<ClickGuiModuleCardRenderState> renderStates) {
        this.renderStates = renderStates != null ? renderStates : Collections.emptyList();
    }

    @Deprecated
    public void Y(List<ClickGuiModuleCardRenderState> renderStates) {
        this.setRenderStates(renderStates);
    }


    public void setDetailColor(Color detailColor) {
        this.detailColor = detailColor;
    }

    @Deprecated
    public void n(Color detailColor) {
        this.setDetailColor(detailColor);
    }

    @Override
    public void F() {
    }

    public void setMaximumDetailWidth(double maximumDetailWidth) {
        this.maximumDetailWidth = maximumDetailWidth;
    }

    @Deprecated
    public void J(double maximumDetailWidth) {
        this.setMaximumDetailWidth(maximumDetailWidth);
    }

    @Override
    public void I() {
    }

    @Override
    public void u() {
    }

    private Color applyDetailOpacity(Color color) {
        if (this.detailOpacity >= 1.0f) {
            return color;
        }
        int alpha = Math.max(0, Math.round((float)color.getAlpha() * this.detailOpacity));
        return new Color(color.getRed(), color.getGreen(), color.getBlue(), alpha);
    }

    public List<ClickGuiModuleCardRenderState> getRenderStates() {
        return this.renderStates;
    }

    @Deprecated
    public List<ClickGuiModuleCardRenderState> l$src$Ljava_util_List_$1f3xl5l() {
        return this.getRenderStates();
    }

    public String getPlainText() {
        StringBuilder stringBuilder = new StringBuilder();
        for (ClickGuiModuleCardRenderState renderState : this.renderStates) {
            if (renderState.hasText()) {
                stringBuilder.append(renderState.getText());
                continue;
            }
            if (!renderState.hasColor()) continue;
            stringBuilder.append("\u25cf");
        }
        return stringBuilder.toString();
    }

    @Deprecated
    public String I$src$Ljava_lang_String_$q2yz37() {
        return this.getPlainText();
    }

    public void setDetailOpacity(float detailOpacity) {
        this.detailOpacity = detailOpacity;
    }

    @Deprecated
    public void K(float detailOpacity) {
        this.setDetailOpacity(detailOpacity);
    }

}

