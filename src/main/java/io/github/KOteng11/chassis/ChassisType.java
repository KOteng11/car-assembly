package io.github.KOteng11.chassis;

public enum ChassisType {
    UNIBODY_CHASSIS("Unibody"), BODY_ON_FRAME_CHASSIS("Body-on-frame"), SPACEFRAME_CHASSIS("Spaceframe");

    private final String label;

    ChassisType(String label){
        this.label = label;
    }

    public String getLabel(){
        return label;
    }
}
