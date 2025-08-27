package com.eugene.patterns.command;

public class Main {
    public static void main(String[] args) {
        CommonCommand command = new CommonCommand();
        command.add(new CopyCommand());
        command.add(new PasteCommand());
        command.add(new SaveCommand());

        System.out.println("Running command:");
        command.execute();
    }

}
