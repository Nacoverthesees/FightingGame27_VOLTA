package VOLT_A.byZincn.a_system.render_rel.spc_renders;

import VOLT_A.byZincn.a_system.image_rel.TextureLoader;
import VOLT_A.byZincn.a_system.render_rel.abs_and_backbone.General4pTextureRender;
import VOLT_A.byZincn.s_system.SceneManager;
import VOLT_A.byZincn.s_system.functional_units.data_storage_obj.Background;

public class BgRender extends General4pTextureRender {

    private static final float[] FULLSCREEN_VERTICES = {
            -1f, -1f, 0f, 1f,
            1f, -1f, 1f, 1f,
            -1f,  1f, 0f, 0f,
            1f,  1f, 1f, 0f
    };

    @Override
    public void update(){
        Background background =
                SceneManager.currentScene.getBackground();

        if (background == null || background.src == null
                || background.src.isBlank()) {
            return;
        }

        TextureLoader.Texture texture =
                TextureLoader.getTexture(background.src);

        beginRender();

        try {
            drawTexture(texture, FULLSCREEN_VERTICES);
        } finally {
            endRender();
        }
    }
}
