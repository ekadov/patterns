package com.eugene.patterns.visitor;

import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
@Getter
public class TextElement implements DocumentElement{
    private String text;

    @Override
    public void accept(DocumentVisitor visitor) {
       visitor.visit(this);
    }
}
