package com.topedu.Decorator;

public class SoyDecorator extends DrinkDecorator{
    public SoyDecorator(Drink drink) {
        super(drink);
        setPrice(0.5f);
        setName("Soy add-on");
    }
}
