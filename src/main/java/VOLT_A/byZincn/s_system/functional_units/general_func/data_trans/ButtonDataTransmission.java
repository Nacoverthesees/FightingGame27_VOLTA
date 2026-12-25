package VOLT_A.byZincn.s_system.functional_units.general_func.data_trans;

import VOLT_A.byZincn.s_system.functional_units.data_storage_obj.Button;
import VOLT_A.byZincn.s_system.functional_units.general_func.inputs.MouseEveListener;
import VOLT_A.byZincn.s_system.functional_units.general_func.operation.ButtonStateManagement;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ButtonDataTransmission {
    public static void transmit(List<Button> buttonIn){
        if (buttonIn == null){
            throw new IllegalStateException(
                    "Button list cannot be null"
            );
        }

        Map<String, Button> buttonMap = new HashMap<>();

        for (Button button : buttonIn){
            if (button == null || button.button_id == null || button.button_id.isBlank()){
                throw new IllegalStateException(
                        "Button or button ID cannot be null or blank."
                );
            }
            if (buttonMap.put(button.button_id, button) != null){
                throw new IllegalStateException(
                        "Duplicate button ID: " + button.button_id
                );
            }
        }

        MouseEveListener.setButtons(buttonIn);
        ButtonStateManagement.setButtons(buttonMap);
    }
}
