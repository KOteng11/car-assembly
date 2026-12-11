package io.github.KOteng11.wheel;

import java.math.BigDecimal;
import java.math.RoundingMode;

public record OffRoadWheel(double sizeInches, BigDecimal cost) implements Wheel{
    public OffRoadWheel {
        Wheel.validateSpecs(sizeInches, cost);
        cost = cost.setScale(2, RoundingMode.HALF_UP);
    }

    @Override
    public String getName() {
        return getWheelType().getLabel();
    }

    @Override
    public WheelType getWheelType() {
        return WheelType.OFF_ROAD;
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
