package VOLT_A.byZincn.s_system;

import VOLT_A.byZincn.a_system.data_rel.spc_loaders.LoadBgData;
import VOLT_A.byZincn.m_system.functional_units.Window;
import VOLT_A.byZincn.s_system.functional_units.data_storage_obj.Background;
import VOLT_A.byZincn.s_system.functional_units.data_storage_obj.Button;
import VOLT_A.byZincn.s_system.functional_units.general_func.calc.JudgeZoneCalc;
import VOLT_A.byZincn.s_system.functional_units.general_func.operation.ButtonSelection;

import java.util.List;

public abstract class GeneralSceneOps implements Scene{
    protected List<Button> selectedButton;
    protected Background background;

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

    public Background getBackground(){
        String sceneName = this.getClass().getSimpleName();

        for (Background bg : LoadBgData.getBackgrounds()){
            if (bg.scene.equals(sceneName)){
                return bg;
            }
        }

        throw new IllegalStateException(
                "Background not found for scene: " + sceneName
        );
    }

    @Override
    public final void init(){
        selectedButton = ButtonSelection.select(getButtonIds());
        background = getBackground();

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
