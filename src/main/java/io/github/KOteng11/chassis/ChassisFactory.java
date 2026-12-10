package io.github.KOteng11.chassis;

public sealed interface ChassisFactory permits UnibodyChassisFactory, SpaceFrameChassisFactory, BodyOnFrameChassisFactory{
    Chassis createChassis();
}
