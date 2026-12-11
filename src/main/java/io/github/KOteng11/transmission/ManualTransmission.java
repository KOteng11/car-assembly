package io.github.KOteng11.transmission;

import java.math.BigDecimal;

public record ManualTransmission(int gear, BigDecimal cost) implements Transmission {
    public ManualTransmission{
        Transmission.validateSpecs(gear, cost);
    }


    @Override
    public String getName() {
        return getTransmissionType().getLabel();
    }

    @Override
    public TransmissionType getTransmissionType() {
        return TransmissionType.MANUAL_TRANSMISSION;
    }

    @Override
    public boolean isAutomatic() {
        return getTransmissionType() == TransmissionType.AUTOMATIC_TRANSMISSION;
    }
}
