package io.github.KOteng11.engine;

public sealed interface EngineFactory permits DieselEngineFactory, ElectricEngineFactory, HybridEngineFactory,
        PetrolEngineFactory{
    public Engine createEngine();
}
