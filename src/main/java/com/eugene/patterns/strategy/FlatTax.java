package com.eugene.patterns.strategy;

public class FlatTax implements TaxStrategy{
    @Override
    public double calculate(double amount) {
        return amount * 0.15;
    }
}
