package com.eugene.patterns.visitor;

public class PrintVisitor implements DocumentVisitor{
    @Override
    public void visit(TextElement textElement) {
        System.out.println("Text: " + textElement.getText());
    }

    @Override
    public void visit(ImageElement imageElement) {
        System.out.println("Image: " + imageElement.getUrl());
    }
}
