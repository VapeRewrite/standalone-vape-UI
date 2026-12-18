package gg.vape.wrapper.impl;

import gg.vape.wrapper.Wrapper;
import java.nio.FloatBuffer;
import java.nio.IntBuffer;

public class GL20 extends Wrapper {
    public static void w(int location, boolean transpose, FloatBuffer matrix) {
        org.lwjgl.opengl.GL20.glUniformMatrix4fv(location, transpose, matrix);
    }

    public static void x(int program, int parameter, IntBuffer values) {
        org.lwjgl.opengl.GL20.glGetProgramiv(program, parameter, values);
    }

    public GL20(Object object) {
        super(object);
    }
}
