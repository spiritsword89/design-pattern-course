package com.topedu.Visitor;

public class Computer implements Element{

    private String cpu;
    private String graphicCard;
    private Integer memory;
    private String brand;
    private String model;
    private Float price;

    public Computer(String cpu, String graphicCard, Integer memory, String brand, String model, Float price) {
        this.cpu = cpu;
        this.graphicCard = graphicCard;
        this.memory = memory;
        this.brand = brand;
        this.model = model;
        this.price = price;
    }

    public String getCpu() {
        return cpu;
    }

    public void setCpu(String cpu) {
        this.cpu = cpu;
    }

    public String getGraphicCard() {
        return graphicCard;
    }

    public void setGraphicCard(String graphicCard) {
        this.graphicCard = graphicCard;
    }

    public Integer getMemory() {
        return memory;
    }

    public void setMemory(Integer memory) {
        this.memory = memory;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public Float getPrice() {
        return price;
    }

    public void setPrice(Float price) {
        this.price = price;
    }

    @Override
    public void accept(Action action) {
        action.process(this);
    }
}
