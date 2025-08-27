package com.eugene.patterns.flyweight;

public class Main {
    public static void main(String[] args) {
        CharacterFactory factory = new CharacterFactory();

        Character a1 = factory.getCharacter("A");
        Character a2 = factory.getCharacter("A");

        a1.display(1, 1);
        a1.display(1, 2);

        System.out.println("a1 == a2: " + (a1 == a2));
    }
}
