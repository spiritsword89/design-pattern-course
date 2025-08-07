package com.topedu.Decorator;

public class MilkDecorator extends DrinkDecorator{
    public MilkDecorator(Drink drink) {
        super(drink);
        setPrice(1.0f);
        setName("Milk add-on");
    }
}
