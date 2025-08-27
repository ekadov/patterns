package com.eugene.patterns.command;

public class PasteCommand implements Command {
    @Override
    public void execute() {
        System.out.println("Pasting the text...");
    }
}
