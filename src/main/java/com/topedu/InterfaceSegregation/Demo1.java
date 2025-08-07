package com.topedu.InterfaceSegregation;

public class Demo1 {
}

interface Operation {
    void op1();
    void op2();
    void op3();
    void op4();
    void op5();
}

// Both classes B and D implemented the interface Operation
class B implements Operation {

    @Override
    public void op1() {
        System.out.println("B op1");
    }

    @Override
    public void op2() {
        System.out.println("B op2");
    }

    @Override
    public void op3() {
        System.out.println("B op3");
    }

    @Override
    public void op4() {
        System.out.println("B op4");
    }

    @Override
    public void op5() {
        System.out.println("B op5");
    }
}

class D implements Operation {

    @Override
    public void op1() {
        System.out.println("D op1");
    }

    @Override
    public void op2() {
        System.out.println("D op2");
    }

    @Override
    public void op3() {
        System.out.println("D op3");
    }

    @Override
    public void op4() {
        System.out.println("D op4");
    }

    @Override
    public void op5() {
        System.out.println("D op5");
    }
}

// A depends on B through interface Operation
// A used op1 and op5 methods in B
// That means the methods op2, op3, op4 implemented in A are redundant
// Violated Interface Segregation rule
class A {
    // The operation in the parameter is an instance of B
    public void useB1(Operation operation) {
        operation.op1();
    }

    public void useB5(Operation operation) {
        operation.op5();
    }
}

// C depends on D through interface Operation
// C used op2, op3 and op4 methods in D
// That means the methods op1 and op5 implemented in D are redundant
// Violated Interface Segregation rule
class C {
    public void useD2(Operation operation) {
        operation.op2();
    }

    public void useD3(Operation operation) {
        operation.op3();
    }

    public void useD4(Operation operation) {
        operation.op4();
    }
}