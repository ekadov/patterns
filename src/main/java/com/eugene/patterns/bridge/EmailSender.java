package com.eugene.patterns.bridge;

public class EmailSender implements MessageSender {
    @Override
    public void send(String destination, String message) {
        System.out.println("Sending EMAIL to " + destination + ": " + message);
    }
}
