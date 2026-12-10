package io.github.KOteng11.engine;

import java.math.BigDecimal;

public record DieselEngine(int horsePower, BigDecimal cost) implements Engine{
    public DieselEngine{
        Engine.validateSpecs(horsePower, cost);
    }


    @Override
    public String getName() {
        return getEngineType().getLabel();
    }

    @Override
    public EngineType getEngineType() {
        return EngineType.DIESEL_ENGINE;
    }

    @Override
    public boolean isElectric() {
        return getEngineType() == EngineType.ELECTRIC_ENGINE;
    }
}
