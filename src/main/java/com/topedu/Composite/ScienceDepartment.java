package com.topedu.Composite;

import java.util.ArrayList;
import java.util.List;

public class ScienceDepartment extends CompanyManager{

    private List<CompanyManagement> managements = new ArrayList<>();

    public ScienceDepartment(String name, String description) {
        super(name, description);
    }

    @Override
    public void printNameAndDescription() {
        System.out.println("====================" + super.getName() + " - " + super.getDescription() + "======================" );

        for(CompanyManagement management : managements) {
            management.printNameAndDescription();
        }
    }

    @Override
    public void add(CompanyManagement companyManagement) {
        this.managements.add(companyManagement);
    }

    @Override
    public void remove(CompanyManagement companyManagement) {
        this.managements.remove(companyManagement);
    }
}
