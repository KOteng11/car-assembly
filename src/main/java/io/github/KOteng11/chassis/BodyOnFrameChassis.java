package io.github.KOteng11.chassis;

import java.math.BigDecimal;

public record BodyOnFrameChassis(double weightKg, double maxLoadKg, BigDecimal cost) implements Chassis{
    public BodyOnFrameChassis {
        Chassis.validSpecs(weightKg, maxLoadKg, cost);
    }

    @Override
    public String getName() {
        return getChassisType().getLabel();
    }

    @Override
    public ChassisType getChassisType() {
        return ChassisType.BODY_ON_FRAME_CHASSIS;
    }

    @Override
    public boolean isBodyOnFrame() {
        return getChassisType() == ChassisType.BODY_ON_FRAME_CHASSIS;
    }
}
