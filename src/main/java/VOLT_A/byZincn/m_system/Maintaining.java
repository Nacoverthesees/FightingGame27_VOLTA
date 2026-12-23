package VOLT_A.byZincn.m_system;

import VOLT_A.byZincn.m_system.functional_units.Clock;
import VOLT_A.byZincn.m_system.functional_units.Window;
import org.lwjgl.glfw.GLFW;

public class Maintaining {
    public static void run(){
        while (!GLFW.glfwWindowShouldClose(Window.window)) {

            //dispose with window events
            GLFW.glfwPollEvents();

            //update clock
            Clock.time = GLFW.glfwGetTime();
        }
    }
}
