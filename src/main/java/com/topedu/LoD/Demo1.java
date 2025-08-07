package com.topedu.LoD;

public class Demo1 {

}


//1. **The object itself**: It can always access its own methods.
//2. **Objects passed as arguments**: Any object that is passed into a method is a "friend."
//3. **Objects created by the object**: Any object that the current object instantiates is also considered a friend.
//4. **The object’s fields**: The current object’s own attributes or fields can be accessed directly.
class A {
    B b;

    public void doSomething() {
        b.getC().performTask(); //Violated Law of Demeter
    }
}

class B {
    C c;

    public C getC() {
        return c;
    }
}

class C {
    public void performTask() {
        System.out.println("Perform Task");
    }
}