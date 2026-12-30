package io.github.daemonoberg.greenest;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class CarnivorousPlantTest {
    @Test
    public void testDailyRequirement() {
        CarnivorousPlant carnivorousplant =  new CarnivorousPlant("MeatLoaf", 0.7);

        double actualRequirement = carnivorousplant.calculateDailyRequirement();

        assertEquals(0.24, actualRequirement, 0.0001);
    }
}
