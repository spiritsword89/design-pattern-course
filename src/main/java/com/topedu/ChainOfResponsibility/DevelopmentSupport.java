package com.topedu.ChainOfResponsibility;

public class DevelopmentSupport extends SupportHandler {
    public DevelopmentSupport(String name) {
        super(name);
    }

    @Override
    public void process(SupportTask task) {
        if (task.getLevel().equals(3)) {
            System.out.println(super.getName() + " --- " + "Development Support");
        } else {
            if (nextHandler != null) {
                nextHandler.process(task);
            }
        }
    }
}
