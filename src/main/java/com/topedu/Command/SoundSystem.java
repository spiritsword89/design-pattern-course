package com.topedu.Command;

public class SoundSystem implements Receiver{


    @Override
    public void on() {
        System.out.println("Sound On");
    }

    @Override
    public void off() {
        System.out.println("Sound Off");
    }

    @Override
    public int getIndex() {
        return 1;
    }
}
