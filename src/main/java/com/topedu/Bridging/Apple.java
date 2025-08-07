package com.topedu.Bridging;

public class Apple implements Brand{
    @Override
    public void open() {
        System.out.println("Apple is open");
    }

    @Override
    public void call() {
        System.out.println("Apple is calling");
    }

    @Override
    public void close() {
        System.out.println("Apple is closed");
    }
}
