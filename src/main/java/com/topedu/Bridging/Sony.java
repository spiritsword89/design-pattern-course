package com.topedu.Bridging;

public class Sony implements Brand{
    @Override
    public void open() {
        System.out.println("Sony opened");
    }

    @Override
    public void call() {
        System.out.println("Sony call");
    }

    @Override
    public void close() {
        System.out.println("Sony closed");
    }
}
