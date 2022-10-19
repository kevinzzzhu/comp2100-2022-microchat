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

    public Order() {
    }

    public Order(String userId) {
        this.id = "";
        this.userId = userId;
        this.state = "Processing";
        this.orderedProducts = new ArrayList<>(0);
    }

    public Order(String id, String userId, String state, List<String> orderedProducts) {
        this.id = id;
        this.userId = userId;
        this.state = state;
        this.orderedProducts = orderedProducts;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public String getState() {
        return state;
    }

    public void setState(String state) {
        this.state = state;
    }

    public List<String> getOrderedProducts() {
        return orderedProducts;
    }

    public void setOrderedProducts(List<String> orderedProducts) {
        this.orderedProducts = orderedProducts;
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

    @Override
    public String toString() {
        return "Order{" +
                "id='" + id + '\'' +
                ", userId='" + userId + '\'' +
                ", state='" + state + '\'' +
                ", orderedProducts=" + orderedProducts +
                '}';
    }
}
