package VOLT_A.byZincn.s_system;

import VOLT_A.byZincn.s_system.functional_units.data_storage_obj.Button;

import java.util.List;

public interface Scene {
    void init();
    List<Button> getButtons();
    boolean generalButtonUpdates();
    void update();
    void shutdown();
}
