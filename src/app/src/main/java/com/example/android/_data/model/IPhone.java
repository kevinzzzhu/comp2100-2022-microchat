package com.example.android._data.model;

import com.google.firebase.database.Exclude;
import com.google.firebase.database.IgnoreExtraProperties;

import java.util.Map;

@IgnoreExtraProperties
public class IPhone extends AppleProduct {
    private String sizeName;

    public IPhone() {
    }

    public IPhone(String id, String modelName, String condition, String color, String publishDate, String state, double price, String sizeName) {
        super(id, "iphone", modelName, condition, color, publishDate, state, price);
        this.sizeName = sizeName;
    }

    public IPhone(Map<String, Object> map) {
        super("iphone", map);
        this.sizeName = String.valueOf(map.get("sizeName"));
    }

    public String getSizeName() {
        return sizeName;
    }

    public void setSizeName(String sizeName) {
        this.sizeName = sizeName;
    }

    @Override
    public String toString() {
        return super.toString()+", sizeName='" + sizeName + '\'';
    }

    @Exclude
    public Map<String, Object> toMap() {
        Map<String, Object> result = super.toMap();
        result.put("sizeName", sizeName);
        return result;
    }
}
