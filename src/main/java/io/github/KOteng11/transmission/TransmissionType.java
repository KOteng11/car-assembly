package io.github.KOteng11.transmission;

public enum TransmissionType {
    MANUAL_TRANSMISSION("Manual transmission"),
    AUTOMATIC_TRANSMISSION("Automatic transmission"),
    CVT_TRANSMISSION("Cvt transmission");

    private final String label;

    TransmissionType(String label){
        this.label = label;
    }

    public String getLabel(){
        return label;
    }

}
