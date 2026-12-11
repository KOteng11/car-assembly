package io.github.KOteng11.chassis;

import java.math.BigDecimal;

public sealed interface Chassis permits UnibodyChassis, SpaceFrameChassis, BodyOnFrameChassis {
    static void validSpecs(double weightKg, double maxLoadKg, BigDecimal cost){
        if (weightKg <= 0){
            throw new IllegalArgumentException("Weight must be positive " + weightKg);
        }

        if (maxLoadKg <= 0){
            throw new IllegalArgumentException("Maximum Load must be positive " + maxLoadKg);
        }

        if (cost == null || cost.signum() <= 0){
            throw new IllegalArgumentException("Cost must be positive " + cost);
        }
    }

    default String describe(){
        return "Chassis Type: " + getName() + ", Weight: " + weightKg() + " kg"  + ", Maximum Load: " + maxLoadKg() +
                " kg" + ", Cost: $" + cost() + ", isBody-on-Frame: " + isBodyOnFrame();
    }

    String getName();
    ChassisType getChassisType();
    double weightKg();
    double maxLoadKg();
    BigDecimal cost();
    boolean isBodyOnFrame();
}
