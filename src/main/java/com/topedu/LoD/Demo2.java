package com.topedu.LoD;

public class Demo2 {
}

class AA {
    BB b;

    public void doSomething() {
        b.performTask();//Violated Law of Demeter
    }
}

class BB {
    CC c;

    public void performTask() {
        c.performTask();
    }
}

class CC {
    public void performTask() {
        System.out.println("Perform Task");
    }
}