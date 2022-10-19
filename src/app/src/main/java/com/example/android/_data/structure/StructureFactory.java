package com.example.android._data.structure;

import com.example.android._data.model.Product;

import java.util.HashMap;
import java.util.Map;

public class StructureFactory {
    private static Map<String, Product> map = null;

    public static void putProduct(Product product) {
        if (map == null) {
            map = new HashMap<>();
        }
        map.put(product.getId(),product);
    }

    public static Product getProduct(String key) {
        if (map == null) {
            map = new HashMap<>();
        }
        return map.get(key);
    }

    public static Pair createPair(String type, Product product){

        return null;
    }
}
