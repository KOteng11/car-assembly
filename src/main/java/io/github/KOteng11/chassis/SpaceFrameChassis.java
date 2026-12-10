package io.github.KOteng11.chassis;

import java.math.BigDecimal;

public record SpaceFrameChassis(double weightKg, double maxLoadKg, BigDecimal cost) implements Chassis{
    public SpaceFrameChassis {
        Chassis.validSpecs(weightKg, maxLoadKg, cost);
    }

    @Override
    public String getName() {
        return getChassisType().getLabel();
    }

    @Override
    public ChassisType getChassisType() {
        return ChassisType.SPACEFRAME_CHASSIS;
    }

    @Override
    public boolean isBodyOnFrame() {
        return getChassisType() == ChassisType.BODY_ON_FRAME_CHASSIS;
    }
}
