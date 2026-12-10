package io.github.KOteng11.engine;

import java.math.BigDecimal;

public record ElectricEngineFactory(int horsePower, BigDecimal cost) implements EngineFactory{

    public ElectricEngineFactory {
        Engine.validateSpecs(horsePower, cost);
    }

    public ElectricEngineFactory(){
        this(350, new BigDecimal("2500"));
    }

    public Engine createEngine(){
        return new ElectricEngine(horsePower, cost);
    }
}
