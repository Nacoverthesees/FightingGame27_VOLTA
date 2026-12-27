package VOLT_A.byZincn.s_system.spc_scenes;

import VOLT_A.byZincn.m_system.functional_units.Window;
import VOLT_A.byZincn.s_system.Scene;
import VOLT_A.byZincn.s_system.SceneManager;
import VOLT_A.byZincn.s_system.functional_units.data_storage_obj.Button;
import VOLT_A.byZincn.s_system.functional_units.general_func.operation.ButtonSelection;
import VOLT_A.byZincn.s_system.functional_units.general_func.calc.JudgeZoneCalc;

import java.util.List;

public class LoginScene implements Scene{

    private List<Button> SelectedButton;

    @Override
    public void init(){
        SelectedButton = ButtonSelection.select(
                "start_game"
        );

        for (Button button : SelectedButton){
            JudgeZoneCalc.calculate(
                    button,
                    Window.width,
                    Window.height
            );
        }
    }

    @Override
    public List<Button> getButtons(){
        return SelectedButton;
    }

    @Override
    public void update(){
    }

    @Override
    public void shutdown(){
    }
}
