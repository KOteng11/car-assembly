package io.github.KOteng11.transmission;

import java.math.BigDecimal;

public sealed interface TransmissionFactory permits AutomaticTransmissionFactory{
    public Transmission createTransmission();
}
