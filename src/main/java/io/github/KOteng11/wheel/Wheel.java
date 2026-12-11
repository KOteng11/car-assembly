package io.github.KOteng11.wheel;

import java.math.BigDecimal;

public sealed interface Wheel permits AlloyWheel, SteelWheel, OffRoadWheel{
    static void validateSpecs(double sizeInches, BigDecimal cost){
        if (sizeInches <= 0){
            throw new IllegalArgumentException("Size must be positive " + sizeInches);
        }

        if (cost == null || cost.signum() <= 0){
            throw new IllegalArgumentException("Cost must be positive " + cost);
        }
    }

    default String describe(){
        return "Wheel Type: " + getName() + ", Tire Type: " + getTireType() + ", Cost: $" + cost() +
                ", Wheel Size: " + getSizeInches() + " in";
    }

    String getName();
    BigDecimal cost();
    WheelType getWheelType();
    double getSizeInches();
    String getTireType();
}
