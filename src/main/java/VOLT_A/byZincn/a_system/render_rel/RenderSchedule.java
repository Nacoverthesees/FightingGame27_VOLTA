package VOLT_A.byZincn.a_system.render_rel;

import VOLT_A.byZincn.a_system.render_rel.abs_and_backbone.RenderModule;
import VOLT_A.byZincn.a_system.render_rel.spc_renders.BgRender;
import VOLT_A.byZincn.a_system.render_rel.spc_renders.ButtonRender;

import java.util.List;

public class RenderSchedule {
    private static final List<RenderModule> moduleIn =
            List.of(
                    new BgRender(),
                    new ButtonRender()
            );

    public static void init(){
        for (RenderModule module : moduleIn){
            module.init();
        }
    }

    public static void update(){
        for (RenderModule module : moduleIn){
            module.update();
        }
    }

    public static void cleanup(){
        for (int i = moduleIn.size() - 1; i >= 0; i--){
            moduleIn.get(i).cleanup();
        }
    }
}
