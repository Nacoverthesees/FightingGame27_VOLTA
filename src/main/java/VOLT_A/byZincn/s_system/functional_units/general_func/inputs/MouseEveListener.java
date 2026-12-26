package VOLT_A.byZincn.s_system.functional_units.general_func.inputs;

import VOLT_A.byZincn.m_system.functional_units.Window;
import VOLT_A.byZincn.s_system.functional_units.data_storage_obj.Button;
import VOLT_A.byZincn.s_system.functional_units.data_storage_obj.CalcedJudgeZone;
import org.lwjgl.glfw.GLFW;
import org.lwjgl.glfw.GLFWCursorPosCallback;
import org.lwjgl.glfw.GLFWMouseButtonCallback;

import java.util.List;

public class MouseEveListener {
    // current scene buttons
    private static List<Button> buttons;
    // callback references
    private static GLFWCursorPosCallback cursorPosCallback;
    private static GLFWMouseButtonCallback mouseButtonCallback;
    //event record
    public static boolean leftButtonPressedEvent;
    public static boolean leftButtonReleasedEvent;
    public static boolean hoveredEvent;
    // mouse position
    public static double cursorX;
    public static double cursorY;
    // button IDs
    public static String hoveredID;
    public static String pressedButtonID;
    public static String releasedButtonID;
    // mouse button state
    public static boolean leftButtonDown = false;
    public static boolean leftButtonUp = true;

    //accept data for button list
    public static void setButtons(List<Button> buttonIn) {
        MouseEveListener.buttons = buttonIn;
    }

    public static void listen() {
        //listen to mouse movement
        cursorPosCallback = GLFWCursorPosCallback.create(
                (window, xpos, ypos) -> {
                    cursorX = xpos;
                    cursorY = ypos;

                    updateHoveredID();
                }
        );
        //actual movement call back
        GLFW.glfwSetCursorPosCallback(
                Window.window,
                cursorPosCallback
        );

        // listen to mouse button events
        mouseButtonCallback = GLFWMouseButtonCallback.create(
                (window, button, action, mods) -> {

                    if (button != GLFW.GLFW_MOUSE_BUTTON_LEFT) {
                        return;
                    }
                    if (action == GLFW.GLFW_PRESS) {
                        updateHoveredID();
                        leftButtonDown = true;
                        leftButtonUp = false;
                        pressedButtonID = hoveredID;
                        leftButtonPressedEvent = true;
                    }
                    if (action == GLFW.GLFW_RELEASE) {
                        updateHoveredID();
                        leftButtonDown = false;
                        leftButtonUp = true;
                        releasedButtonID = hoveredID;
                        leftButtonReleasedEvent = true;
                    }
                }
        );
        //actual button call back
        GLFW.glfwSetMouseButtonCallback(
                Window.window,
                mouseButtonCallback
        );
    }

    //operate hover state
    public static void updateHoveredID(){
        hoveredID = null;
        hoveredEvent = false;

        // traverse button list
        for (Button button : buttons) {
            // button usability
            if (!button.visible || !button.enabled) {
                continue;
            }
            // get judge zone info
            CalcedJudgeZone zone = button.calcedJudgeZone;
            // check whether mouse is inside judge zone
            boolean inside =
                    cursorX >= zone.CalcedOffsetX &&
                            cursorX <= zone.CalcedOffsetX + zone.CalcedWidth &&
                            cursorY >= zone.CalcedOffsetY &&
                            cursorY <= zone.CalcedOffsetY + zone.CalcedHeight;
            if (inside) {
                hoveredID = button.button_id;
                hoveredEvent = true;
                break;
            }
        }
    }

    public static void shutdown(){
        GLFW.glfwSetCursorPosCallback(Window.window, null);
        GLFW.glfwSetMouseButtonCallback(Window.window, null);

        cursorPosCallback.free();
        mouseButtonCallback.free();

        leftButtonDown = false;
        leftButtonUp = true;
        pressedButtonID = null;
        releasedButtonID = null;
        leftButtonPressedEvent = false;
        leftButtonReleasedEvent = false;
        hoveredEvent = false;
        hoveredID = null;
    }
}
