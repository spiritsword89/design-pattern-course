package com.topedu.Composite;

public class PhysicsGroup extends CompanyManager{

    public PhysicsGroup(String name, String description) {
        super(name, description);
    }

    @Override
    public void printNameAndDescription() {
        System.out.println(this.getName() + ": " + this.getDescription());
    }
}
