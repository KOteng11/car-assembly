package io.github.KOteng11.wheel;

import java.math.BigDecimal;
import java.math.RoundingMode;

public record OffRoadWheelFactory(double sizeInches, BigDecimal cost) implements WheelFactory{
    private static final double DEFAULT_SIZE = 28;
    private static final BigDecimal DEFAULT_COST = new BigDecimal("1520");

    public OffRoadWheelFactory {
        Wheel.validateSpecs(sizeInches, cost);
        cost = cost.setScale(2, RoundingMode.HALF_UP);
    }

    public OffRoadWheelFactory(){
        this(DEFAULT_SIZE, DEFAULT_COST);
    }


    @Override
    public Wheel createWheel() {
        return new OffRoadWheel(sizeInches, cost);
    }
}
