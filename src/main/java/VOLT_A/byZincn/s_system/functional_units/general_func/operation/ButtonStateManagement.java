package VOLT_A.byZincn.s_system.functional_units.general_func.operation;

import VOLT_A.byZincn.s_system.functional_units.data_storage_obj.Button;
import VOLT_A.byZincn.s_system.functional_units.general_func.calc.ButtonStateCalc;
import VOLT_A.byZincn.s_system.functional_units.general_func.calc.ButtonVisualCalc;

import java.util.Map;

public class ButtonStateManagement {
    public static Map<String, Button> buttons;

    public static void setButtons(Map<String, Button> buttonIn){
        ButtonStateManagement.buttons = buttonIn;
    }

    public static void work(){
        ButtonStateCalc.calculate(buttons);
        ButtonVisualCalc.calculate(ButtonStateManagement.buttons);
    }

    public static void stop(){
        buttons = null;
    }
}
