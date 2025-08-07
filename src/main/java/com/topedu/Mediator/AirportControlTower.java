package com.topedu.Mediator;

import java.util.ArrayList;
import java.util.List;

public class AirportControlTower implements ControlTower{

    private List<Airplane> airplanes = new ArrayList<Airplane>();


    @Override
    public void requestTakeoff(Airplane airplane) {
        String message = airplane.getName() + " starts taking off now, all other airplanes must stand by.";

        for(Airplane air: airplanes) {
            if(airplane != air) {
                air.receiveMessage(air.getName() + " is notified: " + message);
            }
        }
    }

    @Override
    public void addAirplane(Airplane airplane) {
        airplanes.add(airplane);
    }
}
