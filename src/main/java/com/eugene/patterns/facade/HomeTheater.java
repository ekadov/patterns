package com.eugene.patterns.facade;

public class HomeTheater {

    private final DvdPlayer dvdPlayer;
    private final VolumeSystem volumeSystem;
    private final Projector projector;

    public HomeTheater(DvdPlayer dvdPlayer, VolumeSystem volumeSystem, Projector projector) {
        this.dvdPlayer = dvdPlayer;
        this.volumeSystem = volumeSystem;
        this.projector = projector;
    }

    public void startMovie(String movie) {
        dvdPlayer.on();
        dvdPlayer.insertMovieAndPlay(movie);
        volumeSystem.on();
        volumeSystem.setVolume();
        projector.install();
        projector.on();
    }
}
