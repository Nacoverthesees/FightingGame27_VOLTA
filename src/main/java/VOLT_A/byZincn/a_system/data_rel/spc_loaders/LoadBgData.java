package VOLT_A.byZincn.a_system.data_rel.spc_loaders;

import VOLT_A.byZincn.a_system.data_rel.LoadGeneralData;
import VOLT_A.byZincn.s_system.functional_units.data_storage_obj.Background;
import com.google.gson.reflect.TypeToken;

import java.lang.reflect.Type;
import java.util.List;

public class LoadBgData {

    private static String BACKGROUND_PATH =
            "/constants/Backgrounds.json";
    private static List<Background> backgrounds;

    public static void load() {
        Type type = new TypeToken<List<Background>>() {
        }.getType();
        backgrounds = LoadGeneralData.load(BACKGROUND_PATH, type);

        if (backgrounds == null) {
            throw new IllegalStateException(
                    "Invalid background data: " + BACKGROUND_PATH
            );
        }
    }

    public static List<Background> getBackgrounds() {
        if (backgrounds == null) {
            throw new IllegalStateException(
                    "LoadBgData has not been initialized."
            );
        }
        return backgrounds;
    }
}
