package com.topedu.Command;

public class MicroWave implements Receiver{
    @Override
    public void on() {
        System.out.println("MicroWave on");
    }

    @Override
    public void off() {
        System.out.println("MicroWave off");
    }

    @Override
    public int getIndex() {
        return 4;
    }
}
