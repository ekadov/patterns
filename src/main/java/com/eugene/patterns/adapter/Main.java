package com.eugene.patterns.adapter;

public class Main {
    public static void main(String[] args) {
        LoggerFromLibrary loggerFromLibrary = new LoggerFromLibrary();

        Logger logger = new LoggerAdapter(loggerFromLibrary);
        logger.log("Message to logger");
    }
}
