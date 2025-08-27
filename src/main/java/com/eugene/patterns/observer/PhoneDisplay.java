package com.eugene.patterns.observer;

public class PhoneDisplay implements Observer{
    @Override
    public void update(double temperature) {
        System.out.println("Temperature on the phone is: " + temperature);
    }
}
