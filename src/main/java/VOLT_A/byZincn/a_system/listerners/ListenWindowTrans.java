package VOLT_A.byZincn.a_system.listerners;


import VOLT_A.byZincn.m_system.functional_units.Window;
import VOLT_A.byZincn.s_system.SceneManager;
import VOLT_A.byZincn.s_system.functional_units.data_storage_obj.Button;


import VOLT_A.byZincn.s_system.functional_units.general_func.calc.JudgeZoneCalc;
import org.lwjgl.glfw.GLFW;
import org.lwjgl.glfw.GLFWFramebufferSizeCallback;
import org.lwjgl.glfw.GLFWWindowSizeCallback;
import org.lwjgl.opengl.GL11;

import java.util.List;

public class ListenWindowTrans {

    private static GLFWWindowSizeCallback windowSizeCallback;
    private static GLFWFramebufferSizeCallback framebufferSizeCallback;

    //register window transform callback
    public static void registerCallback(){
        //logical window size callback
        windowSizeCallback = GLFWWindowSizeCallback.create(
                (window, width, height) ->{
                    Window.width = width;
                    Window.height = height;

                    onWindowTrans();
                }
        );
        GLFW.glfwSetWindowSizeCallback(
                Window.window,
                windowSizeCallback
        );

        //framebuffer size callback
        framebufferSizeCallback = GLFWFramebufferSizeCallback.create(
                (window, width, height) -> {
                    GL11.glViewport(0, 0, width, height);
                }
        );
        GLFW.glfwSetFramebufferSizeCallback(
                Window.window,
                framebufferSizeCallback
        );

        // Initialize viewport with actual framebuffer size
        int[] framebufferWidth = new int[1];
        int[] framebufferHeight = new int[1];

        GLFW.glfwGetFramebufferSize(
                Window.window,
                framebufferWidth,
                framebufferHeight
        );

        GL11.glViewport(
                0,
                0,
                framebufferWidth[0],
                framebufferHeight[0]
        );
    }

    //callback behavior
    public static void onWindowTrans(){
        if (SceneManager.currentScene == null){
            return;
        }

       List<Button> buttonIn =
               SceneManager.currentScene.getButtons();
        if (buttonIn == null || buttonIn.isEmpty()){
            return;
        }

        for (Button button : buttonIn){
            JudgeZoneCalc.calculate(
                    button,
                    Window.width,
                    Window.height
            );
        }
    }

    //clean up
    public static void cleanup(){
        if (windowSizeCallback != null){
            GLFW.glfwSetWindowSizeCallback(
                    Window.window,
                    (GLFWWindowSizeCallback) null
            );

            windowSizeCallback.free();
            windowSizeCallback = null;
        }

        if (framebufferSizeCallback != null){
            GLFW.glfwSetFramebufferSizeCallback(
                    Window.window,
                    (GLFWFramebufferSizeCallback) null
            );
            framebufferSizeCallback.free();
            framebufferSizeCallback = null;
        }
    }
}
