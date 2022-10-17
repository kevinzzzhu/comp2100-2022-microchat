package com.example.android._data.dao;

import com.example.android._data.model.Product;
import com.google.firebase.database.DatabaseReference;


import java.util.ArrayList;
import java.util.List;

public class ProductFireBaseDAO implements ProductDAOInterface {
    private DatabaseReference mDatabase;

    public ProductFireBaseDAO(DatabaseReference mDatabase){

    }

    public void saveProduct(Product product) {

    }

    public List<Product> findAllProducts() {
        List<Product> products = new ArrayList<>(0);

        return products;
    }

    public void deleteAll() {

    }
}
