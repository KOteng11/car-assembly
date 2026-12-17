package io.github.KOteng11.interior;

import java.math.BigDecimal;

public sealed interface InteriorFactory permits BasicInteriorFactory, PremiumInteriorFactory, SportsInteriorFactory{
    Interior createInterior();

}
