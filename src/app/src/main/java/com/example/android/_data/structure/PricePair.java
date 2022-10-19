package com.example.android._data.structure;

import com.example.android._data.model.AppleProduct;
import com.example.android._data.model.Product;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class PricePair extends Pair{
    private static Map<Double, List<Product>> priceMap = new HashMap<>();
    private Double price;

    public static List<Product> getProducts(Pair pricePair) {
        return priceMap.get(((PricePair)pricePair).price);
    }

    public PricePair(Product product) {
        super();
        this.price = ((AppleProduct)product).getPrice();
        if (!priceMap.containsKey(this.price)) {
            priceMap.put(this.price,new ArrayList<>());
        }
        priceMap.get(this.price).add(product);
    }

    public PricePair(Double price) {
        super();
        this.price = price;
    }

    @Override
    public int compareTo(Pair o) {
        PricePair pp = (PricePair) o;
        return this.price.compareTo(pp.price);
    }

    @Override
    public String toString() {
        return this.price.toString();
    }
}
