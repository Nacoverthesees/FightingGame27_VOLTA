package VOLT_A.byZincn.s_system.functional_units.data_storage_obj;

public class Button {
    // Identity
    public String button_id;
    // Geometry
    public double relX;
    public double relY;
    public double width;
    public double height;
    // Judge Zone
    public double judgeOffsetX;
    public double judgeOffsetY;
    public double judgeWidth;
    public double judgeHeight;
    // Visual resources
    public String src;
    public String hoverSrc;
    public String pressedSrc;
    public String disabledSrc;
    public String currentSrc;
    // Visibility and interaction
    public boolean visible = true;
    public boolean enabled = true;
    public boolean hovered = false;
    public boolean pressed = false;
    public boolean trigger = false;

    public CalcedJudgeZone calcedJudgeZone;
    public String targetScene;
}
