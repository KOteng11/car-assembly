package io.github.KOteng11.chassis;

import java.math.BigDecimal;

public record UnibodyChassis(double weightKg, double maxLoadKg, BigDecimal cost) implements Chassis{
    public UnibodyChassis{
        Chassis.validSpecs(weightKg, maxLoadKg, cost);
    }

    @Override
    public String getName() {
        return getChassisType().getLabel();
    }

    @Override
    public ChassisType getChassisType() {
        return ChassisType.UNIBODY_CHASSIS;
    }

    @Override
    public boolean isBodyOnFrame() {
        return getChassisType() == ChassisType.BODY_ON_FRAME_CHASSIS;
    }
}
