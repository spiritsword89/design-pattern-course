package com.topedu.Flyweight;

public class DisneyCard extends Card{

    public DisneyCard(String cardName) {
        super(cardName);
    }

    @Override
    protected void roll(Dice dice) {
        System.out.println(super.getCardName() + " is rolling the dice and obtain " + dice.roll());
    }
}
