package com.eugene.patterns.memento;

import java.util.Stack;

public class History {
    private final Stack<TextMemento> history = new Stack<>();

    public void save(TextEditor textEditor) {
        history.push(textEditor.save());
    }

    public void undo(TextEditor textEditor) {
        if (!history.isEmpty()) {
            textEditor.restore(history.pop());
        }
    }
}
