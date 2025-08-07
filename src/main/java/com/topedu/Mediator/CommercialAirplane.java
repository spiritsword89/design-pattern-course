package com.topedu.Mediator;

public class CommercialAirplane implements Airplane {

    private String name;

    private ControlTower controlTower;

    public CommercialAirplane(String name, ControlTower controlTower) {
        this.name = name;
        this.controlTower = controlTower;
    }

    @Override
    public void requestTakeoff() {
        System.out.println("Commercial Airplane takeoff: " + name);
        controlTower.requestTakeoff(this);
    }

    @Override
    public void receiveMessage(String message) {
        System.out.println("Commercial Airplane received message from the Air Control Tower: " + message);
    }

    @Override
    public String getName() {
        return name;
    }
}
