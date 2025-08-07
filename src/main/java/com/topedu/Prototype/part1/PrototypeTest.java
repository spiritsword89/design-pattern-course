package com.topedu.Prototype.part1;

public class PrototypeTest {
    public static void main(String[] args) {
        Dog susu = new Dog("Susu", 3, "black");
        Dog dog2 = new Dog(susu.getName(), susu.getAge(), susu.getColor());
        Dog dog3 = new Dog(susu.getName(), susu.getAge(), susu.getColor());
        Dog dog4 = new Dog(susu.getName(), susu.getAge(), susu.getColor());
        Dog dog5 = new Dog(susu.getName(), susu.getAge(), susu.getColor());
        Dog dog6 = new Dog(susu.getName(), susu.getAge(), susu.getColor());
        Dog dog7 = new Dog(susu.getName(), susu.getAge(), susu.getColor());
        Dog dog8 = new Dog(susu.getName(), susu.getAge(), susu.getColor());
        Dog dog9 = new Dog(susu.getName(), susu.getAge(), susu.getColor());

    }
}
