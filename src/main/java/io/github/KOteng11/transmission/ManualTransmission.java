package io.github.KOteng11.transmission;

import java.math.BigDecimal;
import java.math.RoundingMode;

public record ManualTransmission(int gear, BigDecimal cost) implements Transmission {
    public ManualTransmission{
        Transmission.validateSpecs(gear, cost);
        cost = cost.setScale(2, RoundingMode.HALF_UP);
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
