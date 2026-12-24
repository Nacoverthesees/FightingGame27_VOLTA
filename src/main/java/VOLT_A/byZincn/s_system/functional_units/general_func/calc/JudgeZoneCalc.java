package VOLT_A.byZincn.s_system.functional_units.general_func.calc;

import VOLT_A.byZincn.s_system.functional_units.data_storage_obj.Button;
import VOLT_A.byZincn.s_system.functional_units.data_storage_obj.CalcedJudgeZone;

public class JudgeZoneCalc {
    public static void calculate(
            Button buttonIn,
            double windowWidth,
            double windowHeight
    ){
        if (buttonIn == null) {
            throw new IllegalArgumentException(
                    "Button cannot be null."
            );
        }

        if (buttonIn.calcedJudgeZone == null){
            buttonIn.calcedJudgeZone = new CalcedJudgeZone();
        }

        buttonIn.calcedJudgeZone.CalcedOffsetX =
                (buttonIn.relX + buttonIn.judgeOffsetX) * windowWidth;
        buttonIn.calcedJudgeZone.CalcedOffsetY =
                (buttonIn.relY + buttonIn.judgeOffsetY) * windowHeight;
        buttonIn.calcedJudgeZone.CalcedWidth =
                buttonIn.judgeWidth * windowWidth;
        buttonIn.calcedJudgeZone.CalcedHeight =
                buttonIn.judgeHeight * windowHeight;
    }
}
