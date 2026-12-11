package io.github.KOteng11.wheel;

import java.math.BigDecimal;
import java.math.RoundingMode;

public record AlloyWheel(double sizeInches, BigDecimal cost) implements Wheel{
    public AlloyWheel{
        Wheel.validateSpecs(sizeInches, cost);
        cost = cost.setScale(2, RoundingMode.HALF_UP);
    }

    @Override
    public String getName() {
        return getWheelType().getLabel();
    }

    @Override
    public WheelType getWheelType() {
        return WheelType.ALLOY_WHEEL;
    }

    @Override
    public double getSizeInches() {
        return sizeInches;
    }

    @Override
    public String getTireType() {
        return TireType.ALL_SEASON_TIRE.getLabel();
    }
}
