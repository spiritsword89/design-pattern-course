package com.topedu.Command;

public class AirCon implements Receiver {

    @Override
    public void on() {
        System.out.println("AirCon is on");
    }

    @Override
    public void off() {
        System.out.println("AirCon is off");
    }

    @Override
    public int getIndex() {
        return 2;
    }
}
