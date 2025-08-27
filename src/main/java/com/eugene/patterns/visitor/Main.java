package com.eugene.patterns.visitor;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<DocumentElement> elements = List.of(
                new TextElement("Hello, world!"),
                new ImageElement("https://url.com.photo.png"),
                new TextElement("Whatsup?")
        );

        PrintVisitor printVisitor = new PrintVisitor();
        CharacterCountVisitor characterCountVisitor = new CharacterCountVisitor();

        for (DocumentElement element : elements) {
            element.accept(printVisitor);
            element.accept(characterCountVisitor);
        }

        System.out.println("Characters count: " + characterCountVisitor.getCount());
    }
}
