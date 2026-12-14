package gg.vape.standalone;

import org.lwjgl.glfw.GLFWErrorCallback;
import org.lwjgl.opengl.GL;
import org.lwjgl.opengl.GL11;
import org.lwjgl.system.MemoryUtil;

import static org.lwjgl.glfw.GLFW.*;

public final class CompatibilityProfileSmokeTest {
    private CompatibilityProfileSmokeTest() {
    }

    public static void main(String[] args) {
        GLFWErrorCallback.createPrint(System.err).set();
        if (!glfwInit()) {
            throw new IllegalStateException("GLFW initialization failed");
        }

        long window = MemoryUtil.NULL;
        try {
            glfwDefaultWindowHints();
            glfwWindowHint(GLFW_CONTEXT_VERSION_MAJOR, 3);
            glfwWindowHint(GLFW_CONTEXT_VERSION_MINOR, 2);
            glfwWindowHint(GLFW_OPENGL_PROFILE, GLFW_OPENGL_COMPAT_PROFILE);
            glfwWindowHint(GLFW_OPENGL_FORWARD_COMPAT, GLFW_FALSE);
            window = glfwCreateWindow(960, 600, "Vape UI source — GL compatibility smoke test", MemoryUtil.NULL, MemoryUtil.NULL);
            if (window == MemoryUtil.NULL) {
                throw new IllegalStateException("Could not create an OpenGL 3.2 compatibility-profile window");
            }

            glfwMakeContextCurrent(window);
            glfwSwapInterval(1);
            GL.createCapabilities();
            System.out.println("OpenGL compatibility context: " + GL11.glGetString(GL11.GL_VERSION));
            System.out.println("This window validates the standalone LWJGL 3 context only; it does not render the original GUI.");

            while (!glfwWindowShouldClose(window)) {
                if (glfwGetKey(window, GLFW_KEY_ESCAPE) == GLFW_PRESS) {
                    glfwSetWindowShouldClose(window, true);
                }
                GL11.glClearColor(0.10f, 0.11f, 0.14f, 1.0f);
                GL11.glClear(GL11.GL_COLOR_BUFFER_BIT);
                glfwSwapBuffers(window);
                glfwPollEvents();
            }
        } finally {
            if (window != MemoryUtil.NULL) {
                glfwDestroyWindow(window);
            }
            glfwTerminate();
            GLFWErrorCallback callback = glfwSetErrorCallback(null);
            if (callback != null) {
                callback.free();
            }
        }
    }
}
