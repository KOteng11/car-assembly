package io.github.KOteng11.transmission;

import java.math.BigDecimal;
import java.math.RoundingMode;

public record ManualTransmissionFactory(int gear, BigDecimal cost) implements TransmissionFactory{
    private static final int DEFAULT_GEAR = 7;
    private static final BigDecimal DEFAULT_COST = new BigDecimal("2950");

    public ManualTransmissionFactory {
        Transmission.validateSpecs(gear, cost);
        cost = cost.setScale(2, RoundingMode.HALF_UP);
    }

    public ManualTransmissionFactory(){
        this(DEFAULT_GEAR, DEFAULT_COST);
    }

    @Override
    public Transmission createTransmission(){
        return new ManualTransmission(gear, cost);
    }
}
