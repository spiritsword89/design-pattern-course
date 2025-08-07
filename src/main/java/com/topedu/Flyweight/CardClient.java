package com.topedu.Flyweight;

public class CardClient {
    public static void main(String[] args) {
        CardFactory cardFactory = new CardFactory();

        Card mickey = cardFactory.drawCard("Mickey");

        mickey.roll(new Dice());

        Card minnie = cardFactory.drawCard("Minnie");
        minnie.roll(new Dice());
    }
}
