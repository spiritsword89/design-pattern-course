package com.topedu.Builder;

public class Client {
    public static void main(String[] args) {
        SedanBuilder sedanBuilder = new SedanBuilder();
        CarDirector carDirector = new CarDirector(sedanBuilder);
        carDirector.manufacture();
        System.out.println("===========================================");
        TruckBuilder truckBuilder = new TruckBuilder();
        carDirector.setCarBuilder(truckBuilder);
        carDirector.manufacture();
    }
}
