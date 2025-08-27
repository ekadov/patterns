package com.eugene.patterns.flyweight;

public class CharacterA implements Character{

    private final String symbol = "A";

    @Override
    public void display(int x, int y) {
        System.out.println("Displaying symbol '%s' at (%s, %s)".formatted(symbol, x, y));
    }
}
