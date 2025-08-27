package com.eugene.patterns.adapter;

import lombok.AllArgsConstructor;

@AllArgsConstructor
public class LoggerAdapter implements Logger {

    private LoggerFromLibrary loggerFromLibrary;

    @Override
    public void log(String message) {
        loggerFromLibrary.writeToConsole(message);
    }
}
