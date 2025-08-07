package com.topedu.Visitor;

public class DataProcessAction implements Action {
    @Override
    public void process(Book book) {
        System.out.println("Persist into DB: " + book.getTitle());
    }

    @Override
    public void process(Computer computer) {
        System.out.println("Persist into DB: " + computer.getBrand());
    }
}
