package io.github.KOteng11.engine;

import java.math.BigDecimal;

public record ElectricEngine(int horsePower, BigDecimal cost) implements Engine {
    public ElectricEngine{
        Engine.validateSpecs(horsePower, cost);
    }

    @Override
    public String getName() {
        return getEngineType().getLabel();
    }

    @Override
    public EngineType getEngineType() {
        return EngineType.ELECTRIC_ENGINE;
    }

    @Override
    public boolean isElectric() {
        return getEngineType() == EngineType.ELECTRIC_ENGINE;
    }
}
