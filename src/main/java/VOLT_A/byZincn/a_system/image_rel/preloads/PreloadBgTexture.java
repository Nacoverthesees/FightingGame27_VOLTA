package VOLT_A.byZincn.a_system.image_rel.preloads;

import VOLT_A.byZincn.a_system.data_rel.spc_loaders.LoadBgData;
import VOLT_A.byZincn.a_system.image_rel.TextureLoader;
import VOLT_A.byZincn.s_system.functional_units.data_storage_obj.Background;

public class PreloadBgTexture {
    public static void preload(){
        for (Background bg : LoadBgData.getBackgrounds()){
            loadIfPresent(bg.src);
        }
    }

    private static void loadIfPresent(String path){
        if (path != null && !path.isBlank()){
            TextureLoader.loadTexture(path);
        }
    }
}
