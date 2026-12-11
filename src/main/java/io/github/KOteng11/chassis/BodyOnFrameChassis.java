package io.github.KOteng11.chassis;

import java.math.BigDecimal;
import java.math.RoundingMode;

public record BodyOnFrameChassis(double weightKg, double maxLoadKg, BigDecimal cost) implements Chassis{
    public BodyOnFrameChassis {
        Chassis.validSpecs(weightKg, maxLoadKg, cost);
        cost = cost.setScale(2, RoundingMode.HALF_UP);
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
