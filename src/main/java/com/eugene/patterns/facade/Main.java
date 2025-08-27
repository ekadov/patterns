package com.eugene.patterns.facade;

public class Main {
    public static void main(String[] args) {
        DvdPlayer player = new DvdPlayer();
        VolumeSystem volumeSystem = new VolumeSystem();
        Projector projector = new Projector();
        HomeTheater homeTheater = new HomeTheater(player, volumeSystem, projector);
        homeTheater.startMovie("Interstellar");
    }
}
