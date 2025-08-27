package com.eugene.patterns.strategy;

public class ProgressiveTax implements TaxStrategy{
    @Override
    public double calculate(double amount) {
        if(amount < 1000) {
            return amount * 0.15;
        } else {
            return amount * 0.20;
        }
    }
}
