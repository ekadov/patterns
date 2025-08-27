package com.eugene.patterns.decorator;

public abstract class DrinkDecorator implements Drink {

    protected final Drink drink;

    public DrinkDecorator(Drink drink) {
        this.drink = drink;
    }

}
