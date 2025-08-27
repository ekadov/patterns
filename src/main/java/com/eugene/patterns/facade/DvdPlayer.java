package com.eugene.patterns.facade;

public class DvdPlayer {
    public void on() {
        System.out.println("Dvd player is on.");
    }

    public void insertMovieAndPlay(String movie) {
        System.out.println("Inserting movie '%s' disk and playing it...".formatted(movie));
    }
}
