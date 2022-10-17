package com.example.android._data.model;

import com.example.android._data.model.AppleProduct;

public class IPad extends AppleProduct {
    private String styleName;
    private int memoryStorage;

    public IPad() {
    }

    public IPad(String id, String modelName, String condition, String color, String publishDate, String state, double price, String styleName, int memoryStorage) {
        super(id, modelName, condition, color, publishDate, state, price);
        this.styleName = styleName;
        this.memoryStorage = memoryStorage;
    }

    @Override
    public String toString() {
        return super.toString()+", styleName='" + styleName + '\'' +
                ", memoryStorage=" + memoryStorage;
    }
}
