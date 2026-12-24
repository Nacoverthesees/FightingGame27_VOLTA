package VOLT_A.byZincn.a_system.render_rel;

import VOLT_A.byZincn.m_system.functional_units.Window;
import org.lwjgl.glfw.GLFW;
import org.lwjgl.opengl.GL;
import static org.lwjgl.opengl.GL11.*;

public class RenderBaseBehavior {

    public static void init(){
        //init openGL
        GL.createCapabilities();
        //set clear up color
        glClearColor(.01f, .01f, .01f, .01f);
    }

    public static void update() {
        //clear color buffer and depth buffer
        glClear(GL_COLOR_BUFFER_BIT | GL_DEPTH_BUFFER_BIT);
    }

    public static void upload(){
        //upload things to window
        GLFW.glfwSwapBuffers(Window.window);
    }
}
