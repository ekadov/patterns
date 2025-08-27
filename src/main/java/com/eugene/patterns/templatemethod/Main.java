package com.eugene.patterns.templatemethod;

public class Main {
    public static void main(String[] args) {
        CookingProcessor processor1 = new ShurpaSoup();
        CookingProcessor processor2 = new SimpleChickenSoup();

        processor1.cookSoup();
        System.out.println("=========");
        processor2.cookSoup();
    }
}
