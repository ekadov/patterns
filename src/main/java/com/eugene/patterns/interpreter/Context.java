package com.eugene.patterns.interpreter;

public class Context {
    public void move(String direction) {
        System.out.println("Moving " + direction);
    }

    public void waitSeconds(int seconds) {
        System.out.println("Waiting for " + seconds + " seconds");
    }

    public void attack(String target) {
        System.out.println("Attacking " + target);
    }
}
