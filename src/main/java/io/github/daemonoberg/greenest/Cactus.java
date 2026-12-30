package io.github.daemonoberg.greenest;

public class Cactus extends Plant {

    private static final double LITERS_PER_DAY = 0.02;

    public Cactus(String name, double height) {
        super(name, height);
    }

    public Cactus(int id, String name, double height) {
        super(id, name, height);
    }

    @Override
    public double calculateDailyRequirement() {
        return LITERS_PER_DAY;
    }

    @Override
    public LiquidType getLiquidType() {
        return LiquidType.MINERAL_WATER;
    }
}
