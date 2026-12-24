package VOLT_A.byZincn.s_system.functional_units.general_func.operation;

import VOLT_A.byZincn.a_system.data_rel.spc_loaders.ButtonDataLoad;
import VOLT_A.byZincn.s_system.functional_units.data_storage_obj.Button;

import java.util.ArrayList;
import java.util.List;

public class ButtonSelection {
    public static List<Button> select(String... buttonIds) {

        //create result list
        List<Button> selectedButtons = new ArrayList<>();
        //get full button data
        List<Button> allButtons = ButtonDataLoad.getButtons();

        //read target ID one by one
        for (String buttonId : buttonIds) {
            boolean found = false;

            //check full button data
            for (Button button : allButtons) {
                //if ID matches
                if (button.button_id.equals(buttonId)) {
                    selectedButtons.add(button);
                    found = true;
                    break;
                }
            }
            //not found exception
            if (!found) {
                throw new IllegalArgumentException(
                        "Button ID not found: " + buttonId
                );
            }
        }

        return selectedButtons;
    }
}
