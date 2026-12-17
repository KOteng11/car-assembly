package io.github.KOteng11.interior;

import java.math.BigDecimal;
import java.math.RoundingMode;

public record PremiumInterior(SeatMaterial seatMaterial, int screenSizeInches, BigDecimal cost)
                                                        implements Interior{
    public PremiumInterior {
        Interior.validateSpecs(screenSizeInches, cost);
        cost = cost.setScale(2, RoundingMode.HALF_UP);
    }


    @Override
    public String getName() {
        return getInteriorType().getLabel();
    }

    @Override
    public TrimLevel getTrimLevel() {
        return TrimLevel.PREMIUM;
    }

    @Override
    public SeatMaterial getSeatMaterial() {
        return seatMaterial;
    }

    @Override
    public int getScreenSizeInches() {
        return screenSizeInches;
    }

    @Override
    public InteriorType getInteriorType() {
        return InteriorType.PREMIUM;
    }


}
