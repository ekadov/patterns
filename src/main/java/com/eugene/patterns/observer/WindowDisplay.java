package com.eugene.patterns.observer;

public class WindowDisplay implements Observer{
    @Override
    public void update(double temperature) {
        System.out.println("Temperature on the window is: " + temperature);
    }
}
