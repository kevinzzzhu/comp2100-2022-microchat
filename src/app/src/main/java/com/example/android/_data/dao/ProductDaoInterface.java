package com.example.android._data.dao;

import com.example.android._data.model.Product;

import java.util.List;

public interface ProductDaoInterface {
    public Product createProduct(String type, String productInfo);
    public List<Product> findAllProducts();
    public void deleteAll();
}
