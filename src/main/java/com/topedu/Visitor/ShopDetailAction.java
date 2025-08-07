package com.topedu.Visitor;

/**
 *  This subclass is a visitor class which access to the book and the computer and do the work for them
 *  For example, it is responsible to print out the discount details of the book in the cart
 *  and it also prints the computer hardware details
 */
public class ShopDetailAction implements Action {
    @Override
    public void process(Book book) {
        System.out.println("The Book: " + book.getTitle() + "is written by " + book.getAuthor());
        System.out.println("Price: $" + book.getPrice());
        System.out.println("Discount: " + book.getDiscount() + "%");
        float i = 1- (book.getDiscount().floatValue() / 100);

        System.out.println("After discount: $" + i * book.getPrice());
    }

    @Override
    public void process(Computer computer) {
        System.out.println("Computer Details: ");
        System.out.println("CPU: " + computer.getCpu());
    }
}
