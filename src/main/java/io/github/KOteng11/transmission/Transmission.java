package io.github.KOteng11.transmission;

import java.math.BigDecimal;

public sealed interface Transmission permits ManualTransmission, AutomaticTransmission, CvtTransmission{
    static void validateSpecs(int gear, BigDecimal cost){
        if (gear <= 0){
            throw new IllegalArgumentException("Gears must be positive " + gear);
        }

        if (cost == null || cost.signum() <= 0){
            throw new IllegalArgumentException("Cost must be positive " + cost);
        }
    }

    default String describe(){
        return "Transmission Type: " + getName() + ", Number of gears: " + gear() + ", Cost: $" + cost() +
                ", isAutomatic: " + isAutomatic();
    }

    String getName();
    BigDecimal cost();
    int gear();
    TransmissionType getTransmissionType();
    boolean isAutomatic();
}
