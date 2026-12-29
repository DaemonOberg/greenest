package io.github.daemonoberg.greenest;

public class CarnivorousPlant extends Plant {

    private static final double LITERS_PER_METER = 0.2;
    private static final double BASE_LITERS_PER_DAY = 0.1;

    public CarnivorousPlant(String name, double height) {
        super(name, height);
    }

    public CarnivorousPlant(int id, String name, double height) {
        super(id, name, height);
    }

    @Override
    public double calculateDailyRequirement() {
        throw new UnsupportedOperationException("Not supported yet.");
    }

    @Override
    public LiquidType getLiquidType() {
        return LiquidType.PROTEIN_DRINK;
    }
}
