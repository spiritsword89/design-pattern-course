package com.topedu.Command;

public class Light implements Receiver{

    @Override
    public void on() {
        System.out.println("Light on");
    }

    @Override
    public void off() {
        System.out.println("Light off");
    }

    @Override
    public int getIndex() {
        return 3;
    }
}
