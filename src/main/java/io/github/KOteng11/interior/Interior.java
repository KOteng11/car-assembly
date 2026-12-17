package io.github.KOteng11.interior;

import java.math.BigDecimal;

public sealed interface Interior permits BasicInterior, PremiumInterior, SportsInterior{
    static void validateSpecs(int screenSizeInches, BigDecimal cost){
        if (screenSizeInches < 7 || screenSizeInches > 10){
            throw new IllegalArgumentException("Screen size must be between 7 and 10: " + screenSizeInches);
        }

        if (cost == null || cost.signum() <= 0){
            throw new IllegalArgumentException("Cost must be positive " + cost);
        }
    }

    default String describe(){
        return "Interior Type: " + getName() + ", Trim Level: " + getTrimLevel().getLabel() + ", Seat Material: " +
                getSeatMaterial().getLabel() + ", Screen Size: " + getScreenSizeInches() + " in" + ", Cost: $" + cost();
    }

    String getName();
    BigDecimal cost();
    TrimLevel getTrimLevel();
    SeatMaterial getSeatMaterial();
    int getScreenSizeInches();
    InteriorType getInteriorType();
}
