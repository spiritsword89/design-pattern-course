package com.topedu.Factory.SimpleFactory;

public class SimpleFactory {

    public Pizza createPizza(String orderType) {
        Pizza pizza = null;

        System.out.println("Using simple factory mode");

        if(orderType.equalsIgnoreCase("cheese")) {
            pizza =  new CheesePizza();
            pizza.setName("Cheese Pizza");
        } else if (orderType.equalsIgnoreCase("classic")) {
            pizza = new ClassicPizza();
            pizza.setName("Classic Pizza");

        } else if (orderType.equalsIgnoreCase("pepper")) {
            pizza =  new PepperPizza();
            pizza.setName("Pepper Pizza");
        }

        return pizza;
    }
}
