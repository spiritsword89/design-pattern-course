package com.topedu.Visitor;

public interface Action {
    void process(Book book);
    void process(Computer computer);
}
