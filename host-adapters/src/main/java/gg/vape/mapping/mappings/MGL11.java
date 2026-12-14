package gg.vape.mapping.mappings;

import java.nio.FloatBuffer;
import java.nio.IntBuffer;
import org.lwjgl.opengl.GL11;

public class MGL11 {
    public static void H(MGL11 ignored, int size, int type, int stride, FloatBuffer pointer) {
        GL11.glVertexPointer(size, type, stride, pointer);
    }

    public static void Y(MGL11 ignored, int name, FloatBuffer values) {
        GL11.glGetFloatv(name, values);
    }

    public static void X(MGL11 ignored, int name, IntBuffer values) {
        GL11.glGetIntegerv(name, values);
    }

    public static void J(MGL11 ignored, FloatBuffer matrix) {
        GL11.glMultMatrixf(matrix);
    }
}
