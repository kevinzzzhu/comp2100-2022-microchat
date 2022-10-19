package com.example.android._data.model;

import com.google.firebase.database.Exclude;
import com.google.firebase.database.IgnoreExtraProperties;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@IgnoreExtraProperties
public class User {
    private String id;
    private String name;
    private List<String> wishList;
    private List<String> orderList;

    public User(String id, String name) {
        this.id = id;
        this.name = name;
        this.wishList = new ArrayList<>(0);
        this.orderList = new ArrayList<>(0);
    }

    public void addWishProduct(Product product) {
        this.wishList.add(product.getId());
    }

    public void addOrder(Order order) {
        this.orderList.add(order.getId());
    }

    @Exclude
    public Map<String, Object> toMap() {
        HashMap<String, Object> result = new HashMap<>();
        result.put("id", id);
        result.put("name", name);
        result.put("wishList", wishList);
        result.put("orderList", orderList);
        return result;
    }
}
