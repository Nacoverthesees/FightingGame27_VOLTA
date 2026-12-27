package VOLT_A.byZincn.s_system;

import VOLT_A.byZincn.m_system.functional_units.Window;
import VOLT_A.byZincn.s_system.functional_units.data_storage_obj.Button;
import VOLT_A.byZincn.s_system.functional_units.general_func.calc.JudgeZoneCalc;
import VOLT_A.byZincn.s_system.functional_units.general_func.operation.ButtonSelection;

import java.util.List;

public abstract class GeneralSceneOps implements Scene{
    protected List<Button> selectedButton;

    // Subclasses define their own Button selection
    protected abstract String[] getButtonIds();

    public final boolean generalButtonUpdates(){
        for (Button button : selectedButton){
            if (button.trigger && button.targetScene != null){
                SceneManager.switchScene(button.targetScene);
                return true;
            }
        }

        return false;
    }

    @Override
    public final void init(){
        selectedButton = ButtonSelection.select(getButtonIds());

        for (Button button : selectedButton){
            JudgeZoneCalc.calculate(
                    button,
                    Window.width,
                    Window.height
            );
        }
    }

    @Override
    public final List<Button> getButtons(){return selectedButton;}

    @Override
    public abstract void update();

    @Override
    public abstract void shutdown();
}
