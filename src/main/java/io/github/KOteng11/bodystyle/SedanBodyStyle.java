package io.github.KOteng11.bodystyle;

import java.math.BigDecimal;
import java.math.RoundingMode;

public record SedanBodyStyle(int seats, int doors, BigDecimal cost) implements BodyStyle{
    public SedanBodyStyle {
        BodyStyle.validateSpecs(seats, doors, cost);
        cost = cost.setScale(2, RoundingMode.HALF_UP);
    }


    @Override
    public String getName() {
        return getBodyType().getLabel();
    }

    @Override
    public BodyType getBodyType() {
        return BodyType.SEDAN;
    }

    @Override
    public boolean isTruck() {
        return getBodyType() == BodyType.TRUCK;
    }
}
