package VOLT_A.byZincn.a_system.image_rel.preloads;

import VOLT_A.byZincn.a_system.data_rel.spc_loaders.LoadButtonData;
import VOLT_A.byZincn.a_system.image_rel.TextureLoader;
import VOLT_A.byZincn.s_system.functional_units.data_storage_obj.Button;

public class PreloadButtonTexture {
    public static void preload(){
        for (Button button : LoadButtonData.getButtons()){
            //load texture
            loadIfPresent(button.src);
            loadIfPresent(button.hoverSrc);
            loadIfPresent(button.pressedSrc);
            loadIfPresent(button.disabledSrc);
        }
    }

    private static void loadIfPresent(String path){
        if (path != null && !path.isBlank()){
            TextureLoader.loadTexture(path);
        }
    }
}
