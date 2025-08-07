package com.topedu.Decorator;

public class DecoratorTest {
    public static void main(String[] args) {
        Expresso expresso = new Expresso();
        SugarDecorator outcome = new SugarDecorator(expresso);

        System.out.println("Item: " + outcome.getDescription());
        System.out.println("Total cost: " + outcome.cost());
    }
}
