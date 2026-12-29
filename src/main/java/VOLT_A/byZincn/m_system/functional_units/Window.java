package VOLT_A.byZincn.m_system.functional_units;

import org.lwjgl.glfw.GLFW;

public class Window {
    public static long window;
    public static int width;
    public static int height;

    public static void create(){
        width = 1280;
        height = 720;

        // Request OpenGL 3.3 Core Profile
        GLFW.glfwWindowHint(
                GLFW.GLFW_CONTEXT_VERSION_MAJOR,
                3
        );
        GLFW.glfwWindowHint(
                GLFW.GLFW_CONTEXT_VERSION_MINOR,
                3
        );
        GLFW.glfwWindowHint(
                GLFW.GLFW_OPENGL_PROFILE,
                GLFW.GLFW_OPENGL_CORE_PROFILE
        );
        GLFW.glfwWindowHint(
                GLFW.GLFW_OPENGL_FORWARD_COMPAT,
                GLFW.GLFW_TRUE
        );

        Window.window = GLFW.glfwCreateWindow(
                width,
                height,
                "VOLT:A",
                0,
                0
        );
        if (Window.window == 0) {
            GLFW.glfwTerminate();
            throw new IllegalStateException("Unable to create window");
        }


    }
}
