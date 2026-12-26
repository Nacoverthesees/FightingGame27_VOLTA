package VOLT_A.byZincn.a_system.render_rel.spc_renders;

import VOLT_A.byZincn.a_system.image_rel.TextureLoader;
import VOLT_A.byZincn.a_system.render_rel.abs_and_backbone.Abstract4pTextureRender;
import VOLT_A.byZincn.s_system.functional_units.data_storage_obj.Button;
import VOLT_A.byZincn.s_system.functional_units.general_func.operation.ButtonStateManagement;

import java.util.Map;

public class ButtonRender extends Abstract4pTextureRender {

    @Override
    public void update() {

        Map<String, Button> buttons =
                ButtonStateManagement.buttons;

        if (buttons == null || buttons.isEmpty()) {
            return;
        }

        beginRender();

        try {
            for (Button button : buttons.values()) {

                if (!button.visible || button.currentSrc == null
                        || button.currentSrc.isBlank()) {
                    continue;
                }

                // Obtain preloaded texture
                TextureLoader.Texture texture =
                        TextureLoader.getTexture(
                                button.currentSrc
                        );

                // Draw
                drawTexture(
                        texture,
                        calculateVertices(button)
                );
            }
        } finally {
            endRender();
        }
    }

    // Calculate vertex positions
    private float[] calculateVertices(Button button) {

        float centerX =
                (float) (button.relX * 2.0 - 1.0);

        float centerY =
                (float) (1.0 - button.relY * 2.0);

        float halfWidth = (float) button.width;
        float halfHeight = (float) button.height;

        float left = centerX - halfWidth;
        float right = centerX + halfWidth;

        float top = centerY + halfHeight;
        float bottom = centerY - halfHeight;

        return new float[] {
                left,  bottom, 0f, 1f,
                right, bottom, 1f, 1f,
                left,  top,    0f, 0f,
                right, top,    1f, 0f
        };
    }
}