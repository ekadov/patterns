package com.eugene.patterns.singleton;

public class Main {
    public static void main(String[] args) {
        Config config = Config.getInstance();
        System.out.println(config);

        Config config1 = Config.getInstance();
        System.out.println(config1);

        System.out.println(config == config1);

        System.out.println(Config.getInstance().getBaseUrl());
    }

}
