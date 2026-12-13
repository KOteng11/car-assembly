package io.github.KOteng11.bodystyle;

public enum BodyType {
    SEDAN("Sedan Body Type"), SUV("Suv Body Type"), HATCHBACK("Hatchback Body Type"), TRUCK("Truck Body Type");

    private final String label;

    BodyType(String label){
        this.label = label;
    }

    public String getLabel(){
        return label;
    }
}
