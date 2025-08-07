package com.topedu.Composite;

public class ChemistryGroup extends CompanyManager {
    public ChemistryGroup(String name, String description) {
        super(name, description);
    }

    @Override
    public void printNameAndDescription() {
        System.out.println(this.getName() + ": " + this.getDescription());
    }
}
