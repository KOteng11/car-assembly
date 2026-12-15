package io.github.KOteng11.interior;

public enum SeatMaterial {
    GENUINE_LEATHER("Genuine Leather"),
    ALCANTARA("Alcantara"),
    SYNTHETIC_LEATHER("Synthetic Leather"),
    CLOTH("Cloth"),
    VINYL("Vinyl");

    private final String label;

    SeatMaterial(String label){
        this.label = label;
    }

    public String getLabel(){
        return label;
    }

}
