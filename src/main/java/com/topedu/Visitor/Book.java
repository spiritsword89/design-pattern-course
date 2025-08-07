package com.topedu.Visitor;

import java.util.Date;

public class Book implements Element{

    private String title;
    private String author;
    private Float price;
    private Integer discount;
    private Date publish;

    public Book(String title, String author, Float price, Integer discount, Date publish) {
        this.title = title;
        this.author = author;
        this.price = price;
        this.discount = discount;
        this.publish = publish;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public Float getPrice() {
        return price;
    }

    public void setPrice(Float price) {
        this.price = price;
    }

    public Integer getDiscount() {
        return discount;
    }

    public void setDiscount(Integer discount) {
        this.discount = discount;
    }

    public Date getPublish() {
        return publish;
    }

    public void setPublish(Date publish) {
        this.publish = publish;
    }

    @Override
    public void accept(Action action) {
        action.process(this);
    }
}
