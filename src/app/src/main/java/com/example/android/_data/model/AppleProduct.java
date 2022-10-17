package com.example.android._data.model;

public abstract class AppleProduct implements Product{
    private final static String BRAND = "Apple";
    private String id, modelName, condition, color, publishDate, state;
    private double price;

    public AppleProduct() {
    }

    public AppleProduct(String id, String modelName, String condition, String color, String publishDate, String state, double price) {
        this.id = id;
        this.modelName = modelName;
        this.condition = condition;
        this.color = color;
        this.publishDate = publishDate;
        this.state = state;
        this.price = price;
    }

    @Override
    public String toString() {
        return "id='" + id + '\'' +
                ", modelName='" + modelName + '\'' +
                ", condition='" + condition + '\'' +
                ", color='" + color + '\'' +
                ", publishDate='" + publishDate + '\'' +
                ", state='" + state + '\'' +
                ", price=" + price;
    }
}
