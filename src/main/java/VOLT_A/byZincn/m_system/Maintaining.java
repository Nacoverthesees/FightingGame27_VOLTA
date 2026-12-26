package VOLT_A.byZincn.m_system;

import VOLT_A.byZincn.a_system.render_rel.RenderBaseBehavior;
import VOLT_A.byZincn.a_system.render_rel.RenderSchedule;
import VOLT_A.byZincn.m_system.functional_units.Clock;
import VOLT_A.byZincn.m_system.functional_units.Window;
import VOLT_A.byZincn.s_system.SceneManager;
import org.lwjgl.glfw.GLFW;

public class Maintaining {
    public static void run(){
        while (!GLFW.glfwWindowShouldClose(Window.window)) {

            //dispose with window events
            GLFW.glfwPollEvents();

            //update clock
            Clock.time = GLFW.glfwGetTime();

            //update render
            RenderBaseBehavior.update();
            RenderSchedule.update();
            RenderBaseBehavior.upload();

            //maintain scene
            SceneManager.maintain();

            //update render
            RenderBaseBehavior.update();
            RenderSchedule.update();
            RenderBaseBehavior.upload();
        }
    }
}
