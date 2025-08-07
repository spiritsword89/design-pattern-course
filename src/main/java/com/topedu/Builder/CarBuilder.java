package com.topedu.Builder;

public abstract class CarBuilder {
    private Car car = new Car();

    protected abstract void createBody();
    protected abstract void createWheels();
    protected abstract void createEngine();

    public Car getCar() {
        return this.car;
    }
}
