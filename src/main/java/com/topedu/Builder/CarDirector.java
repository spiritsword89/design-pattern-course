package com.topedu.Builder;

public class CarDirector {
    private CarBuilder carBuilder;

    public CarDirector(CarBuilder carBuilder) {
        this.carBuilder = carBuilder;
    }

    public void setCarBuilder(CarBuilder carBuilder) {
        this.carBuilder = carBuilder;
    }

    public Car manufacture() {
        carBuilder.createBody();
        carBuilder.createEngine();
        carBuilder.createWheels();
        return carBuilder.getCar();
    }
}
