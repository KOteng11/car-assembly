package io.github.KOteng11.interior;

public sealed interface Interior permits BasicInterior, PremiumInterior, SportsInterior{
    String getName();
    String describe();
    BigDecimal cost();
    int getTrimLevel();
    SeatMaterial getSeatMaterial();
    int getScreenSizeInches();
}
