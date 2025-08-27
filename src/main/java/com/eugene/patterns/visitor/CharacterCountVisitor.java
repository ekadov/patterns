package com.eugene.patterns.visitor;

import lombok.Getter;

@Getter
public class CharacterCountVisitor implements DocumentVisitor{
    private int count = 0;

    @Override
    public void visit(TextElement textElement) {
        count += textElement.getText().length();
    }

    @Override
    public void visit(ImageElement imageElement) {

    }
}
