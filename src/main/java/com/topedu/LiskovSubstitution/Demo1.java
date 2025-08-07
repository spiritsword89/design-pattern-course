package com.topedu.LiskovSubstitution;

/**
 * The calc function in A override in subclass B
 * This change might have been unintended, but it brings unexpected outcome.
 * Liskov substitution rule specified that we can extract the common methods used in both A and B, and put those methods in a higher class(more abstract)
 */
public class Demo1 {
    public static void main(String[] args) {
        A a = new A();
        int result = a.calc(10, 3);
        System.out.println("10 + 3 = " + result);

        B b = new B();
        int sum = b.sum(10, 3, 2);
        System.out.println("(10 + 3) * 2 = " + sum);
    }
}

class A {
    public int calc(int a, int b) {
        return a + b;
    }

    public void check() {
        System.out.println("checking.....");
    }

    // Suppose there are 20 more methods
}

class B extends A {

    @Override
    public int calc(int a, int b) {
        return a - b;
    }

    public int sum(int a, int b, int c) {
        return calc(a,b) * c;
    }
}