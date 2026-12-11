package io.github.KOteng11.wheel;

public enum TireType {
    SUMMER_TIRE("Summer"), WINTER_TIRE("Winter"), ALL_SEASON_TIRE("All Season");

    private final String label;

    TireType(String label){
        this.label = label;
    }

    public String getLabel(){
        return label;
    }
}
