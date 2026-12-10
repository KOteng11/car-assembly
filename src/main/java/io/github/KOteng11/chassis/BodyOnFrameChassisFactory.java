package io.github.KOteng11.chassis;

import java.math.BigDecimal;

public record BodyOnFrameChassisFactory(double weightKg, double maxLoadKg, BigDecimal cost) implements ChassisFactory{
    public BodyOnFrameChassisFactory {
        Chassis.validSpecs(weightKg, maxLoadKg, cost);
    }

    public BodyOnFrameChassisFactory(){
        this(3000, 8500, new BigDecimal("3800"));
    }

    public Chassis createChassis(){
        return new BodyOnFrameChassis(weightKg, maxLoadKg, cost);
    }
}
