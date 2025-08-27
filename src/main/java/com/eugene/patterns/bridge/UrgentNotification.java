package com.eugene.patterns.bridge;

import lombok.AllArgsConstructor;

@AllArgsConstructor
public class UrgentNotification implements Notification {

    private final MessageSender messageSender;

    @Override
    public void notifyUser(String destination, String message) {
        messageSender.send(destination, "Urget notification: " + message);
    }
}
