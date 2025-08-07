package com.topedu.Factory.FactoryMethod;

public class PizzaStore {
    public static void main(String[] args) {
        String location = "cal";

        if (location.equalsIgnoreCase("ny")) {
            new NewYorkOrderPizza();
        } else {
            new CaliforniaOrderPizza();
        }
    }
}
