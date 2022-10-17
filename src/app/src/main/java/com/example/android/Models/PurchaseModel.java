package com.example.android.Models;

public class PurchaseModel {
    private String title;
    private String date;
    private String status;
    private int image;

    public PurchaseModel(String title, String date, String status, int image) {
        this.title = title;
        this.date = date;
        this.status = status;
        this.image = image;
    }

    public String getTitle() {
        return title;
    }

    public String getDate() {
        return date;
    }

    public String getStatus() {
        return status;
    }

    public int getImage() {
        return image;
    }
}
