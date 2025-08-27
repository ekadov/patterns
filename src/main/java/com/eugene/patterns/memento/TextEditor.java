package com.eugene.patterns.memento;

import lombok.Getter;

@Getter
public class TextEditor {
    private String content = "";

    public void write(String text) {
        content += text;
        save();
    }

    public TextMemento save() {
        return new TextMemento(content);
    }

    public void restore(TextMemento textMemento) {
        content = textMemento.getContent();
    }
}
