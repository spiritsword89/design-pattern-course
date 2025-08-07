package com.topedu.Flyweight;

public class Dice {

    public Integer roll() {
        return (int)(Math.random() * 6) + 1;
    }
}
