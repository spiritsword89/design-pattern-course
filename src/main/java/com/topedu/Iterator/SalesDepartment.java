package com.topedu.Iterator;

import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

public class SalesDepartment implements Department<Computer> {

    private List<Computer> computers;

    public SalesDepartment() {
        computers = new LinkedList<Computer>();
        computers.add( new Computer("Apple", "Air-1", 1599.00f));
        computers.add( new Computer("Apple", "Pro", 2599.00f));
        computers.add( new Computer("DELL", "XX 8", 1799.00f));
        computers.add( new Computer("HP", "aaa", 3099.00f));
        computers.add( new Computer("Microsoft", "Surface Studio", 4399.00f));
    }

    @Override
    public String getName() {
        return "SALES";
    }

    @Override
    public void addElement(Computer element) {
        computers.add(element);
    }

    @Override
    public Iterator<Computer> createIterator() {
        return new SalesDepartmentIterator(computers);
    }
}
