package com.topedu.Iterator;

import java.sql.Array;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

public class IteratorClient {
    public static void main(String[] args) {
        ComputerInventoryManager computerInventoryManager = new ComputerInventoryManager();
        Iterator<Computer> it = computerInventoryManager.getComputerIterator("xxxx");

        while(it.hasNext()){
            Computer computer = it.next();
            System.out.println(computer.toString());
        }

        ArrayList<Object> objects = new ArrayList<>();
        Iterator<Object> iterator = objects.iterator();

        Map<String, String> map = new HashMap<>();
        map.entrySet().iterator();

    }
}
