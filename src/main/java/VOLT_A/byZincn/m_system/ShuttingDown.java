package VOLT_A.byZincn.m_system;

import VOLT_A.byZincn.a_system.image_rel.TextureLoader;
import VOLT_A.byZincn.a_system.listerners.ListenWindowTrans;
import VOLT_A.byZincn.a_system.render_rel.RenderSchedule;
import VOLT_A.byZincn.m_system.functional_units.Window;
import VOLT_A.byZincn.s_system.SceneManager;
import org.lwjgl.glfw.GLFW;

public class ShuttingDown {
    public static void stop(){
        RenderSchedule.cleanup();
        SceneManager.shutDown();
        RenderSchedule.cleanup();
        TextureLoader.cleanup();

        ListenWindowTrans.cleanup();
        GLFW.glfwDestroyWindow(Window.window);
        GLFW.glfwTerminate();
    }
}
