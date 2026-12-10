package io.github.KOteng11.engine;

import java.math.BigDecimal;

public record PetrolEngine(int horsePower, BigDecimal cost) implements Engine{
    public PetrolEngine {
        Engine.validateSpecs(horsePower, cost);
    }


    @Override
    public String getName() {
        return getEngineType().getLabel();
    }

    @Override
    public EngineType getEngineType() {
        return EngineType.PETROL_ENGINE;
    }

    @Override
    public boolean isElectric() {
        return getEngineType() == EngineType.ELECTRIC_ENGINE;
    }
}
