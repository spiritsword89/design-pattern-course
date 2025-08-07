package com.topedu.Facade;

public class TheaterClient {
    public static void main(String[] args) {
        DvdPlayer dvdPlayer = new DvdPlayer();
        SoundSystem soundSystem = new SoundSystem();
        Projector projector = new Projector();
        Light light = new Light();

        HomeTheater homeTheater = new HomeTheater(dvdPlayer, projector, soundSystem, light);
        homeTheater.start();
        homeTheater.watch();
        homeTheater.pause();
        homeTheater.stop();
    }
}
