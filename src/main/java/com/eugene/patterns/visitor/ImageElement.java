package com.eugene.patterns.visitor;

import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
@Getter
public class ImageElement implements DocumentElement{
    private String url;

    @Override
    public void accept(DocumentVisitor visitor) {
       visitor.visit(this);
    }
}
