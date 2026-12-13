package io.github.KOteng11.interior;

public enum InteriorType {
    BASIC("Basic Interior"), PREMIUM("Premium Interior"), SPORTS("Sports Interior");

    private final String label;

    InteriorType(String label){
        this.label = label;
    }

    public String getLabel(){
        return label;
    }
}
