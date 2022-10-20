package com.example.android.Models;

import com.example.android.R;
import com.example.android._data.model.AppleProduct;

import java.util.HashMap;
import java.util.Map;

public class WishListModel {
    static Map<String,Integer> map;
    static {
        map = new HashMap<>();
        map.put("iphone", R.drawable.iphone);
        map.put("ipad",R.drawable.ipad);
        map.put("macbook",R.drawable.macbook);
    }
    private String title;
    private String price;
    private int image;
    private AppleProduct product;

    public WishListModel(String title, String price, int image) {
        this.title = title;
        this.price = price;
        this.image = image;
    }

    public WishListModel(AppleProduct ap) {
        this(ap.getModelName(),Double.toString(ap.getPrice()), map.get(ap.getType()));
        this.product = ap;
    }

    public String getTitle() {
        return title;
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