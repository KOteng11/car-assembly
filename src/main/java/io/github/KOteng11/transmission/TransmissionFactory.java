package io.github.KOteng11.transmission;

import java.math.BigDecimal;

public sealed interface TransmissionFactory permits AutomaticTransmissionFactory, ManualTransmissionFactory,
                CvtTransmissionFactory{
    public Transmission createTransmission();
}
