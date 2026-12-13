package io.github.KOteng11.bodystyle;

import java.math.BigDecimal;

public sealed interface BodyStyle permits SuvBodyStyle, HatchbackBodyStyle, TruckBodyStyle, SedanBodyStyle {
    static void validateSpecs(int seats, int doors, BigDecimal cost){
        if (seats < 1){
            throw new IllegalArgumentException("Number of seats must be at least 1 " + seats);
        }

        if (doors < 2){
            throw new IllegalArgumentException("Number of doors must be at least 2 " + doors);
        }

        if (cost == null || cost.signum() < 0){
            throw new IllegalArgumentException("Cost must be positive " + cost);
        }
    }

    default String describe(){
        return "Body Style: " + getName() + ", Seats: " + seats()  + ", Doors: " + doors() +
                ", Cost: $" + cost() + ", isTruck: " + isTruck();
    }

    String getName();
    BigDecimal cost();
    BodyType getBodyType();
    int seats();
    int doors();
    boolean isTruck();
}
