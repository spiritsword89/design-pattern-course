package com.topedu.Mediator;

public class MediatorClient {
    public static void main(String[] args) {
        AirportControlTower airportControlTower = new AirportControlTower();
        CommercialAirplane freedom = new CommercialAirplane("Freedom", airportControlTower);
        CommercialAirplane justice = new CommercialAirplane("Justice", airportControlTower);
        CommercialAirplane kk = new CommercialAirplane("KK", airportControlTower);
        CommercialAirplane aa = new CommercialAirplane("AA", airportControlTower);

        airportControlTower.addAirplane(freedom);
        airportControlTower.addAirplane(justice);
        airportControlTower.addAirplane(kk);
        airportControlTower.addAirplane(aa);

        aa.requestTakeoff();
    }
}
