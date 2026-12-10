package io.github.KOteng11.engine;

import java.math.BigDecimal;

public record HybridEngineFactory(int horsePower, BigDecimal cost) implements EngineFactory{

    public HybridEngineFactory {
        Engine.validateSpecs(horsePower, cost);
    }

    public HybridEngineFactory(){
        this(500, new BigDecimal("4000"));
    }

    public Engine createEngine(){
        return new HybridEngine(horsePower, cost);
    }
}
