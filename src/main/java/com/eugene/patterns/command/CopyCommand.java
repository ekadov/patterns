package com.eugene.patterns.command;

public class CopyCommand implements Command {
    @Override
    public void execute() {
        System.out.println("Copying the text...");
    }
}
