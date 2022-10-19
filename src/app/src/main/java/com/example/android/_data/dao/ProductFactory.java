package com.example.android._data.dao;

import com.example.android._data.model.IPad;
import com.example.android._data.model.IPhone;
import com.example.android._data.model.MacBook;
import com.example.android._data.model.Product;
import com.google.firebase.database.DataSnapshot;

import java.util.Map;

public class ProductFactory {

    public static Product createProduct(String type, String productInfo, String deli){
        String[] pl = productInfo.split(deli);
        if (type == null || type.isEmpty()) {
            return null;
        } else if ("iphone".equalsIgnoreCase(type)) {
            return new IPhone(pl[0],pl[1],pl[2],pl[3],pl[4],pl[5],Double.parseDouble(pl[6]),pl[7]);
        } else if ("ipad".equalsIgnoreCase(type)) {
            return new IPad(pl[0],pl[1],pl[2],pl[3],pl[4],pl[5],Double.parseDouble(pl[6]),pl[8],Integer.parseInt(pl[9]));
        } else if ("macbook".equalsIgnoreCase(type)){
            return new MacBook(pl[0],pl[1],pl[2],pl[3],pl[4],pl[5],Double.parseDouble(pl[6]),Integer.parseInt(pl[9]),Integer.parseInt(pl[10]));
        }
        return null;
    }

    public static Product createProduct(String type, DataSnapshot snapshot){
        Map<String, Object> map = (Map<String, Object>) snapshot.getValue();
        if (type == null || type.isEmpty()) {
            return null;
        } else if ("iphone".equalsIgnoreCase(type)) {
            return new IPhone(map);
        } else if ("ipad".equalsIgnoreCase(type)) {
            return new IPad(map);
        } else if ("macbook".equalsIgnoreCase(type)){
            return new MacBook(map);
        }
        return null;
    }
}
