package VOLT_A.byZincn.s_system;

import VOLT_A.byZincn.s_system.functional_units.data_storage_obj.Background;
import VOLT_A.byZincn.s_system.functional_units.data_storage_obj.Button;

import java.util.List;

public interface Scene {
    void init();
    List<Button> getButtons();
    Background getBackground();
    boolean generalButtonUpdates();
    void update();
    void shutdown();
}
