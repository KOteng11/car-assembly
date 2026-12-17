package io.github.KOteng11.interior;

import java.math.BigDecimal;
import java.math.RoundingMode;

public record BasicInteriorFactory(SeatMaterial seatMaterial, int screenSizeInches, BigDecimal cost) implements InteriorFactory {
    private static final int DEFAULT_SCREEN_SIZE = 7;
    private static final BigDecimal DEFAULT_COST = new BigDecimal("1200");

    public BasicInteriorFactory{
        Interior.validateSpecs(screenSizeInches, cost);
        cost = cost.setScale(2, RoundingMode.HALF_UP);
    }

    public BasicInteriorFactory(){
        this(SeatMaterial.GENUINE_LEATHER, DEFAULT_SCREEN_SIZE, DEFAULT_COST);
    }


    @Override
    public Interior createInterior() {
        return new BasicInterior(seatMaterial, screenSizeInches, cost);
    }
}
