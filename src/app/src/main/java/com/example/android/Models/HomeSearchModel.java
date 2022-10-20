package com.example.android.Models;

import com.example.android.R;
import com.example.android._data.model.AppleProduct;
import com.example.android._data.model.Product;

import java.util.HashMap;
import java.util.Map;

public class HomeSearchModel {
    static Map<String,Integer> map;
    static {
        map = new HashMap<>();
        map.put("iphone", R.drawable.iphone);
        map.put("ipad",R.drawable.ipad);
        map.put("macbook",R.drawable.macbook);
    }
    private String title;
    private String details;
    private String price;
    private int image;
    private AppleProduct product;

    public HomeSearchModel(String title, String details, String price, int image) {
        this.title = title;
        this.details = details;
        this.price = price;
        this.image = image;
    }

    public HomeSearchModel(AppleProduct ap) {
        this(ap.getModelName(),ap.getColor()+", "+ap.getCondition(),"AU $"+ap.getPrice(),map.get(ap.getType()));
        this.product = ap;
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

    public AppleProduct getProduct() {
        return product;
    }
}
