package com.topedu.Facade;

public class SoundSystem {
    public void on() {
        System.out.println("Sound On");
    }

    public void off() {
        System.out.println("Sound Off");
    }

    public void setVolume(Integer volume) {
        System.out.println("Sound SetVolume: " + volume);
    }
}
