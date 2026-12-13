package io.github.KOteng11.bodystyle;

import java.math.BigDecimal;
import java.math.RoundingMode;

public record HatchbackBodyStyleFactory(int seats, int doors, BigDecimal cost) implements BodyStyleFactory{
    private static final int DEFAULT_NO_DOORS = 4;
    private static final int DEFAULT_NO_SEATS = 5;
    private static final BigDecimal DEFAULT_COST = new BigDecimal("2500");
    /**
     * Constructor initializes number of seats, number of doors and the cost of the bodystyle
     * @param seats The number of seats
     * @param doors The number of doors
     * @param cost The cost of the body style
     */
    public HatchbackBodyStyleFactory {
        BodyStyle.validateSpecs(seats, doors, cost);
        cost = cost.setScale(2, RoundingMode.HALF_UP);
    }

    public HatchbackBodyStyleFactory(){
        this(DEFAULT_NO_SEATS, DEFAULT_NO_DOORS, DEFAULT_COST);
    }

    @Override
    public BodyStyle createBodyStyle(){
        return new HatchbackBodyStyle(seats, doors, cost);
    }
}
