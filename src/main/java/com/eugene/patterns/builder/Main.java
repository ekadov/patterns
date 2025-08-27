package com.eugene.patterns.builder;

public class Main {
    public static void main(String[] args) {
        Address address = new Address.Builder()
                .setCity("Moscow")
                .setHouse("4")
                .setStreet("Street 1")
                .build();

        System.out.println(address);
    }
}
