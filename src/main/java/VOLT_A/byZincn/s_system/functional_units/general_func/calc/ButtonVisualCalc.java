package VOLT_A.byZincn.s_system.functional_units.general_func.calc;

import VOLT_A.byZincn.s_system.functional_units.data_storage_obj.Button;

import java.util.Map;

public class ButtonVisualCalc {
    public static void calculate(Map<String, Button> buttonIn){
        for (Button button : buttonIn.values()){

            if (!button.visible){
                continue;
            }

            if (!button.enabled){
                button.currentSrc = button.disabledSrc;
            } else if (button.pressed) {
                button.currentSrc = button.pressedSrc;
            } else if (button.hovered) {
                button.currentSrc = button.hoverSrc;
            } else {
                button.currentSrc = button.src;
            }
        }
    }
}
