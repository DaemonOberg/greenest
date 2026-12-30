package io.github.daemonoberg.greenest;

// LiquidRequirement defines a common contract for all plant types,
// ensuring that each concrete plant provides its own liquid requirement behavior.
public interface LiquidRequirement {
    double calculateDailyRequirement();
    LiquidType getLiquidType();
}
