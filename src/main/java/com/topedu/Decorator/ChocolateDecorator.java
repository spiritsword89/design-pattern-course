package com.topedu.Decorator;

public class ChocolateDecorator extends DrinkDecorator{

    public ChocolateDecorator(Drink drink) {
        super(drink);
        setPrice(2.0f);
        setName("Chocolate add-on");
    }
}
