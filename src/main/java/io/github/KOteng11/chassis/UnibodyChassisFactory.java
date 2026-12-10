package io.github.KOteng11.chassis;

import java.math.BigDecimal;

public record UnibodyChassisFactory(double weightKg, double maxLoadKg, BigDecimal cost) implements ChassisFactory{
    public UnibodyChassisFactory{
        Chassis.validSpecs(weightKg, maxLoadKg, cost);
    }

    public UnibodyChassisFactory(){
        this(1588, 5000, new BigDecimal("2400"));
    }

    public Chassis createChassis(){
        return new UnibodyChassis(weightKg, maxLoadKg, cost);
    }
}
