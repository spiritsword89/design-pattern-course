package com.topedu.Builder;

public class SedanBuilder extends CarBuilder{
    @Override
    protected void createBody() {
        System.out.println("Sedan Body");
    }

    @Override
    protected void createWheels() {
        System.out.println("Sedan Wheel");
    }

    @Override
    protected void createEngine() {
        System.out.println("Sedan Engine");
    }
}
