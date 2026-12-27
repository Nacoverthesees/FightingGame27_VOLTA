package VOLT_A.byZincn.s_system.functional_units.data_storage_obj;

import VOLT_A.byZincn.s_system.Scene;
import VOLT_A.byZincn.s_system.spc_scenes.LoginScene;
import VOLT_A.byZincn.s_system.spc_scenes.MainScene;

import java.util.Map;
import java.util.function.Supplier;

public class SceneRegistry {
    public static final Map<String, Supplier<Scene>> registerScene =
            Map.of(
                    "LoginScene", LoginScene::new,
                    "MainScene", MainScene::new
            );

    public static Scene getScene(String sceneName){
        Supplier<Scene> sceneSupplier = registerScene.get(sceneName);

        if (sceneSupplier == null){
            throw new IllegalStateException(
                    "Unknown scene" + sceneName
            );
        }

        return sceneSupplier.get();
    }
}
