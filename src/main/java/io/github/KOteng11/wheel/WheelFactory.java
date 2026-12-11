package io.github.KOteng11.wheel;

public sealed interface WheelFactory permits AlloyWheelFactory, SteelWheelFactory, OffRoadWheelFactory{
    Wheel createWheel();
}
