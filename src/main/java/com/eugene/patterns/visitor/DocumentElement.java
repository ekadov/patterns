package com.eugene.patterns.visitor;

public interface DocumentElement {
    void accept(DocumentVisitor visitor);
}
