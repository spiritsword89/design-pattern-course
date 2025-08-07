package com.topedu.Factory.FactoryMethod;

public class NewYorkOrderPizza extends OrderPizza{
    @Override
    protected Pizza createPizza(String orderType) {
        Pizza pizza = null;
        if(orderType.equalsIgnoreCase("cheese")) {
            pizza = new NewYorkCheesePizza();
        } else if (orderType.equalsIgnoreCase("classic")) {
            pizza = new NewYorkClassicPizza();
        }
        return pizza;
    }
}
