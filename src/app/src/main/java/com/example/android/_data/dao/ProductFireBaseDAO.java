package com.example.android._data.dao;

import android.util.Log;

import androidx.annotation.NonNull;

import com.example.android._data.model.Product;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.ValueEventListener;


import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ProductFireBaseDAO implements ProductDAOInterface {
    private DatabaseReference mDatabase;

    public ProductFireBaseDAO(DatabaseReference mDatabase) {
        this.mDatabase=mDatabase;
    }

    public void addValueEventListener(ValueEventListener productsListener) {
        mDatabase.child("products").addValueEventListener(productsListener);
    }

    public void saveProducts(List<Product> products) {
        for (Product p:products) {
            Map<String, Object> childUpdates = new HashMap<>();
            childUpdates.put("/products/" + p.getType() + "/" + p.getId(), p.toMap());
            mDatabase.updateChildren(childUpdates);
        }
    }

    public void addProduct(Product p) {
        String key = mDatabase.child("products").push().getKey();
        p.setId(key);
        Map<String, Object> childUpdates = new HashMap<>();
        childUpdates.put("/products/" + p.getType() + "/" + p.getId(), p.toMap());
        mDatabase.updateChildren(childUpdates);
    }

    public List<Product> findAllProducts() {
        List<Product> products = new ArrayList<>(0);

        mDatabase.child("products").get().addOnCompleteListener(new OnCompleteListener<DataSnapshot>() {
            @Override
            public void onComplete(@NonNull Task<DataSnapshot> task) {
                if (!task.isSuccessful()) {
//                    Log.e("firebase", "Error getting data", task.getException());
                }
                else {
//                    Log.d("firebase", String.valueOf(task.getResult().getValue()));
                    Map<String, Object> map = (Map<String, Object>)(task.getResult().getValue());

                    for (Map.Entry<String,Object> entry:map.entrySet()) {
                        String type = entry.getKey();
                        System.out.println(entry.getValue());
                        Map<String, Object> m = (HashMap<String, Object>)(entry.getValue());
                        for (Map.Entry<String,Object> e:m.entrySet()) {
                            products.add(ProductFactory.createProduct(type,(Map<String, Object>)(e.getValue())));
                        }
                    }
                }
            }
        });

        return products;
    }

    public void deleteAllProducts() {
        Map<String, Object> childUpdates = new HashMap<>();
        childUpdates.put("/products", null);
        mDatabase.updateChildren(childUpdates);
    }
}
