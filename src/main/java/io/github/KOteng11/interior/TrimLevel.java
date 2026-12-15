package io.github.KOteng11.interior;

public enum TrimLevel {
    BASIC("Basic Trim"),
    PREMIUM("Premium Trim"),
    SPORTS("Sports Trim");

    private final String label;

    TrimLevel(String label){
        this.label = label;
    }

    public String getLabel(){
        return label;
    }
}
