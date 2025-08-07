package com.topedu.Decorator;

public class SugarDecorator extends DrinkDecorator{
    public SugarDecorator(Drink drink) {
        super(drink);
        setName("Sugar");
        setPrice(0.1f);
    }
}
