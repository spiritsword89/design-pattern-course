package com.topedu.Iterator;

import java.util.Iterator;

public interface Department<T> {
    String getName();
    void addElement(T element);
    Iterator<T> createIterator();
}
