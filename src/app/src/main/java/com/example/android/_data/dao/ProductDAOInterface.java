package com.example.android._data.dao;

import com.example.android._data.model.Product;

import java.util.List;

public interface ProductDAOInterface {
    void saveProduct(Product product);
    List<Product> findAllProducts();
    void deleteAll();
}
