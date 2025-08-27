package com.eugene.patterns.decorator;

public class CinnamonDecorator extends DrinkDecorator {
    public CinnamonDecorator(Drink drink) {
        super(drink);
    }

    @Override
    public String getName() {
        return drink.getName() + " + cinnamon";
    }

    @Override
    public double getCost() {
        return drink.getCost() + 20;
    }
}
