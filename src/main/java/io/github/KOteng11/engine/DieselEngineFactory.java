package io.github.KOteng11.engine;

import java.math.BigDecimal;
import java.math.RoundingMode;

public record DieselEngineFactory(int horsePower, BigDecimal cost) implements EngineFactory{
    private static final int DEFAULT_HORSE_POWER = 200;
    private static final BigDecimal DEFAULT_COST = new BigDecimal("3000.00");

    public DieselEngineFactory{
        Engine.validateSpecs(horsePower, cost);
        cost = cost.setScale(2, RoundingMode.HALF_UP);
    }

    public DieselEngineFactory(){
        this(DEFAULT_HORSE_POWER, DEFAULT_COST);
    }

    @Override
    public Engine createEngine(){
        return new DieselEngine(horsePower, cost);
    }
}
