package com.eugene.patterns.flyweight;

import java.util.HashMap;
import java.util.Map;

public class CharacterFactory {
    private final Map<String, Character> characters = new HashMap<>();

    public Character getCharacter(String symbol) {
        if (!characters.containsKey(symbol)) {
            switch (symbol) {
                case "A":
                    characters.put(symbol, new CharacterA());
                    break;
                case "B":
                    characters.put(symbol, new CharacterB());
                    break;
            }
        }
        return characters.get(symbol);
    }
}
