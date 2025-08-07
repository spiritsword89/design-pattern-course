package com.topedu.Composite;

public class BiologyGroup extends CompanyManager{
    public BiologyGroup(String name, String description) {
        super(name, description);
    }

    @Override
    public void printNameAndDescription() {
        System.out.println(this.getName() + ": " + this.getDescription());
    }
}
