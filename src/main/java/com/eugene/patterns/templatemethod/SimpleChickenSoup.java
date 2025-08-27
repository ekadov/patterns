package com.eugene.patterns.templatemethod;

public class SimpleChickenSoup extends CookingProcessor{
    @Override
    protected void insertSpices() {
        System.out.println("Inserting spices: salt");
    }

    @Override
    protected void insertMeat() {
        System.out.println("Inserting chicken meat");
    }
}
