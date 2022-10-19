package com.example.android._data.dao;

import androidx.annotation.NonNull;

import com.example.android._data.model.Product;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ProductFireBaseDAO{
    private static DatabaseReference mDatabase = FirebaseDatabase.getInstance().getReference();
    private static List<Product> products = new ArrayList<>(0);

//    public ProductFireBaseDAO(DatabaseReference mDatabase) {
//        this.mDatabase=mDatabase;
//    }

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

    public List<Product> findAllProducts(RunListener listener) {
        mDatabase.child("products").get().addOnCompleteListener(new OnCompleteListener<DataSnapshot>() {
            @Override
            public void onComplete(@NonNull Task<DataSnapshot> task) {
                listener.run(task);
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
