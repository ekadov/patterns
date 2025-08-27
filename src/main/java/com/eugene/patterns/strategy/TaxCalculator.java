package com.eugene.patterns.strategy;

import lombok.Setter;

@Setter
public class TaxCalculator {
    TaxStrategy strategy;

    public double calculateTax(double amount) {
        return strategy.calculate(amount);
    }
}
