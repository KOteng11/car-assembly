package io.github.KOteng11.engine;

import java.math.BigDecimal;
import java.math.RoundingMode;

public record ElectricEngineFactory(int horsePower, BigDecimal cost) implements EngineFactory{
    private static final int DEFAULT_HORSE_POWER = 410;
    private static final BigDecimal DEFAULT_COST = new BigDecimal("2900.00");

    public ElectricEngineFactory{
        Engine.validateSpecs(horsePower, cost);
        cost = cost.setScale(2, RoundingMode.HALF_UP);
    }

    public ElectricEngineFactory(){
        this(DEFAULT_HORSE_POWER, DEFAULT_COST);
    }

    @Override
    public Engine createEngine(){
        return new ElectricEngine(horsePower, cost);
    }
}
