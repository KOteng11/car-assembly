package io.github.KOteng11.wheel;

import java.math.BigDecimal;
import java.math.RoundingMode;

public record AlloyWheelFactory(double sizeInches, BigDecimal cost) implements WheelFactory{
    private static final double DEFAULT_SIZE = 24;
    private static final BigDecimal DEFAULT_COST = new BigDecimal("1200");

    public AlloyWheelFactory{
        Wheel.validateSpecs(sizeInches, cost);
        cost = cost.setScale(2, RoundingMode.HALF_UP);
    }

    public AlloyWheelFactory(){
        this(DEFAULT_SIZE, DEFAULT_COST);
    }


    @Override
    public Wheel createWheel() {
        return new AlloyWheel(sizeInches, cost);
    }
}
