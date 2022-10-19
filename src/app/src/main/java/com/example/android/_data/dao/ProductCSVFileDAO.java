package com.example.android._data.dao;

import com.example.android._data.model.Product;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;

public class ProductCSVFileDAO implements ProductDAOInterface{
    private final static String DELI = "\t|,";
    private InputStreamReader inputStream;

    public ProductCSVFileDAO(InputStreamReader inputStream){
        this.inputStream = inputStream;
    }

    public void saveProducts(List<Product> products) {

    }

    public List<Product> findAllProducts() {
        List<Product> products = new ArrayList<>(0);

        BufferedReader reader = null;
        try {
            reader = new BufferedReader(inputStream);
            String line;
            reader.readLine();
            while ((line = reader.readLine()) != null) {
                String[] list = line.split(DELI,2);

                products.add(ProductFactory.createProduct(list[0], list[1], DELI));
            }
        } catch (IOException e) {
            e.printStackTrace();
        } finally {

        }
        return products;
    }

    public void deleteAllProducts() {

    }
}
