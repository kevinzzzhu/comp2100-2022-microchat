package com.example.android._data.model;

import com.google.firebase.database.Exclude;
import com.google.firebase.database.IgnoreExtraProperties;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@IgnoreExtraProperties
public class Order {
    private String id;
    private String userId;
    private String state;
    private List<String> orderedProducts;

    public Order(String id, String userId, String state) {
        this.id = id;
        this.userId = userId;
        this.state = state;
        this.orderedProducts = new ArrayList<>(0);
    }

    public String getId() {
        return id;
    }

    public void addProduct(Product product){
        orderedProducts.add(product.getId());
    }

    @Exclude
    public Map<String, Object> toMap() {
        HashMap<String, Object> result = new HashMap<>();
        result.put("id", id);
        result.put("userId", userId);
        result.put("state", state);
        result.put("orderedProducts", orderedProducts);
        return result;
    }
}
