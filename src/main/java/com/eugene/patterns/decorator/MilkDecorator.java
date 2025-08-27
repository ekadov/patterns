package com.eugene.patterns.decorator;

public class MilkDecorator extends DrinkDecorator {
    public MilkDecorator(Drink drink) {
        super(drink);
    }

    @Override
    public String getName() {
        return drink.getName() + " + milk";
    }

    @Override
    public double getCost() {
        return drink.getCost() + 20;
    }
}
