package com.example.android._data.dao;

import com.example.android._data.model.Product;
import com.google.firebase.database.DatabaseReference;


import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ProductFireBaseDAO implements ProductDAOInterface {
    private DatabaseReference mDatabase;

    public ProductFireBaseDAO(DatabaseReference mDatabase){
        this.mDatabase=mDatabase;
    }

    public void saveProducts(List<Product> products) {
        for (Product p:products) {
            Map<String, Object> childUpdates = new HashMap<>();
            childUpdates.put("/products/" + p.getId(), p.toMap());
            mDatabase.updateChildren(childUpdates);
        }
    }

    public void addProduct(Product p) {
        String key = mDatabase.child("products").push().getKey();
        p.setId(key);
        Map<String, Object> childUpdates = new HashMap<>();
        childUpdates.put("/products/" + p.getId(), p.toMap());
        mDatabase.updateChildren(childUpdates);
    }

    public List<Product> findAllProducts() {
        List<Product> products = new ArrayList<>(0);



        return products;
    }

    public void deleteAllProducts() {
        Map<String, Object> childUpdates = new HashMap<>();
        childUpdates.put("/products", null);
        mDatabase.updateChildren(childUpdates);
    }
}
