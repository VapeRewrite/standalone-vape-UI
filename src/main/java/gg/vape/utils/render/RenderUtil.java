package gg.vape.utils.render;

import gg.vape.Vape;
import gg.vape.runtime.NativeBridge;
import gg.vape.unmap.GLUtils;
import gg.vape.utils.datas.HSBAData;
import gg.vape.utils.datas.HSBData;
import gg.vape.utils.datas.SearchResultData;
import gg.vape.wrapper.impl.Entity;
import gg.vape.wrapper.impl.ForgeVersion;
import gg.vape.wrapper.impl.Minecraft;
import gg.vape.wrapper.impl.RenderManager;
import java.awt.Color;
import org.lwjgl.opengl.GL11;

public class RenderUtil {
    private static final GLUtils boxOutlineBuffer;
    private static final GLUtils boxFillBuffer;
    private static final GLUtils boxTriangleBuffer;
    private static final GLUtils globalOutlineBuffer;

    public static void m(SearchResultData searchResultData, double d, double d2, double d3) {
        RenderUtil.u(searchResultData.F, searchResultData.O, searchResultData.D, 1.0, 1.0, 1.0, 0.1, searchResultData.O(), null, d, d2, d3);
    }

    static {
        globalOutlineBuffer = Vape.INSTANCE.getGlUtils();
        boxFillBuffer = new GLUtils();
        boxFillBuffer.initializeVertexBuffer(48, 7);
        boxOutlineBuffer = new GLUtils();
        boxOutlineBuffer.initializeVertexBuffer(24, 1);
        boxTriangleBuffer = new GLUtils();
        boxTriangleBuffer.initializeVertexBuffer(36, 4);
    }

    public static void L(double d, double d2, double d3, HSBData hSBData) {
        float f = 0.0f;
        if (hSBData instanceof HSBAData) {
            HSBAData hSBAData = (HSBAData)hSBData;
            f = hSBAData.n();
        }
        RenderUtil.q(d, d2, d3, hSBData.F, hSBData.O, hSBData.D, new Color(255 - hSBData.U.getRed(), 255 - hSBData.U.getGreen(), 255 - hSBData.U.getBlue(), hSBData.U.getAlpha()), hSBData.U, f);
    }

    public static void D(HSBData hSBData, double d, double d2, double d3) {
        RenderUtil.u(hSBData.F, hSBData.O, hSBData.D, 1.0, 1.0, 1.0, 0.1, hSBData.U, null, d, d2, d3);
    }

    public static void d() {
        OpenGlBackendHolder.backend.pushMatrix();
        if (ForgeVersion.MC_1_16_5.d()) {
            RenderUtil.p();
        }
    }

    public static void q(double d, double d2, double d3, double d4, double d5, double d6, Color color, Color color2, float f) {
        if (GuiRenderPrimitives.d()) {
            double d7 = d4 + 1.0 - d;
            double d8 = d4 - d;
            double d9 = d5 + 1.0 - d2;
            double d10 = d5 - d2;
            double d11 = d6 + 1.0 - d3;
            double d12 = d6 - d3;
            BufferedRenderPrimitives.fillQuad(d8, d10, d12, d8, d9, d12, d7, d10, d12, d7, d9, d12, color2);
            BufferedRenderPrimitives.fillQuad(d7, d10, d11, d7, d9, d11, d8, d10, d11, d8, d9, d11, color2);
            BufferedRenderPrimitives.fillQuad(d7, d9, d12, d7, d10, d12, d8, d9, d12, d8, d10, d12, color2);
            BufferedRenderPrimitives.fillQuad(d8, d9, d11, d8, d10, d11, d7, d9, d11, d7, d10, d11, color2);
            BufferedRenderPrimitives.fillQuad(d8, d9, d12, d7, d9, d12, d7, d9, d11, d8, d9, d11, color2);
            BufferedRenderPrimitives.fillQuad(d8, d9, d12, d8, d9, d11, d7, d9, d11, d7, d9, d12, color2);
            BufferedRenderPrimitives.fillQuad(d8, d10, d12, d7, d10, d12, d7, d10, d11, d8, d10, d11, color2);
            BufferedRenderPrimitives.fillQuad(d8, d10, d12, d8, d10, d11, d7, d10, d11, d7, d10, d12, color2);
            BufferedRenderPrimitives.fillQuad(d8, d10, d12, d8, d9, d12, d8, d10, d11, d8, d9, d11, color2);
            BufferedRenderPrimitives.fillQuad(d7, d10, d11, d7, d9, d11, d7, d10, d12, d7, d9, d12, color2);
            BufferedRenderPrimitives.fillQuad(d8, d9, d11, d8, d10, d11, d8, d9, d12, d8, d10, d12, color2);
            BufferedRenderPrimitives.fillQuad(d7, d9, d12, d7, d10, d12, d7, d9, d11, d7, d10, d11, color2);
            if ((double)f > 0.1) {
                BufferedRenderPrimitives.drawLine3D(d8, d10, d12, d8, d9, d12, 3.0f, color);
                BufferedRenderPrimitives.drawLine3D(d7, d10, d12, d7, d9, d12, 3.0f, color);
                BufferedRenderPrimitives.drawLine3D(d8, d10, d11, d8, d9, d11, 3.0f, color);
                BufferedRenderPrimitives.drawLine3D(d7, d10, d11, d7, d9, d11, 3.0f, color);
                BufferedRenderPrimitives.drawLine3D(d7, d10, d12, d7, d10, d11, 3.0f, color);
                BufferedRenderPrimitives.drawLine3D(d7, d9, d12, d7, d9, d11, 3.0f, color);
                BufferedRenderPrimitives.drawLine3D(d8, d10, d12, d8, d10, d11, 3.0f, color);
                BufferedRenderPrimitives.drawLine3D(d8, d9, d12, d8, d9, d11, 3.0f, color);
                BufferedRenderPrimitives.drawLine3D(d8, d10, d12, d7, d10, d12, 3.0f, color);
                BufferedRenderPrimitives.drawLine3D(d8, d9, d12, d7, d9, d12, 3.0f, color);
                BufferedRenderPrimitives.drawLine3D(d8, d10, d11, d7, d10, d11, 3.0f, color);
                BufferedRenderPrimitives.drawLine3D(d8, d9, d11, d7, d9, d11, 3.0f, color);
            }
            return;
        }
        GL11.glColor4d((double)((float)color2.getRed() / 255.0f), (double)((float)color2.getGreen() / 255.0f), (double)((float)color2.getBlue() / 255.0f), (double)((float)color2.getAlpha() / 255.0f));
        boxFillBuffer.reset();
        double d13 = d4 + 1.0 - d;
        double d14 = d4 - d;
        double d15 = d5 + 1.0 - d2;
        double d16 = d5 - d2;
        double d17 = d6 + 1.0 - d3;
        double d18 = d6 - d3;
        boxFillBuffer.addVertex(d14, d16, d18);
        boxFillBuffer.addVertex(d14, d15, d18);
        boxFillBuffer.addVertex(d13, d16, d18);
        boxFillBuffer.addVertex(d13, d15, d18);
        boxFillBuffer.addVertex(d13, d16, d17);
        boxFillBuffer.addVertex(d13, d15, d17);
        boxFillBuffer.addVertex(d14, d16, d17);
        boxFillBuffer.addVertex(d14, d15, d17);
        boxFillBuffer.addVertex(d13, d15, d18);
        boxFillBuffer.addVertex(d13, d16, d18);
        boxFillBuffer.addVertex(d14, d15, d18);
        boxFillBuffer.addVertex(d14, d16, d18);
        boxFillBuffer.addVertex(d14, d15, d17);
        boxFillBuffer.addVertex(d14, d16, d17);
        boxFillBuffer.addVertex(d13, d15, d17);
        boxFillBuffer.addVertex(d13, d16, d17);
        boxFillBuffer.addVertex(d14, d15, d18);
        boxFillBuffer.addVertex(d13, d15, d18);
        boxFillBuffer.addVertex(d13, d15, d17);
        boxFillBuffer.addVertex(d14, d15, d17);
        boxFillBuffer.addVertex(d14, d15, d18);
        boxFillBuffer.addVertex(d14, d15, d17);
        boxFillBuffer.addVertex(d13, d15, d17);
        boxFillBuffer.addVertex(d13, d15, d18);
        boxFillBuffer.addVertex(d14, d16, d18);
        boxFillBuffer.addVertex(d13, d16, d18);
        boxFillBuffer.addVertex(d13, d16, d17);
        boxFillBuffer.addVertex(d14, d16, d17);
        boxFillBuffer.addVertex(d14, d16, d18);
        boxFillBuffer.addVertex(d14, d16, d17);
        boxFillBuffer.addVertex(d13, d16, d17);
        boxFillBuffer.addVertex(d13, d16, d18);
        boxFillBuffer.addVertex(d14, d16, d18);
        boxFillBuffer.addVertex(d14, d15, d18);
        boxFillBuffer.addVertex(d14, d16, d17);
        boxFillBuffer.addVertex(d14, d15, d17);
        boxFillBuffer.addVertex(d13, d16, d17);
        boxFillBuffer.addVertex(d13, d15, d17);
        boxFillBuffer.addVertex(d13, d16, d18);
        boxFillBuffer.addVertex(d13, d15, d18);
        boxFillBuffer.addVertex(d14, d15, d17);
        boxFillBuffer.addVertex(d14, d16, d17);
        boxFillBuffer.addVertex(d14, d15, d18);
        boxFillBuffer.addVertex(d14, d16, d18);
        boxFillBuffer.addVertex(d13, d15, d18);
        boxFillBuffer.addVertex(d13, d16, d18);
        boxFillBuffer.addVertex(d13, d15, d17);
        boxFillBuffer.addVertex(d13, d16, d17);
        boxFillBuffer.uploadAndDraw();
        if (f > 0.0f) {
            GL11.glColor4d((double)((double)color.getRed() / 255.0), (double)((double)color.getGreen() / 255.0), (double)((double)color.getBlue() / 255.0), (double)0.7);
            GL11.glLineWidth((float)3.0f);
            globalOutlineBuffer.reset();
            globalOutlineBuffer.addVertex(d14, d16, d18);
            globalOutlineBuffer.addVertex(d14, d15, d18);
            globalOutlineBuffer.addVertex(d13, d16, d18);
            globalOutlineBuffer.addVertex(d13, d15, d18);
            globalOutlineBuffer.addVertex(d14, d16, d17);
            globalOutlineBuffer.addVertex(d14, d15, d17);
            globalOutlineBuffer.addVertex(d13, d16, d17);
            globalOutlineBuffer.addVertex(d13, d15, d17);
            globalOutlineBuffer.addVertex(d13, d16, d18);
            globalOutlineBuffer.addVertex(d13, d16, d17);
            globalOutlineBuffer.addVertex(d13, d15, d18);
            globalOutlineBuffer.addVertex(d13, d15, d17);
            globalOutlineBuffer.addVertex(d14, d16, d18);
            globalOutlineBuffer.addVertex(d14, d16, d17);
            globalOutlineBuffer.addVertex(d14, d15, d18);
            globalOutlineBuffer.addVertex(d14, d15, d17);
            globalOutlineBuffer.addVertex(d14, d16, d18);
            globalOutlineBuffer.addVertex(d13, d16, d18);
            globalOutlineBuffer.addVertex(d14, d15, d18);
            globalOutlineBuffer.addVertex(d13, d15, d18);
            globalOutlineBuffer.addVertex(d14, d16, d17);
            globalOutlineBuffer.addVertex(d13, d16, d17);
            globalOutlineBuffer.addVertex(d14, d15, d17);
            globalOutlineBuffer.addVertex(d13, d15, d17);
            globalOutlineBuffer.uploadAndDraw();
        }
    }

    public static void x(double d, double d2, double d3, double d4, double d5, double d6, Color color, double d7, double d8, double d9) {
        double d10 = d + d4 - d7;
        double d11 = d - d7;
        double d12 = d2 + d5 - d8;
        double d13 = d2 - d8;
        double d14 = d3 + d6 - d9;
        double d15 = d3 - d9;
        boxTriangleBuffer.addVertex(d11, d13, d15);
        boxTriangleBuffer.addVertex(d10, d13, d15);
        boxTriangleBuffer.addVertex(d11, d12, d15);
        boxTriangleBuffer.addVertex(d10, d13, d15);
        boxTriangleBuffer.addVertex(d10, d12, d15);
        boxTriangleBuffer.addVertex(d11, d12, d15);
        boxTriangleBuffer.addVertex(d11, d13, d14);
        boxTriangleBuffer.addVertex(d11, d12, d14);
        boxTriangleBuffer.addVertex(d10, d13, d14);
        boxTriangleBuffer.addVertex(d10, d13, d14);
        boxTriangleBuffer.addVertex(d11, d12, d14);
        boxTriangleBuffer.addVertex(d10, d12, d14);
        boxTriangleBuffer.addVertex(d11, d13, d15);
        boxTriangleBuffer.addVertex(d11, d12, d14);
        boxTriangleBuffer.addVertex(d11, d13, d14);
        boxTriangleBuffer.addVertex(d11, d13, d15);
        boxTriangleBuffer.addVertex(d11, d12, d15);
        boxTriangleBuffer.addVertex(d11, d12, d14);
        boxTriangleBuffer.addVertex(d10, d13, d15);
        boxTriangleBuffer.addVertex(d10, d13, d14);
        boxTriangleBuffer.addVertex(d10, d12, d14);
        boxTriangleBuffer.addVertex(d10, d13, d15);
        boxTriangleBuffer.addVertex(d10, d12, d14);
        boxTriangleBuffer.addVertex(d10, d12, d15);
        boxTriangleBuffer.addVertex(d11, d12, d15);
        boxTriangleBuffer.addVertex(d10, d12, d14);
        boxTriangleBuffer.addVertex(d11, d12, d14);
        boxTriangleBuffer.addVertex(d11, d12, d15);
        boxTriangleBuffer.addVertex(d10, d12, d15);
        boxTriangleBuffer.addVertex(d10, d12, d14);
        boxTriangleBuffer.addVertex(d11, d13, d15);
        boxTriangleBuffer.addVertex(d11, d13, d14);
        boxTriangleBuffer.addVertex(d10, d13, d14);
        boxTriangleBuffer.addVertex(d11, d13, d15);
        boxTriangleBuffer.addVertex(d10, d13, d14);
        boxTriangleBuffer.addVertex(d10, d13, d15);
        if (color != null) {
            GL11.glColor4d((double)((float)color.getRed() / 255.0f), (double)((float)color.getGreen() / 255.0f), (double)((float)color.getBlue() / 255.0f), (double)((float)color.getAlpha() / 255.0f));
            boxTriangleBuffer.uploadAndDraw();
        }
    }


    public static Color N(Color color) {
        int n = color.getRGB();
        n = 0xFFFFFF - n;
        return new Color(n);
    }

    public static void u(double d, double d2, double d3, double d4, double d5, double d6, double d7, Color color, Color color2, double d8, double d9, double d10) {
        double d11;
        double d12;
        double d13;
        double d14;
        double d15;
        double d16;
        if (GuiRenderPrimitives.d()) {
            double d17 = d + d4 - d8;
            double d18 = d - d8;
            double d19 = d2 + d5 - d9;
            double d20 = d2 - d9;
            double d21 = d3 + d6 - d10;
            double d22 = d3 - d10;
            if (color2 != null) {
                BufferedRenderPrimitives.fillBox(d18, d20, d22, d17, d19, d21, color2);
            }
            if (color != null) {
                BufferedRenderPrimitives.drawBoxOutline(d18, d20, d22, d17, d19, d21, color);
            }
            return;
        }
        if (color2 != null) {
            GL11.glColor4d((double)((float)color2.getRed() / 255.0f), (double)((float)color2.getGreen() / 255.0f), (double)((float)color2.getBlue() / 255.0f), (double)((float)color2.getAlpha() / 255.0f));
            boxFillBuffer.reset();
            d16 = d + d4 - d8;
            d15 = d - d8;
            d14 = d2 + d5 - d9;
            d13 = d2 - d9;
            d12 = d3 + d6 - d10;
            d11 = d3 - d10;
            boxFillBuffer.addVertex(d15, d13, d11);
            boxFillBuffer.addVertex(d15, d14, d11);
            boxFillBuffer.addVertex(d16, d13, d11);
            boxFillBuffer.addVertex(d16, d14, d11);
            boxFillBuffer.addVertex(d16, d13, d12);
            boxFillBuffer.addVertex(d16, d14, d12);
            boxFillBuffer.addVertex(d15, d13, d12);
            boxFillBuffer.addVertex(d15, d14, d12);
            boxFillBuffer.addVertex(d16, d14, d11);
            boxFillBuffer.addVertex(d16, d13, d11);
            boxFillBuffer.addVertex(d15, d14, d11);
            boxFillBuffer.addVertex(d15, d13, d11);
            boxFillBuffer.addVertex(d15, d14, d12);
            boxFillBuffer.addVertex(d15, d13, d12);
            boxFillBuffer.addVertex(d16, d14, d12);
            boxFillBuffer.addVertex(d16, d13, d12);
            boxFillBuffer.addVertex(d15, d14, d11);
            boxFillBuffer.addVertex(d16, d14, d11);
            boxFillBuffer.addVertex(d16, d14, d12);
            boxFillBuffer.addVertex(d15, d14, d12);
            boxFillBuffer.addVertex(d15, d14, d11);
            boxFillBuffer.addVertex(d15, d14, d12);
            boxFillBuffer.addVertex(d16, d14, d12);
            boxFillBuffer.addVertex(d16, d14, d11);
            boxFillBuffer.addVertex(d15, d13, d11);
            boxFillBuffer.addVertex(d16, d13, d11);
            boxFillBuffer.addVertex(d16, d13, d12);
            boxFillBuffer.addVertex(d15, d13, d12);
            boxFillBuffer.addVertex(d15, d13, d11);
            boxFillBuffer.addVertex(d15, d13, d12);
            boxFillBuffer.addVertex(d16, d13, d12);
            boxFillBuffer.addVertex(d16, d13, d11);
            boxFillBuffer.addVertex(d15, d13, d11);
            boxFillBuffer.addVertex(d15, d14, d11);
            boxFillBuffer.addVertex(d15, d13, d12);
            boxFillBuffer.addVertex(d15, d14, d12);
            boxFillBuffer.addVertex(d16, d13, d12);
            boxFillBuffer.addVertex(d16, d14, d12);
            boxFillBuffer.addVertex(d16, d13, d11);
            boxFillBuffer.addVertex(d16, d14, d11);
            boxFillBuffer.addVertex(d15, d14, d12);
            boxFillBuffer.addVertex(d15, d13, d12);
            boxFillBuffer.addVertex(d15, d14, d11);
            boxFillBuffer.addVertex(d15, d13, d11);
            boxFillBuffer.addVertex(d16, d14, d11);
            boxFillBuffer.addVertex(d16, d13, d11);
            boxFillBuffer.addVertex(d16, d14, d12);
            boxFillBuffer.addVertex(d16, d13, d12);
            boxFillBuffer.uploadAndDraw();
        }
        if (color != null) {
            GL11.glColor4d((double)((float)color.getRed() / 255.0f), (double)((float)color.getGreen() / 255.0f), (double)((float)color.getBlue() / 255.0f), (double)((float)color.getAlpha() / 255.0f));
            boxOutlineBuffer.reset();
            d16 = d + d4 - d8;
            d15 = d - d8;
            d14 = d2 + d5 - d9;
            d13 = d2 - d9;
            d12 = d3 + d6 - d10;
            d11 = d3 - d10;
            boxOutlineBuffer.addVertex(d15, d13, d11);
            boxOutlineBuffer.addVertex(d16, d13, d11);
            boxOutlineBuffer.addVertex(d16, d13, d11);
            boxOutlineBuffer.addVertex(d16, d13, d12);
            boxOutlineBuffer.addVertex(d16, d13, d12);
            boxOutlineBuffer.addVertex(d15, d13, d12);
            boxOutlineBuffer.addVertex(d15, d13, d12);
            boxOutlineBuffer.addVertex(d15, d13, d11);
            boxOutlineBuffer.addVertex(d15, d14, d11);
            boxOutlineBuffer.addVertex(d16, d14, d11);
            boxOutlineBuffer.addVertex(d16, d14, d11);
            boxOutlineBuffer.addVertex(d16, d14, d12);
            boxOutlineBuffer.addVertex(d16, d14, d12);
            boxOutlineBuffer.addVertex(d15, d14, d12);
            boxOutlineBuffer.addVertex(d15, d14, d12);
            boxOutlineBuffer.addVertex(d15, d14, d11);
            boxOutlineBuffer.addVertex(d15, d13, d11);
            boxOutlineBuffer.addVertex(d15, d14, d11);
            boxOutlineBuffer.addVertex(d16, d13, d11);
            boxOutlineBuffer.addVertex(d16, d14, d11);
            boxOutlineBuffer.addVertex(d16, d13, d12);
            boxOutlineBuffer.addVertex(d16, d14, d12);
            boxOutlineBuffer.addVertex(d15, d13, d12);
            boxOutlineBuffer.addVertex(d15, d14, d12);
            boxOutlineBuffer.uploadAndDraw();
        }
    }

    public static void p() {
        RenderUtil.f(Minecraft.D());
    }

    public static void Y() {
        OpenGlBackendHolder.backend.popMatrix();
    }

    public static void f(RenderManager renderManager) {
    }

    public static void w(double d, double d2, double d3, double d4, double d5, double d6, Color color) {
        if (GuiRenderPrimitives.d()) {
            double d7 = d4 + 1.0 - d;
            double d8 = d4 - d;
            double d9 = d5 + 1.0 - d2;
            double d10 = d5 - d2;
            double d11 = d6 + 1.0 - d3;
            double d12 = d6 - d3;
            BufferedRenderPrimitives.fillQuad(d8, d10, d12, d8, d9, d12, d7, d10, d12, d7, d9, d12, color);
            BufferedRenderPrimitives.fillQuad(d7, d10, d11, d7, d9, d11, d8, d10, d11, d8, d9, d11, color);
            BufferedRenderPrimitives.fillQuad(d7, d9, d12, d7, d10, d12, d8, d9, d12, d8, d10, d12, color);
            BufferedRenderPrimitives.fillQuad(d8, d9, d11, d8, d10, d11, d7, d9, d11, d7, d10, d11, color);
            BufferedRenderPrimitives.fillQuad(d8, d9, d12, d7, d9, d12, d7, d9, d11, d8, d9, d11, color);
            BufferedRenderPrimitives.fillQuad(d8, d9, d12, d8, d9, d11, d7, d9, d11, d7, d9, d12, color);
            BufferedRenderPrimitives.fillQuad(d8, d10, d12, d7, d10, d12, d7, d10, d11, d8, d10, d11, color);
            BufferedRenderPrimitives.fillQuad(d8, d10, d12, d8, d10, d11, d7, d10, d11, d7, d10, d12, color);
            BufferedRenderPrimitives.fillQuad(d8, d10, d12, d8, d9, d12, d8, d10, d11, d8, d9, d11, color);
            BufferedRenderPrimitives.fillQuad(d7, d10, d11, d7, d9, d11, d7, d10, d12, d7, d9, d12, color);
            BufferedRenderPrimitives.fillQuad(d8, d9, d11, d8, d10, d11, d8, d9, d12, d8, d10, d12, color);
            BufferedRenderPrimitives.fillQuad(d7, d9, d12, d7, d10, d12, d7, d9, d11, d7, d10, d11, color);
            return;
        }
        GL11.glColor4d((double)((float)color.getRed() / 255.0f), (double)((float)color.getGreen() / 255.0f), (double)((float)color.getBlue() / 255.0f), (double)((float)color.getAlpha() / 255.0f));
        boxFillBuffer.reset();
        double d13 = d4 + 1.0 - d;
        double d14 = d4 - d;
        double d15 = d5 + 1.0 - d2;
        double d16 = d5 - d2;
        double d17 = d6 + 1.0 - d3;
        double d18 = d6 - d3;
        boxFillBuffer.addVertex(d14, d16, d18);
        boxFillBuffer.addVertex(d14, d15, d18);
        boxFillBuffer.addVertex(d13, d16, d18);
        boxFillBuffer.addVertex(d13, d15, d18);
        boxFillBuffer.addVertex(d13, d16, d17);
        boxFillBuffer.addVertex(d13, d15, d17);
        boxFillBuffer.addVertex(d14, d16, d17);
        boxFillBuffer.addVertex(d14, d15, d17);
        boxFillBuffer.addVertex(d13, d15, d18);
        boxFillBuffer.addVertex(d13, d16, d18);
        boxFillBuffer.addVertex(d14, d15, d18);
        boxFillBuffer.addVertex(d14, d16, d18);
        boxFillBuffer.addVertex(d14, d15, d17);
        boxFillBuffer.addVertex(d14, d16, d17);
        boxFillBuffer.addVertex(d13, d15, d17);
        boxFillBuffer.addVertex(d13, d16, d17);
        boxFillBuffer.addVertex(d14, d15, d18);
        boxFillBuffer.addVertex(d13, d15, d18);
        boxFillBuffer.addVertex(d13, d15, d17);
        boxFillBuffer.addVertex(d14, d15, d17);
        boxFillBuffer.addVertex(d14, d15, d18);
        boxFillBuffer.addVertex(d14, d15, d17);
        boxFillBuffer.addVertex(d13, d15, d17);
        boxFillBuffer.addVertex(d13, d15, d18);
        boxFillBuffer.addVertex(d14, d16, d18);
        boxFillBuffer.addVertex(d13, d16, d18);
        boxFillBuffer.addVertex(d13, d16, d17);
        boxFillBuffer.addVertex(d14, d16, d17);
        boxFillBuffer.addVertex(d14, d16, d18);
        boxFillBuffer.addVertex(d14, d16, d17);
        boxFillBuffer.addVertex(d13, d16, d17);
        boxFillBuffer.addVertex(d13, d16, d18);
        boxFillBuffer.addVertex(d14, d16, d18);
        boxFillBuffer.addVertex(d14, d15, d18);
        boxFillBuffer.addVertex(d14, d16, d17);
        boxFillBuffer.addVertex(d14, d15, d17);
        boxFillBuffer.addVertex(d13, d16, d17);
        boxFillBuffer.addVertex(d13, d15, d17);
        boxFillBuffer.addVertex(d13, d16, d18);
        boxFillBuffer.addVertex(d13, d15, d18);
        boxFillBuffer.addVertex(d14, d15, d17);
        boxFillBuffer.addVertex(d14, d16, d17);
        boxFillBuffer.addVertex(d14, d15, d18);
        boxFillBuffer.addVertex(d14, d16, d18);
        boxFillBuffer.addVertex(d13, d15, d18);
        boxFillBuffer.addVertex(d13, d16, d18);
        boxFillBuffer.addVertex(d13, d15, d17);
        boxFillBuffer.addVertex(d13, d16, d17);
        boxFillBuffer.uploadAndDraw();
    }

    public static void k(Entity entity, double d, Color color, Color color2, float f) {
        double d2 = RenderManager.getInterpolatedRenderPosX();
        double d3 = RenderManager.getInterpolatedRenderPosY();
        double d4 = RenderManager.getInterpolatedRenderPosZ();
        double d5 = entity.M() + (entity.z() - entity.M()) * (double)f;
        double d6 = entity.W() + (entity.N() - entity.W()) * (double)f;
        double d7 = entity.m$src$D$fwnne5() + (entity.h() - entity.m$src$D$fwnne5()) * (double)f;
        RenderUtil.d();
        Minecraft.m$src$Lgg_vape_wrapper_impl_EntityRenderer_$13begmf().B(1.0);
        boolean bl = OpenGlBackendHolder.backend.isCapabilityEnabled(3042);
        boolean bl2 = OpenGlBackendHolder.backend.isCapabilityEnabled(2929);
        boolean bl3 = OpenGlBackendHolder.backend.isCapabilityEnabled(3553);
        boolean bl4 = GL11.glGetBoolean((int)2930);
        if (!bl) {
            OpenGlBackendHolder.backend.enableCapability(3042);
        }
        if (bl2) {
            OpenGlBackendHolder.backend.disableCapability(2929);
        }
        if (bl3) {
            OpenGlBackendHolder.backend.disableCapability(3553);
        }
        if (bl4) {
            OpenGlBackendHolder.backend.setDepthMask(false);
        }
        GL11.glBlendFunc((int)770, (int)771);
        OpenGlBackendHolder.backend.setLineWidth(1.5f);
        OpenGlBackendHolder.backend.enableCapability(2848);
        double d8 = 0.15;
        RenderUtil.u(d5 - (double)(entity.f$src$F$fst3ac() / 2.0f) - d8, d6, d7 - (double)(entity.f$src$F$fst3ac() / 2.0f) - d8, (double)entity.f$src$F$fst3ac() + d8 * 2.0, entity.Y(), (double)entity.f$src$F$fst3ac() + d8 * 2.0, d, color, color2, d2, d3, d4);
        if (bl4) {
            OpenGlBackendHolder.backend.setDepthMask(true);
        }
        if (bl2) {
            OpenGlBackendHolder.backend.enableCapability(2929);
        }
        if (bl3) {
            OpenGlBackendHolder.backend.enableCapability(3553);
        }
        if (bl) {
            OpenGlBackendHolder.backend.disableCapability(3042);
        }
        OpenGlBackendHolder.backend.disableCapability(2848);
        Minecraft.m$src$Lgg_vape_wrapper_impl_EntityRenderer_$13begmf().O(1.0);
        RenderUtil.Y();
    }

    public static void c(SearchResultData searchResultData, double d, double d2, double d3) {
        RenderUtil.x(searchResultData.F, searchResultData.O, searchResultData.D, 1.0, 1.0, 1.0, searchResultData.O(), d, d2, d3);
    }

    public static double[] W(double d, double d2, double d3) {
        if (GuiRenderPrimitives.d()) {
            double[] dArray = new double[3];
            RenderVector4f renderVector4f = new RenderVector4f(d, d2, d3, 1.0);
            RenderVector4f renderVector4f2 = new RenderVector4f(0.0f, 0.0f, 0.0f, 0.0f);
            RenderMatrix4f renderMatrix4f = BufferedGuiRenderPrimitives.matrixStack.peek();
            RenderMatrix4f renderMatrix4f2 = BufferedGuiRenderPrimitives.viewMatrix;
            RenderMatrix4f renderMatrix4f3 = BufferedGuiRenderPrimitives.projectionMatrix;
            renderMatrix4f.transform(renderVector4f, renderVector4f2);
            renderMatrix4f2.transform(renderVector4f2, renderVector4f);
            renderMatrix4f3.transform(renderVector4f, renderVector4f2);
            if ((double)renderVector4f2.w == 0.0) {
                return dArray;
            }
            renderVector4f2.w = 1.0f / renderVector4f2.w * 0.5f;
            renderVector4f2.x = renderVector4f2.x * renderVector4f2.w + 0.5f;
            renderVector4f2.y = renderVector4f2.y * renderVector4f2.w + 0.5f;
            renderVector4f2.z = renderVector4f2.z * renderVector4f2.w + 0.5f;
            dArray[0] = renderVector4f2.x * (float)Minecraft.J();
            dArray[1] = renderVector4f2.y * (float)Minecraft.h();
            dArray[2] = renderVector4f2.z;
            return dArray;
        }
        return NativeBridge.trn(d, d2, d3);
    }
}
