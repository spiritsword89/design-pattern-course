package com.topedu.ChainOfResponsibility;

public class JuniorStaffSupport extends SupportHandler {
    public JuniorStaffSupport(String name) {
        super(name);
    }

    @Override
    public void process(SupportTask task) {
        if (task.getLevel().equals(1)) {
            System.out.println(super.getName() + " --- "  + "Junior Staff");
        } else {
            nextHandler.process(task);
        }
    }
}
