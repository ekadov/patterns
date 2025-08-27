package com.eugene.patterns.bridge;

public class Main {
    public static void main(String[] args) {
        MessageSender email = new EmailSender();
        MessageSender sms = new SmsSender();

        Notification weather = new WeatherNotification(email);
        Notification weather1 = new WeatherNotification(sms);
        Notification urgent = new UrgentNotification(email);
        Notification urgent1 = new UrgentNotification(sms);

        weather.notifyUser("user@user.ru", "Message");
        weather1.notifyUser("+79051111111", "Message");
        urgent.notifyUser("user@user.ru", "Message");
        urgent1.notifyUser("+79051111111", "Message");
    }
}
