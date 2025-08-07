package com.topedu.Prototype.part3;

// clone() method
// When you clone an object that contains primitive fields, Java copies the values directly.
// When you clone an object containing reference field, the behaviour depends on whether you perform a shallow copy or a deep copy
// In a shallow copy, Java copies the references to the objects, but not the objects themselves
// This means that the original and cloned objects will share references to the same instances,
// which could cause unintended side effects if one of the objects modifies the shared reference.
public class PrototypeTest {
    public static void main(String[] args) throws CloneNotSupportedException {
        Dog susu = new Dog("Susu", 3, "black");
        Dog vovo = new Dog("Vovo", 4, "white");

        susu.setFriend(vovo);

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
