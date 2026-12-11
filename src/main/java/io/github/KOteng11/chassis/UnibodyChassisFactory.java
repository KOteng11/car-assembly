package io.github.KOteng11.chassis;

import java.math.BigDecimal;
import java.math.RoundingMode;

public record UnibodyChassisFactory(double weightKg, double maxLoadKg, BigDecimal cost) implements ChassisFactory{
    private static final double DEFAULT_WEIGHT = 1588;
    private static final double DEFAULT_MAX_LOAD = 5000;
    private static final BigDecimal DEFAULT_COST = new BigDecimal("2400");

    public UnibodyChassisFactory{
        Chassis.validSpecs(weightKg, maxLoadKg, cost);
        cost = cost.setScale(2, RoundingMode.HALF_UP);
    }

    public UnibodyChassisFactory(){
        this(DEFAULT_WEIGHT, DEFAULT_MAX_LOAD, DEFAULT_COST);
    }

    public Chassis createChassis(){
        return new UnibodyChassis(weightKg, maxLoadKg, cost);
    }
}
