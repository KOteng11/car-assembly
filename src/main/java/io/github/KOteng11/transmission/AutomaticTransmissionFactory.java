package io.github.KOteng11.transmission;

import java.math.BigDecimal;
import java.math.RoundingMode;

public record AutomaticTransmissionFactory(int gear, BigDecimal cost) implements TransmissionFactory{
    private static final int DEFAULT_GEAR = 6;
    private static final BigDecimal DEFAULT_COST = new BigDecimal("2500");

    public AutomaticTransmissionFactory{
        Transmission.validateSpecs(gear, cost);
        cost = cost.setScale(2, RoundingMode.HALF_UP);
    }

    public AutomaticTransmissionFactory(){
        this(DEFAULT_GEAR, DEFAULT_COST);
    }

    public Transmission createTransmission(){
        return new AutomaticTransmission(gear, cost);
    }
}
