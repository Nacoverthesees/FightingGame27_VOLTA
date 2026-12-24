package VOLT_A.byZincn.s_system.functional_units.general_func.inputs;

import VOLT_A.byZincn.s_system.functional_units.data_storage_obj.Button;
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
}
