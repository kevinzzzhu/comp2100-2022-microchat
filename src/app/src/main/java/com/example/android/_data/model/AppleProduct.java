package com.example.android._data.model;

import com.google.firebase.database.Exclude;
import com.google.firebase.database.IgnoreExtraProperties;

import java.util.Map;

@IgnoreExtraProperties
public abstract class AppleProduct extends Product{
    private final static String BRAND = "Apple";
    private String modelName, condition, color, publishDate, state;
    private double price;

    public AppleProduct() {
        super();
    }

    public AppleProduct(String id, String type, String modelName, String condition, String color, String publishDate, String state, double price) {
        super(id, type);
        this.modelName = modelName;
        this.condition = condition;
        this.color = color;
        this.publishDate = publishDate;
        this.state = state;
        this.price = price;
    }

    public AppleProduct(String type, Map<String, Object> map) {
        super(String.valueOf(map.get("id")),type);
        this.modelName = String.valueOf(map.get("modelName"));
        this.condition = String.valueOf(map.get("condition"));
        this.color = String.valueOf(map.get("color"));
        this.publishDate = String.valueOf(map.get("publishDate"));
        this.state = String.valueOf(map.get("state"));
        this.price = Double.parseDouble(String.valueOf(map.get("price")));
    }

    @Override
    public String toString() {
        return super.toString() +
                ", modelName='" + modelName + '\'' +
                ", condition='" + condition + '\'' +
                ", color='" + color + '\'' +
                ", publishDate='" + publishDate + '\'' +
                ", state='" + state + '\'' +
                ", price=" + price;
    }

    @Exclude
    public Map<String, Object> toMap() {
        Map<String, Object> result = super.toMap();
        result.put("modelName", modelName);
        result.put("condition", condition);
        result.put("color", color);
        result.put("publishDate", publishDate);
        result.put("state", state);
        result.put("price", price);
        return result;
    }
}
