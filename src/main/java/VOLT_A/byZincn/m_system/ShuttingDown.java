package VOLT_A.byZincn.m_system;

import VOLT_A.byZincn.m_system.functional_units.Window;
import org.lwjgl.glfw.GLFW;

public class ShuttingDown {
    public static void stop(){
        GLFW.glfwDestroyWindow(Window.window);
        GLFW.glfwTerminate();
    }
}
