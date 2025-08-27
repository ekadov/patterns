package com.eugene.patterns.prototype;

public class Main {
    public static void main(String[] args) throws CloneNotSupportedException {
        Button button = new Button(10, 10, "11", "12", "Red");
        Button button1 = button.clone().setName("Other");
        System.out.println(button);
        System.out.println(button1);
    }
}
