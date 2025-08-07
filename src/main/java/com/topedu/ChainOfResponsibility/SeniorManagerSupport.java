package com.topedu.ChainOfResponsibility;

public class SeniorManagerSupport extends SupportHandler {
    public SeniorManagerSupport(String name) {
        super(name);
    }

    @Override
    public void process(SupportTask task) {
        if(task.getLevel().equals(2)) {
            System.out.println(super.getName() + " --- " + "Senior Manager");
        } else {
            nextHandler.process(task);
        }
    }
}
