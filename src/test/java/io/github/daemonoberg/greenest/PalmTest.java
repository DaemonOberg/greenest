package io.github.daemonoberg.greenest;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class PalmTest {
    @Test
    public void testDailyRequirementForFiveMeterPalm() {
        Palm palm = new Palm("Laura", 5.0);

        double actualRequirement = palm.calculateDailyRequirement();

        assertEquals(2.5, actualRequirement, 0.0001);
    }

    @Test
    public void testCalculateDailyRequirementAfterHeightChange() {
        Palm palm = new Palm("Olof", 1.0);

        palm.setHeight(2.0);

        double actualRequirement = palm.calculateDailyRequirement();

        assertEquals(1.0, actualRequirement, 0.0001);
    }

    @Test
    public void testDailyRequirementDoublesWhenHeightDoubles() {
        Palm palm = new Palm("Alex", 3.0);

        double originalRequirement = palm.calculateDailyRequirement();

        palm.setHeight(palm.getHeight() * 2);

        double actualRequirement = palm.calculateDailyRequirement();

        assertEquals(originalRequirement * 2, actualRequirement, 0.0001);
    }
}
