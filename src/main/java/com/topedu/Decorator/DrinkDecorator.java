package com.topedu.Decorator;

public class DrinkDecorator extends Drink{
    private Drink drink;

    public DrinkDecorator(Drink drink) {
        this.drink = drink;
    }

    @Override
    public Float cost() {
        return super.getPrice() + drink.cost();
    }

    @Override
    public String getDescription() {
        return super.getDescription() + " " + getPrice() + " && " + drink.getDescription();
    }
}
