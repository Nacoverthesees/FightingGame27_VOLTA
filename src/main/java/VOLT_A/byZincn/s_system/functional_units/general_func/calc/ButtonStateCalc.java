package VOLT_A.byZincn.s_system.functional_units.general_func.calc;

import VOLT_A.byZincn.s_system.functional_units.data_storage_obj.Button;
import VOLT_A.byZincn.s_system.functional_units.general_func.inputs.MouseEveListener;

import java.util.Map;

public class ButtonStateCalc {
    public static void calculate(Map<String, Button> buttonIn){
        // Clear instantaneous trigger state
        for (Button button : buttonIn.values()){
            button.trigger = false;
        }

        //update hover state
        for (Button button : buttonIn.values()) {
            button.hovered = MouseEveListener.hoverState
                    && button.button_id.equals(MouseEveListener.hoveredID);
        }

        //handle mouse press
        if (MouseEveListener.leftButtonPressedEvent){
            Button button = buttonIn.get(MouseEveListener.pressedButtonID);

            if (button != null){
                button.pressed = true;
            }

            MouseEveListener.leftButtonPressedEvent = false;
        }

        // Handle mouse release
        if (MouseEveListener.leftButtonReleasedEvent){
            Button pressedButton = buttonIn.get(MouseEveListener.pressedButtonID);

            if (pressedButton != null){
                pressedButton.pressed = false;
            }

            if (MouseEveListener.pressedButtonID != null
            && MouseEveListener.pressedButtonID.equals(MouseEveListener.releasedButtonID)){
                Button releasedButton = buttonIn.get(MouseEveListener.releasedButtonID);

                releasedButton.trigger = true;
            }
        }

        MouseEveListener.leftButtonReleasedEvent = false;
    }
}
