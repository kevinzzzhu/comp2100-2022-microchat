package com.example.android._data.dao;

import com.example.android._data.model.Product;

import java.io.InputStreamReader;
import java.util.List;

public interface ProductDaoInterface {
    public Product createProduct(String type, String productInfo);
    public List<Product> findAllProducts(InputStreamReader inputStream);
    public void deleteAll();
}
