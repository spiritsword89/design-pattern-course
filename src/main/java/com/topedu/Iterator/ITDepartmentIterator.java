package com.topedu.Iterator;

import java.util.Iterator;

public class ITDepartmentIterator implements Iterator<Computer> {

    private Computer[] computers;
    private int position = 0;

    public ITDepartmentIterator(Computer[] computers) {
        this.computers = computers;
    }

    @Override
    public boolean hasNext() {
        return position < computers.length && computers[position] != null;
    }

    @Override
    public Computer next() {
        return computers[position++];
    }
}
