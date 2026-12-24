package VOLT_A.byZincn.s_system;

import VOLT_A.byZincn.s_system.base_modules.Button;

import java.util.List;

public interface Scene {
    void init();
    List<Button> getButtons();
    void maintain();
    void shutdown();
}
