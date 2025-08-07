package com.topedu.Composite;

public abstract class CompanyManager implements CompanyManagement {

    private String name;
    private String description;

    public CompanyManager(String name, String description) {
        this.name = name;
        this.description = description;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    @Override
    public void add(CompanyManagement companyManagement) {
        throw new UnsupportedOperationException();
    }

    @Override
    public void remove(CompanyManagement companyManagement) {
        throw new UnsupportedOperationException();
    }
}
