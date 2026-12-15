package io.github.KOteng11.interior;

import java.math.BigDecimal;

public sealed interface Interior permits BasicInterior, PremiumInterior, SportsInterior{
    String getName();
    String describe();
    BigDecimal cost();
    TrimLevel getTrimLevel();
    SeatMaterial getSeatMaterial();
    int getScreenSizeInches();
}
