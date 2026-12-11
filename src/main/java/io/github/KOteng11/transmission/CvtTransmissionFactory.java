package io.github.KOteng11.transmission;

import java.math.BigDecimal;

public record CvtTransmissionFactory(int gear, BigDecimal cost) implements TransmissionFactory{
    public CvtTransmissionFactory {
        Transmission.validateSpecs(gear, cost);
    }

    public CvtTransmissionFactory(){
        this(1, new BigDecimal("1620"));
    }

    public Transmission createTransmission(){
        return new CvtTransmission(gear, cost);
    }
}git
