package com.topedu.Bridging;

public class Samsung implements Brand{
    @Override
    public void open() {
        System.out.println("Samsung Open");
    }

    @Override
    public void call() {
        System.out.println("Samsung Call");
    }

    @Override
    public void close() {
        System.out.println("Samsung Close");
    }
}
