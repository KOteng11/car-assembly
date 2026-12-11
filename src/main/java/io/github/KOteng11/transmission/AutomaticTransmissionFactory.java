package io.github.KOteng11.transmission;

import java.math.BigDecimal;

public record AutomaticTransmissionFactory(int gear, BigDecimal cost) implements TransmissionFactory{
    public AutomaticTransmissionFactory{
        Transmission.validateSpecs(gear, cost);
    }

    public AutomaticTransmissionFactory(){
        this(6, new BigDecimal("2500"));
    }

    public Transmission createTransmission(){
        return new AutomaticTransmission(gear, cost);
    }
}
