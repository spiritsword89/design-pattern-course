package com.topedu.Command;

public class TV implements Receiver {

    @Override
    public void on() {
        System.out.println("TV is on");
    }

    @Override
    public void off() {
        System.out.println("TV is off");
    }

    @Override
    public int getIndex() {
        return 0;
    }
}
