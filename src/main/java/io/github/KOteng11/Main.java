package io.github.KOteng11;


import io.github.KOteng11.bodystyle.*;
import io.github.KOteng11.chassis.*;
import io.github.KOteng11.engine.*;
import io.github.KOteng11.interior.*;
import io.github.KOteng11.transmission.*;
import io.github.KOteng11.wheel.*;

import java.math.BigDecimal;

public class Main {
    public static void main(String[] args) {
        EngineFactory engineFactory = new PetrolEngineFactory();
        Engine engine = engineFactory.createEngine();
        System.out.println(engine.describe());

        ChassisFactory chassisFactory = new BodyOnFrameChassisFactory();
        Chassis chassis = chassisFactory.createChassis();
        System.out.println(chassis.describe());

        TransmissionFactory transmissionFactory = new CvtTransmissionFactory();
        Transmission transmission = transmissionFactory.createTransmission();
        System.out.println(transmission.describe());

        WheelFactory wheelFactory = new SteelWheelFactory();
        Wheel wheel = wheelFactory.createWheel();
        System.out.println(wheel.describe());

        BodyStyleFactory bodyStyleFactory = new SuvBodyStyleFactory();
        BodyStyle bodyStyle = bodyStyleFactory.createBodyStyle();
        System.out.println(bodyStyle.describe());

        InteriorFactory interiorFactory = new PremiumInteriorFactory();
        Interior interior = interiorFactory.createInterior();
        System.out.println(interior.describe());
    }
}