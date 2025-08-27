package com.eugene.patterns.builder.withlombok;

public class Main1 {
    public static void main(String[] args) {
        User user = new User.UserBuilder()
                .firstName("Eugene")
                .lastName("Ivanov")
                .middleName("Ivanovich")
                .age("4")
                .build();

        System.out.println(user);
    }
}
