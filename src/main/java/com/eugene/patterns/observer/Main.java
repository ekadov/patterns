package com.eugene.patterns.observer;

public class Main {
    public static void main(String[] args) {
        WeatherStation weatherStation = new WeatherStation();
        Observer phoneDisplay = new PhoneDisplay();
        Observer windowDisplay = new WindowDisplay();

        weatherStation.addObserver(phoneDisplay);
        weatherStation.addObserver(windowDisplay);

        weatherStation.setTemperature(30.7);
        weatherStation.setTemperature(-5.4);
    }
}
