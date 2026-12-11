package io.github.KOteng11.transmission;

import java.math.BigDecimal;

public record ManualTransmissionFactory(int gear, BigDecimal cost) implements TransmissionFactory{
    public ManualTransmissionFactory {
        Transmission.validateSpecs(gear, cost);
    }

    public ManualTransmissionFactory(){
        this(7, new BigDecimal("2950"));
    }

    public Transmission createTransmission(){
        return new ManualTransmission(gear, cost);
    }
}
