package io.github.KOteng11;


import io.github.KOteng11.chassis.*;
import io.github.KOteng11.engine.*;

public class Main {
    public static void main(String[] args) {
        EngineFactory engineFactory = new PetrolEngineFactory();
        Engine engine = engineFactory.createEngine();
        System.out.println(engine.describe());

        ChassisFactory chassisFactory = new BodyOnFrameChassisFactory();
        Chassis chassis = chassisFactory.createChassis();
        System.out.println(chassis.describe());
    }
}