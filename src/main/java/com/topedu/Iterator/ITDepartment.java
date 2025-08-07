package com.topedu.Iterator;

import java.util.Iterator;

public class ITDepartment implements Department<Computer> {

    private Computer[] computers;

    public ITDepartment() {
        computers = new Computer[5];
        computers[0] = new Computer("Apple", "Air-1", 1599.00f);
        computers[1] = new Computer("Apple", "Pro", 2599.00f);
        computers[2] = new Computer("Microsoft", "Surface 8", 1399.00f);
        computers[3] = new Computer("Microsoft", "Surface Book", 3399.00f);
        computers[4] = new Computer("Microsoft", "Surface Studio", 4399.00f);
    }

    @Override
    public String getName() {
        return "IT";
    }

    @Override
    public void addElement(Computer element) {
        Computer[] newComputerArray = new Computer[computers.length + 1];
        System.arraycopy(computers, 0, newComputerArray, 0, computers.length);
        newComputerArray[computers.length] = element;
        computers = newComputerArray;
    }

    @Override
    public Iterator<Computer> createIterator() {
        return new ITDepartmentIterator(computers);
    }
}
