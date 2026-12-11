package io.github.KOteng11.chassis;

import java.math.BigDecimal;
import java.math.RoundingMode;

public record SpaceFrameChassisFactory(double weightKg, double maxLoadKg, BigDecimal cost) implements ChassisFactory{
    private static final double DEFAULT_WEIGHT = 2000;
    private static final double DEFAULT_MAX_LOAD = 5250;
    private static final BigDecimal DEFAULT_COST = new BigDecimal("3000");

    public SpaceFrameChassisFactory {
        Chassis.validSpecs(weightKg, maxLoadKg, cost);
        cost = cost.setScale(2, RoundingMode.HALF_UP);
    }

    public SpaceFrameChassisFactory(){
        this(DEFAULT_WEIGHT, DEFAULT_MAX_LOAD, DEFAULT_COST);
    }

    public Chassis createChassis(){
        return new SpaceFrameChassis(weightKg, maxLoadKg, cost);
    }
}
