package com.example.android._data.dao;

import com.example.android._data.model.Product;

import java.util.List;

public interface ProductDAOInterface {
    void saveProducts(List<Product> products);
    List<Product> findAllProducts();
    void deleteAllProducts();
}
