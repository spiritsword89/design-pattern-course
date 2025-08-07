package com.topedu.Bridging;

public class SlidePhone extends Phone{
    public SlidePhone(Brand brand) {
        super(brand);
    }

    @Override
    protected void open() {
        super.open();
        System.out.println("SlidePhone open");
    }

    @Override
    protected void call() {
        super.call();
        System.out.println("SlidePhone call");
    }

    @Override
    protected void close() {
        super.close();
        System.out.println("SlidePhone close");
    }
}
