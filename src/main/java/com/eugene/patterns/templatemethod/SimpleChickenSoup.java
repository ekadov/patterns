package com.eugene.patterns.templatemethod;

public class ShurpaSoup extends CookingProcessor{
    @Override
    protected void insertSpices() {
        System.out.println("Inserting spices: pepper, salt, curcumin, zira");
    }

    @Override
    protected void insertMeat() {
        System.out.println("Inserting goat meat");
    }
}
