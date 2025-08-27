package com.eugene.patterns.decorator;

public class Coffee implements Drink {

    private double cost;

    @Override
    public String getName() {
        return "Coffee";
    }

    @Override
    public double getCost() {
        return 120.0;
    }
}
