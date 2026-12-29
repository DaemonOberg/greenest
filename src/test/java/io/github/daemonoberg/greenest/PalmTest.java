package io.github.daemonoberg.greenest;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class PalmTest {
    @Test
    public void testCalculateDailyRequirement() {
        Palm palm = new Palm("Laura", 5.0);
        double actual = palm.calculateDailyRequirement();
        assertEquals(2.5, actual, 0.0001);
    }
    @Test
    public void testCalculateDailyRequirementAfterHeightChange() {
        Palm palm = new Palm("Olof", 1.0);
        palm.setHeight(2.0);
        double actual = palm.calculateDailyRequirement();
        assertEquals(1.0, actual, 0.0001);
    }
    @Test
    public void testDailyRequirementDoublesWhenHeightDoubles() {
        Palm palm = new Palm("Alex", 3.0);
        double originalRequirement = palm.calculateDailyRequirement();
        palm.setHeight(palm.getHeight() * 2);
        double actual = palm.calculateDailyRequirement();
        assertEquals(originalRequirement * 2, actual, 0.0001);
    }
}
