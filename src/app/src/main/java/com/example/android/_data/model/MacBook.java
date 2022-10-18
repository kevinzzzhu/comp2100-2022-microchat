package com.example.android._data.model;

import com.google.firebase.database.Exclude;
import com.google.firebase.database.IgnoreExtraProperties;

import java.util.Map;

@IgnoreExtraProperties
public class MacBook extends AppleProduct {
    private int memoryStorage,ram;

    public MacBook() {
    }

    public MacBook(String id, String modelName, String condition, String color, String publishDate, String state, double price, int memoryStorage, int ram) {
        super(id, "macbook", modelName, condition, color, publishDate, state, price);
        this.memoryStorage = memoryStorage;
        this.ram = ram;
    }

    public MacBook(Map<String, Object> map) {
        super("macbook", map);
        this.memoryStorage = Integer.parseInt(String.valueOf(map.get("memoryStorage")));
        this.ram = Integer.parseInt(String.valueOf(map.get("ram")));
    }

    public int getMemoryStorage() {
        return memoryStorage;
    }

    public void setMemoryStorage(int memoryStorage) {
        this.memoryStorage = memoryStorage;
    }

    public int getRam() {
        return ram;
    }

    public void setRam(int ram) {
        this.ram = ram;
    }

    @Override
    public String toString() {
        return super.toString() +
                ", memoryStorage=" + memoryStorage +
                ", ram=" + ram;
    }

    @Exclude
    public Map<String, Object> toMap() {
        Map<String, Object> result = super.toMap();
        result.put("memoryStorage", memoryStorage);
        result.put("ram", ram);
        return result;
    }
}
