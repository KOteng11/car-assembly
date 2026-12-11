package io.github.KOteng11.transmission;

import java.math.BigDecimal;

public record CvtTransmission(int gear, BigDecimal cost) implements Transmission {
    public CvtTransmission {
        Transmission.validateSpecs(gear, cost);
    }


    @Override
    public String getName() {
        return getTransmissionType().getLabel();
    }

    @Override
    public TransmissionType getTransmissionType() {
        return TransmissionType.CVT_TRANSMISSION;
    }

    @Override
    public boolean isAutomatic() {
        return getTransmissionType() == TransmissionType.AUTOMATIC_TRANSMISSION;
    }
}
