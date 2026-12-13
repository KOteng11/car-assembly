package io.github.KOteng11.bodystyle;

import java.math.BigDecimal;
import java.math.RoundingMode;

public record TruckBodyStyle(int seats, int doors, BigDecimal cost) implements BodyStyle{
    public TruckBodyStyle {
        BodyStyle.validateSpecs(seats, doors, cost);
        cost = cost.setScale(2, RoundingMode.HALF_UP);
    }


    @Override
    public String getName() {
        return getBodyType().getLabel();
    }

    @Override
    public BodyType getBodyType() {
        return BodyType.TRUCK;
    }

    @Override
    public boolean isTruck() {
        return getBodyType() == BodyType.TRUCK;
    }
}
