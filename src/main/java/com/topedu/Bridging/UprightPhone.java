package com.topedu.Bridging;

public class UprightPhone extends Phone{
    public UprightPhone(Brand brand) {
        super(brand);
    }

    @Override
    protected void open() {
        super.open();
        System.out.println("UprightPhone opened");
    }

    @Override
    protected void call() {
        super.call();
        System.out.println("UprightPhone called");
    }

    @Override
    protected void close() {
        super.close();
        System.out.println("UprightPhone closed");
    }
}
