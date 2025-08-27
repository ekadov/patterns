package com.eugene.patterns.strategy;

public class Main {
    public static void main(String[] args) {
        TaxCalculator calculator = new TaxCalculator();

        calculator.setStrategy(new FlatTax());
        System.out.println(calculator.calculateTax(500));

        calculator.setStrategy(new ProgressiveTax());
        System.out.println(calculator.calculateTax(7000));
    }
}
