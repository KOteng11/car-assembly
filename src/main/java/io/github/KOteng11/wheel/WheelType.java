package io.github.KOteng11.wheel;

public enum WheelType {
    ALLOY_WHEEL("Alloy"), STEEL_WHEEL("Steel wheel"), OFF_ROAD("Off-road");

    private final String label;

    WheelType(String label){
        this.label = label;
    }

    public String getLabel(){
        return label;
    }
}
