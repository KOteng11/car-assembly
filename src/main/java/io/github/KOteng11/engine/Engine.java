package io.github.KOteng11.engine;

import java.math.BigDecimal;

public sealed interface Engine permits ElectricEngine, DieselEngine, HybridEngine, PetrolEngine{
    public static void validateSpecs(int horsePower, BigDecimal cost){
        if (horsePower <= 0 || horsePower > 2000){
            throw new IllegalArgumentException("Horsepower must be positive.");
        }
        if (cost.signum() <= 0){
            throw new IllegalArgumentException("Cost must be positive");
        }
    }

    default String describe() {
        return "Engine Name: " + getName() + ", Horsepower: " + horsePower() + " hp"  + ", Cost: $" + cost() + ", isElectric: " +
                isElectric();
    }

    String getName();
    EngineType getEngineType();
    boolean isElectric();
    int horsePower();
    BigDecimal cost();
}
