package io.github.KOteng11.chassis;

import java.math.BigDecimal;
import java.math.RoundingMode;

public record SpaceFrameChassis(double weightKg, double maxLoadKg, BigDecimal cost) implements Chassis{
    public SpaceFrameChassis {
        Chassis.validSpecs(weightKg, maxLoadKg, cost);
        cost = cost.setScale(2, RoundingMode.HALF_UP);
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
