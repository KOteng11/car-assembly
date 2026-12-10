package io.github.KOteng11.engine;

import java.math.BigDecimal;

public record DieselEngineFactory(int horsePower, BigDecimal cost) implements EngineFactory{

    public DieselEngineFactory{
        Engine.validateSpecs(horsePower, cost);
    }

    public DieselEngineFactory(){
        this(200, new BigDecimal("3000"));
    }

    public Engine createEngine(){
        return new DieselEngine(horsePower, cost);
    }
}
