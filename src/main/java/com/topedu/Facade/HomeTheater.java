package com.topedu.Facade;

public class HomeTheater {
    private DvdPlayer dvdPlayer;
    private Projector projector;
    private SoundSystem soundSystem;
    private Light light;

    public HomeTheater(DvdPlayer dvdPlayer, Projector projector, SoundSystem soundSystem, Light light) {
        this.dvdPlayer = dvdPlayer;
        this.projector = projector;
        this.soundSystem = soundSystem;
        this.light = light;
    }

    public void start() {
        this.light.on();
        this.soundSystem.on();
        this.projector.on();
        this.dvdPlayer.start();
    }

    public void watch() {
        this.dvdPlayer.play();
        this.soundSystem.setVolume(100);
        this.projector.working();
    }

    public void stop() {
        this.dvdPlayer.stop();
        this.soundSystem.off();
        this.projector.off();
        this.light.off();
    }

    public void pause() {
        this.dvdPlayer.pause();
        this.projector.pause();
    }
}
