package VOLT_A.byZincn.s_system;

import VOLT_A.byZincn.a_system.data_rel.spc_loaders.LoadBgData;
import VOLT_A.byZincn.a_system.data_rel.spc_loaders.LoadButtonData;
import VOLT_A.byZincn.a_system.image_rel.preloads.PreloadBgTexture;
import VOLT_A.byZincn.a_system.image_rel.preloads.PreloadButtonTexture;
import VOLT_A.byZincn.s_system.functional_units.data_storage_obj.SceneRegistry;
import VOLT_A.byZincn.s_system.functional_units.general_func.data_trans.ButtonDataTransmission;
import VOLT_A.byZincn.s_system.functional_units.general_func.inputs.MouseEveListener;
import VOLT_A.byZincn.s_system.functional_units.general_func.operation.ButtonStateManagement;

public class SceneManager {
    public static Scene currentScene;

    //start a scene
    public static void start(String sceneName){
        LoadButtonData.load();
        LoadBgData.load();

        PreloadButtonTexture.preload();
        PreloadBgTexture.preload();

        MouseEveListener.listen();

       switchScene(sceneName);
    }

    //Operate scene switch
    public static void switchScene(String sceneName){
        Scene nextScene = SceneRegistry.getScene(sceneName);

        if (currentScene != null){
            currentScene.shutdown();
        }

        currentScene = nextScene;
        currentScene.init();
        ButtonDataTransmission.transmit(currentScene.getButtons());
    }

    //Maintaining
    public static void maintain(){
        ButtonStateManagement.work();

        if (currentScene != null){
            if (currentScene.generalButtonUpdates()){
                return;
            }
            currentScene.update();
        }
    }

    //Shutdown
    public static void shutDown(){
        if (currentScene != null){
            currentScene.shutdown();
        }

        ButtonStateManagement.stop();
        MouseEveListener.shutdown();
    }
}
