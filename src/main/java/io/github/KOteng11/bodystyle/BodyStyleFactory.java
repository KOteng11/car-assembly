package io.github.KOteng11.bodystyle;

public sealed interface BodyStyleFactory permits SuvBodyStyleFactory, HatchbackBodyStyleFactory, SedanBodyStyleFactory,
                    TruckBodyStyleFactory{
    public BodyStyle createBodyStyle();
}
