package com.eugene.patterns.bridge;

public interface MessageSender {
    void send(String destination, String message);
}
