package com.topedu.Iterator;

import java.util.Iterator;
import java.util.List;

public class SalesDepartmentIterator implements Iterator<Computer> {

    private List<Computer> computerList;
    private int index = 0;

    public SalesDepartmentIterator(List<Computer> computerList) {
        this.computerList = computerList;
    }

    @Override
    public boolean hasNext() {
        return !computerList.isEmpty() && index < computerList.size() && computerList.get(index) != null;
    }

    @Override
    public Computer next() {
        return computerList.get(index++);
    }
}
