package com.eugene.patterns.memento;

public class Main {
    public static void main(String[] args) {
        TextEditor textEditor = new TextEditor();
        History history = new History();

        history.save(textEditor);
        textEditor.write("Hello ");
        history.save(textEditor);

        textEditor.write("world!");
        history.save(textEditor);

        System.out.println(textEditor.getContent());

        history.undo(textEditor);
        System.out.println(textEditor.getContent());

        history.undo(textEditor);
        System.out.println(textEditor.getContent());

    }
}
