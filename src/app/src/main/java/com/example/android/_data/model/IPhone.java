package com.example.android._data.model;

import com.example.android._data.model.AppleProduct;

public class IPhone extends AppleProduct {
    private String sizeName;

    public IPhone() {
    }

    public IPhone(String id, String modelName, String condition, String color, String publishDate, String state, double price, String sizeName) {
        super(id, modelName, condition, color, publishDate, state, price);
        this.sizeName = sizeName;
    }

    @Override
    public String toString() {
        return super.toString()+", sizeName='" + sizeName + '\'';
    }
}
