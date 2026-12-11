package io.github.KOteng11.chassis;

import java.math.BigDecimal;
import java.math.RoundingMode;

public record BodyOnFrameChassisFactory(double weightKg, double maxLoadKg, BigDecimal cost) implements ChassisFactory{
    private static final double DEFAULT_WEIGHT = 3000;
    private static final double DEFAULT_MAX_LOAD = 8500;
    private static final BigDecimal DEFAULT_COST = new BigDecimal("3800");

    public BodyOnFrameChassisFactory {
        Chassis.validSpecs(weightKg, maxLoadKg, cost);
        cost = cost.setScale(2, RoundingMode.HALF_UP);
    }

    public BodyOnFrameChassisFactory(){
        this(DEFAULT_WEIGHT, DEFAULT_MAX_LOAD, DEFAULT_COST);
    }

    public Chassis createChassis(){
        return new BodyOnFrameChassis(weightKg, maxLoadKg, cost);
    }
}
