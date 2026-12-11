package io.github.KOteng11.wheel;

import java.math.BigDecimal;
import java.math.RoundingMode;

public record SteelWheel(double sizeInches, BigDecimal cost) implements Wheel{
    public SteelWheel {
        Wheel.validateSpecs(sizeInches, cost);
        cost = cost.setScale(2, RoundingMode.HALF_UP);
    }

    @Override
    public String getName() {
        return getWheelType().getLabel();
    }

    @Override
    public WheelType getWheelType() {
        return WheelType.STEEL_WHEEL;
    }

    @Override
    public double getSizeInches() {
        return sizeInches;
    }

    @Override
    public String getTireType() {
        return TireType.SUMMER_TIRE.getLabel();
    }
}
