package VOLT_A.byZincn.a_system.listerners;

import VOLT_A.byZincn.m_system.functional_units.Window;
import VOLT_A.byZincn.s_system.SceneManager;
import VOLT_A.byZincn.s_system.functional_units.data_storage_obj.Button;
import VOLT_A.byZincn.s_system.functional_units.general_func.calc.JudgeZoneCalc;
import org.lwjgl.glfw.GLFW;
import org.lwjgl.glfw.GLFWWindowSizeCallbackI;

import java.util.List;

public class ListenWindowTrans {

    //define callback
    private static final GLFWWindowSizeCallbackI WINDOW_SIZE_CALLBACK =
            (window, width, height) ->{
                Window.width = width;
                Window.height = height;

                onWindowTrans();
            };

    //register callback
    public static void registerCallback(){
        GLFW.glfwSetWindowSizeCallback(
                Window.window,
                WINDOW_SIZE_CALLBACK
        );
    }

    //callback behavior
    public static void onWindowTrans(){
        if (SceneManager.currentScene == null){
            return;
        }

        List<Button> buttonIn = SceneManager.currentScene.getButtons();
        if (buttonIn == null){
            return;
        }

        for (Button buttonOut : buttonIn){
            JudgeZoneCalc.calculate(
                    buttonOut,
                    Window.width,
                    Window.height
            );
        }
    }
}
