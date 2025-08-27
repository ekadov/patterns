package com.eugene.patterns.bridge;

import lombok.AllArgsConstructor;

@AllArgsConstructor
public class WeatherNotification implements Notification {

    private final MessageSender messageSender;

    @Override
    public void notifyUser(String destination, String message) {
        messageSender.send(destination, "The weather is: " + message);
    }
}
