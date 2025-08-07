package com.topedu.Builder;

public class TruckBuilder extends CarBuilder{
    @Override
    protected void createBody() {
        System.out.println("Truck Body");
    }

    @Override
    protected void createWheels() {
        System.out.println("Truck Wheels");
    }

    @Override
    protected void createEngine() {
        System.out.println("Truck Engine");
    }
}
