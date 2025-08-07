package com.topedu.Iterator;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

public class ComputerInventoryManager {
    private Map<String, Department<Computer>> departments;

    public ComputerInventoryManager() {
        departments = new HashMap<>();
        ITDepartment itDepartment = new ITDepartment();
        departments.put(itDepartment.getName(), itDepartment);

        SalesDepartment salesDepartment = new SalesDepartment();
        departments.put(salesDepartment.getName(), salesDepartment);
    }

    public Iterator<Computer> getComputerIterator(String departmentName) {
        if(!departments.containsKey(departmentName)) {
            throw new UnsupportedOperationException("No Such Department");
        }

        return departments.get(departmentName).createIterator();
    }
}
