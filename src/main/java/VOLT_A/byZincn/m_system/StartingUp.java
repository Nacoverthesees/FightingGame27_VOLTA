package VOLT_A.byZincn.m_system;

import VOLT_A.byZincn.a_system.listerners.ListenWindowTrans;
import VOLT_A.byZincn.a_system.render_rel.RenderBaseBehavior;
import VOLT_A.byZincn.a_system.render_rel.RenderSchedule;
import VOLT_A.byZincn.m_system.functional_units.Window;
import VOLT_A.byZincn.s_system.SceneManager;
import VOLT_A.byZincn.s_system.spc_scenes.LoginScene;
import org.lwjgl.glfw.GLFW;

public class StartingUp {
    public static void start(){
        //initialize GLFW
        if(!GLFW.glfwInit()){
            throw new IllegalStateException("Unable to initialize GLFW");
        }

        //create window
        Window.create();

        //register window resize callback
        ListenWindowTrans.registerCallback();

        //bind openGL context with current thread
        GLFW.glfwMakeContextCurrent(Window.window);

        //activate VSync
        GLFW.glfwSwapInterval(1);

        //init render
        RenderBaseBehavior.init();
        RenderSchedule.init();

        //load first scene
        SceneManager.start("LoginScene");
    }
}
