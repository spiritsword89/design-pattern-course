package com.topedu.InterfaceSegregation;

public class Demo2 {
}

interface Operation1 {
    void op1();
    void op5();
}

interface Operation2 {
    void op2();
    void op3();
    void op4();
}

class BB implements Operation1 {

    @Override
    public void op1() {
        System.out.println("BB runs op1");
    }

    @Override
    public void op5() {
        System.out.println("BB runs op5");
    }
}

class DD implements Operation2 {

    @Override
    public void op2() {
        System.out.println("DD runs op2");
    }

    @Override
    public void op3() {
        System.out.println("DD runs op3");
    }

    @Override
    public void op4() {
        System.out.println("DD runs op4");
    }
}

class AA {
    public void useB1(Operation1 operation1){
        operation1.op1();
    }

    public void useB5(Operation1 operation1) {
        operation1.op5();
    }
}

class CC {
    public void useD2(Operation2 operation2) {
        operation2.op2();
    }

    public void useD3(Operation2 operation2) {
        operation2.op3();
    }

    public void useD4(Operation2 operation2) {
        operation2.op4();
    }
}