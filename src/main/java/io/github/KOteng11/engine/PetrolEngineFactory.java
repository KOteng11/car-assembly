package io.github.KOteng11.engine;

import java.math.BigDecimal;

public record PetrolEngineFactory(int horsePower, BigDecimal cost) implements EngineFactory{

    public PetrolEngineFactory {
        Engine.validateSpecs(horsePower, cost);
    }

    public PetrolEngineFactory(){
        this(350, new BigDecimal("2950"));
    }

    public Engine createEngine(){
        return new PetrolEngine(horsePower, cost);
    }
}
