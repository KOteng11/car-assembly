package io.github.KOteng11.transmission;

import java.math.BigDecimal;
import java.math.RoundingMode;

public record AutomaticTransmission(int gear, BigDecimal cost) implements Transmission {
    public AutomaticTransmission {
        Transmission.validateSpecs(gear, cost);
        cost = cost.setScale(2, RoundingMode.HALF_UP);
    }


    @Override
    public String getName() {
        return getTransmissionType().getLabel();
    }

    @Override
    public TransmissionType getTransmissionType() {
        return TransmissionType.AUTOMATIC_TRANSMISSION;
    }

    @Override
    public boolean isAutomatic() {
        return getTransmissionType() == TransmissionType.AUTOMATIC_TRANSMISSION;
    }
}
