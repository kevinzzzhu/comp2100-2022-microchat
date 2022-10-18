package com.example.android._data.model;

import com.google.firebase.database.Exclude;
import com.google.firebase.database.IgnoreExtraProperties;

import java.util.Map;

@IgnoreExtraProperties
public class IPad extends AppleProduct {
    private String styleName;
    private int memoryStorage;

    public IPad() {
    }

    public IPad(String id, String modelName, String condition, String color, String publishDate, String state, double price, String styleName, int memoryStorage) {
        super(id, "ipad", modelName, condition, color, publishDate, state, price);
        this.styleName = styleName;
        this.memoryStorage = memoryStorage;
    }

    public IPad(Map<String, Object> map) {
        super("ipad", map);
        this.styleName = String.valueOf(map.get("styleName"));
        this.memoryStorage = Integer.parseInt(String.valueOf(map.get("memoryStorage")));
    }

    public String getStyleName() {
        return styleName;
    }

    public void setStyleName(String styleName) {
        this.styleName = styleName;
    }

    public int getMemoryStorage() {
        return memoryStorage;
    }

    public void setMemoryStorage(int memoryStorage) {
        this.memoryStorage = memoryStorage;
    }

    @Override
    public String toString() {
        return super.toString()+", styleName='" + styleName + '\'' +
                ", memoryStorage=" + memoryStorage;
    }

    @Exclude
    public Map<String, Object> toMap() {
        Map<String, Object> result = super.toMap();
        result.put("styleName", styleName);
        result.put("memoryStorage", memoryStorage);
        return result;
    }
}
