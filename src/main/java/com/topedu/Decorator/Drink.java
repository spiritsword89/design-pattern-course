package com.topedu.Decorator;

/**
 *  This is defined as Component Interface
 *  Either abstract class or interface can work.
 */
public abstract class Drink {
    private String name;

    private Float price = 0f;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Float getPrice() {
        return price;
    }

    public void setPrice(Float price) {
        this.price = price;
    }

    public String getDescription() {
        return this.name;
    }

    public abstract Float cost();
}
