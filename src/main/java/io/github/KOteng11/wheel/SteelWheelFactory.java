package io.github.KOteng11.wheel;

import java.math.BigDecimal;
import java.math.RoundingMode;

public record SteelWheelFactory(double sizeInches, BigDecimal cost) implements WheelFactory{
    private static final double DEFAULT_SIZE = 22;
    private static final BigDecimal DEFAULT_COST = new BigDecimal("1190");

    public SteelWheelFactory {
        Wheel.validateSpecs(sizeInches, cost);
        cost = cost.setScale(2, RoundingMode.HALF_UP);
    }

    public SteelWheelFactory(){
        this(DEFAULT_SIZE, DEFAULT_COST);
    }


    @Override
    public Wheel createWheel() {
        return new SteelWheel(sizeInches, cost);
    }
}
