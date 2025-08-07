package com.topedu.ChainOfResponsibility;

public abstract class SupportHandler {

    SupportHandler nextHandler;

    private String name;

    public SupportHandler(String name) {
        this.name = name;
    }

    public String getName() {
        return this.name;
    }

    public void setNextHandler(SupportHandler nextHandler) {
        this.nextHandler = nextHandler;
    }

    public abstract void process(SupportTask task);
}
