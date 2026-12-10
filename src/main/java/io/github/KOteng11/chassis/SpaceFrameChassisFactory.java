package io.github.KOteng11.chassis;

import java.math.BigDecimal;

public record SpaceFrameChassisFactory(double weightKg, double maxLoadKg, BigDecimal cost) implements ChassisFactory{
    public SpaceFrameChassisFactory {
        Chassis.validSpecs(weightKg, maxLoadKg, cost);
    }

    public SpaceFrameChassisFactory(){
        this(2000, 5250, new BigDecimal("3000"));
    }

    public Chassis createChassis(){
        return new SpaceFrameChassis(weightKg, maxLoadKg, cost);
    }
}
