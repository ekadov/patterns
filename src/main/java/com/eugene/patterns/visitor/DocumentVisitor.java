package com.eugene.patterns.visitor;

public interface DocumentVisitor {
    void visit(TextElement textElement);
    void visit(ImageElement textElement);
}
