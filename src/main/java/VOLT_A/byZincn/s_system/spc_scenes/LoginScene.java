package VOLT_A.byZincn.s_system.spc_scenes;

import VOLT_A.byZincn.m_system.functional_units.Window;
import VOLT_A.byZincn.s_system.Scene;
import VOLT_A.byZincn.s_system.base_modules.Button;
import VOLT_A.byZincn.s_system.general_func.calc.ButtonSelection;
import VOLT_A.byZincn.s_system.general_func.calc.JudgeZoneCalc;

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
                    SelectedButton,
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
    public void maintain(){
    }

    @Override
    public void shutdown(){
    }
}
