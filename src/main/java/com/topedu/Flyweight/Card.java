package com.topedu.Flyweight;

public abstract class Card {
    private String cardName;

    public Card(String cardName) {
        this.cardName = cardName;
    }

    public String getCardName() {
        return cardName;
    }

    public void setCardName(String cardName) {
        this.cardName = cardName;
    }

    protected abstract void roll(Dice dice);
}
