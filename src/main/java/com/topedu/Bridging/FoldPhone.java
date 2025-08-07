package com.topedu.Bridging;

public class FoldPhone extends Phone{

    public FoldPhone(Brand brand) {
        super(brand);
    }

    @Override
    protected void open() {
        super.open();
        System.out.println("Fold Phone opened");
    }

    @Override
    protected void call() {
        super.call();
        System.out.println("Fold Phone is calling");
    }

    @Override
    protected void close() {
        super.close();
        System.out.println("Fold Phone closed");
    }
}
