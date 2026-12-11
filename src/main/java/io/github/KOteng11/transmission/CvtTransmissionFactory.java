package io.github.KOteng11.transmission;

import java.math.BigDecimal;
import java.math.RoundingMode;

public record CvtTransmissionFactory(int gear, BigDecimal cost) implements TransmissionFactory{
    private static final int DEFAULT_GEAR = 1;
    private static final BigDecimal DEFAULT_COST = new BigDecimal("1620");

    public CvtTransmissionFactory {
        Transmission.validateSpecs(gear, cost);
        cost = cost.setScale(2, RoundingMode.HALF_UP);
    }

    public CvtTransmissionFactory(){
        this(DEFAULT_GEAR, DEFAULT_COST);
    }

    public Transmission createTransmission(){
        return new CvtTransmission(gear, cost);
    }
}
