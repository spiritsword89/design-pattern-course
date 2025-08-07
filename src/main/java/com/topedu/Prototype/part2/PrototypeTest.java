package com.topedu.Prototype.part2;


public class PrototypeTest {
    public static void main(String[] args) throws CloneNotSupportedException {
        Dog susu = new Dog("Susu", 3, "black");
        Dog clone = (Dog) susu.clone();
        Dog clone2 = (Dog) susu.clone();
        Dog clone3 = (Dog) susu.clone();
        Dog clone4 = (Dog) susu.clone();

        System.out.println(clone);
        System.out.println(clone2);
        System.out.println(clone3);
        System.out.println(clone4);
    }
}
