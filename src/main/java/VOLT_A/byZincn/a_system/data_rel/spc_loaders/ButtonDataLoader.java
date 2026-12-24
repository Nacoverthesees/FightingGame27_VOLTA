package VOLT_A.byZincn.a_system.data_rel.spc_loaders;

import VOLT_A.byZincn.a_system.data_rel.GeneralDataLoader;
import VOLT_A.byZincn.s_system.functional_units.data_storage_obj.Button;
import com.google.gson.reflect.TypeToken;

import java.lang.reflect.Type;
import java.util.List;

public class ButtonDataLoader {

    private static String BUTTON_PATH =
            "/constants/Buttons.json";
    private static List<Button> buttons;

    public static void load(){
        Type type = new TypeToken<List<Button>>() {}.getType();

        buttons = GeneralDataLoader.load(BUTTON_PATH, type);

        if (buttons == null){
            throw new IllegalStateException(
                    "Invalid button data" + BUTTON_PATH
            );
        }
    }

    // Access loaded button configuration
    public static List<Button> getButtons() {
        if (buttons == null) {
            throw new IllegalStateException(
                    "ButtonDataLoader has not been initialized."
            );
        }
        return buttons;
    }
}
