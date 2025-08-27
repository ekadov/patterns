package com.eugene.patterns.command;

public class SaveCommand implements Command {
    @Override
    public void execute() {
        System.out.println("Saving the document...");
    }
}
