package io.github.daemonoberg.greenest;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class CactusTest {
    @Test
    public void testDailyRequirement() {
        Cactus cactus = new Cactus("Igge", 0.2);

        double actualRequirement = cactus.calculateDailyRequirement();

        assertEquals(0.02, actualRequirement, 0.0001);

    }
}
