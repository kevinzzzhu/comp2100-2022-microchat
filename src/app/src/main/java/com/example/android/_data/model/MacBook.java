package com.example.android._data.model;

import com.example.android._data.model.AppleProduct;

public class MacBook extends AppleProduct {
    private int memoryStorage,ram;

    public MacBook() {
    }

    public MacBook(String id, String modelName, String condition, String color, String publishDate, String state, double price, int memoryStorage, int ram) {
        super(id, modelName, condition, color, publishDate, state, price);
        this.memoryStorage = memoryStorage;
        this.ram = ram;
    }

    @Override
    public String toString() {
        return super.toString() +
                ", memoryStorage=" + memoryStorage +
                ", ram=" + ram;
    }
}
