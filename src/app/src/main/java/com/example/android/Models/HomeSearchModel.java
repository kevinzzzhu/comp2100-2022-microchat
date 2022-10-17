package com.example.android.Models;

public class HomeSearchModel {
    private String title;
    private String details;
    private String price;
    private int image;

    public HomeSearchModel(String title, String details, String price, int image) {
        this.title = title;
        this.details = details;
        this.price = price;
        this.image = image;
    }

    public String getTitle() {
        return title;
    }

    public String getDetails() {
        return details;
    }

    public String getPrice() {
        return price;
    }

    public int getImage() {
        return image;
    }
}
