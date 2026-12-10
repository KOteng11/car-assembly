package io.github.KOteng11.engine;

public enum EngineType {
    PETROL_ENGINE("Petrol Engine"),
    DIESEL_ENGINE("Diesel Engine"),
    ELECTRIC_ENGINE("Electric Engine"),
    HYBRID_ENGINE("Hybrid Engine");

    private final String label;

    EngineType(String label){
        this.label = label;
    }

    public String getLabel(){
        return label;
    }
}
