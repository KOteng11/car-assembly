package io.github.KOteng11.engine;

import java.math.BigDecimal;
import java.math.RoundingMode;

public record PetrolEngineFactory(int horsePower, BigDecimal cost) implements EngineFactory{
    private static final int DEFAULT_HORSE_POWER = 350;
    private static final BigDecimal DEFAULT_COST = new BigDecimal("2980");

    public PetrolEngineFactory{
        Engine.validateSpecs(horsePower, cost);
        cost = cost.setScale(2, RoundingMode.HALF_UP);
    }

    public PetrolEngineFactory(){
        this(DEFAULT_HORSE_POWER, DEFAULT_COST);
    }

    @Override
    public Engine createEngine(){
        return new PetrolEngine(horsePower, cost);
    }
}
