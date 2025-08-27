package com.eugene.patterns.decorator;

public class Main {
    public static void main(String[] args) {
        Drink coffee = new Coffee();
        coffee = new MilkDecorator(coffee);
        coffee = new CinnamonDecorator(coffee);

        System.out.println("Drink is: " + coffee.getName());
        System.out.println("Final cost is: " + coffee.getCost());
    }
}
