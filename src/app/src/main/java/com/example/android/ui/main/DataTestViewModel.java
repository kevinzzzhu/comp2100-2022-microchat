package com.example.android.ui.main;

import android.content.Context;

import androidx.lifecycle.ViewModel;

import com.example.android._data.dao.ProductCSVFileDAO;
import com.example.android._data.model.Product;

import java.util.List;

public class DataTestViewModel extends ViewModel {
    private List<Product> products;

    public DataTestViewModel() {
        ProductCSVFileDAO dao = new ProductCSVFileDAO();
        products = dao.findAllProducts();
    }

    public List<Product> getProducts() {
        return products;
    }

    public void setProducts(List<Product> products) {
        this.products = products;
    }
}