package com.example.android._data.dao;

import com.example.android._data.model.Product;

import java.util.List;

public class ProductCSVFileDAO implements ProductDaoInterface {
    public static void main(String[] args) {
        System.out.println("hello");
    }

    @Override
    public Product createProduct(String type, String productInfo) {
        return ProductFactory.createProduct(type, productInfo);
    }

    @Override
    public List<Product> findAllProducts() {
//        List<Product> products = new ArrayList<>(0);
////
////        BufferedReader reader = null;
////        AssetManager assetManager = ((Context) source).getAssets();
////        try {
////            reader = new BufferedReader(new InputStreamReader(assetManager.open("_data.csv"), StandardCharsets.UTF_8));
////            String line;
////            reader.readLine();
////            while ((line = reader.readLine()) != null) {
////                String[] list = line.split(",",2);
////                products.add(createProduct(list[0],list[1]));
////            }
////        } catch (IOException e) {
////            e.printStackTrace();
////        } finally {
////
////        }
////        return products;
        return null;
    }

    @Override
    public void deleteAll() {

    }
}
