package io.github.KOteng11.interior;

import java.math.BigDecimal;
import java.math.RoundingMode;

public record PremiumInteriorFactory(SeatMaterial seatMaterial, int screenSizeInches, BigDecimal cost) implements InteriorFactory {
    private static final int DEFAULT_SCREEN_SIZE = 10;
    private static final BigDecimal DEFAULT_COST = new BigDecimal("1800");

    public PremiumInteriorFactory {
        Interior.validateSpecs(screenSizeInches, cost);
        cost = cost.setScale(2, RoundingMode.HALF_UP);
    }

    public PremiumInteriorFactory(){
        this(SeatMaterial.GENUINE_LEATHER, DEFAULT_SCREEN_SIZE, DEFAULT_COST);
    }

    @Override
    public Interior createInterior() {
        return new PremiumInterior(seatMaterial, screenSizeInches, cost);
    }
}
