package io.github.KOteng11.interior;

import java.math.BigDecimal;
import java.math.RoundingMode;

public record SportsInteriorFactory(SeatMaterial seatMaterial, int screenSizeInches, BigDecimal cost) implements InteriorFactory {
    private static final int DEFAULT_SCREEN_SIZE = 10;
    private static final BigDecimal DEFAULT_COST = new BigDecimal("1500");

    public SportsInteriorFactory {
        Interior.validateSpecs(screenSizeInches, cost);
        cost = cost.setScale(2, RoundingMode.HALF_UP);
    }

    public SportsInteriorFactory(){
        this(SeatMaterial.SYNTHETIC_LEATHER, DEFAULT_SCREEN_SIZE, DEFAULT_COST);
    }


    @Override
    public Interior createInterior() {
        return new SportsInterior(seatMaterial, screenSizeInches, cost);
    }
}
