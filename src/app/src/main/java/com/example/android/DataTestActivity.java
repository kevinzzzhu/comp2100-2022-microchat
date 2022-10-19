package com.example.android;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.widget.TextView;

import com.example.android._data.dao.ProductCSVFileDAO;
import com.example.android._data.dao.ProductFactory;
import com.example.android._data.dao.ProductFireBaseDAO;
import com.example.android._data.model.Product;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class DataTestActivity extends AppCompatActivity {
    private List<Product> products;
    private String res;
    private TextView dataTestView;
    private DatabaseReference mDatabase;
    private ProductFireBaseDAO fireBaseDAO;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_data_test);

        dataTestView = findViewById(R.id.dataTextView);

        mDatabase = FirebaseDatabase.getInstance().getReference();
        fireBaseDAO = new ProductFireBaseDAO(mDatabase);

        readFromFile();
        deleteAllProductsFireBase();
//        saveAllProductsFireBase();
        addAllProductsFireBase();
        bindAllProductsFireBase();
    }

    public void readFromFile() {
        try {
            String fileName = "comp2100data.csv";
            InputStreamReader inputStream = new InputStreamReader(getAssets().open(fileName), StandardCharsets.UTF_8);
            ProductCSVFileDAO fileDAO = new ProductCSVFileDAO(inputStream);
            products = fileDAO.findAllProducts();
            res = "read " + products.size() + " products from "+fileName;
            dataTestView.setText(res);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void deleteAllProductsFireBase() {
        fireBaseDAO.deleteAllProducts();
        res+="\n\ndeleted all products from firebase completed.";
    }

    public void saveAllProductsFireBase() {
        fireBaseDAO.saveProducts(products);
        res+="\n\nsave all products from firebase completed.";
    }

    public void findAllProductsFireBase() {
        products = fireBaseDAO.findAllProducts();
        res+="\n\nfind all products from firebase completed.";
    }

    public void addAllProductsFireBase() {
        for (Product p:products) {
            fireBaseDAO.addProduct(p);
        }
        res+="\n\nadd all products from firebase completed.";
    }

    public void bindAllProductsFireBase() {
        // bind product data
        ValueEventListener productsListener = new ValueEventListener() {
            @Override
            public void onDataChange(DataSnapshot dataSnapshot) {
                Map<String, Object> map = (Map<String, Object>)(dataSnapshot.getValue());
                res="product updated.";
                for (Map.Entry<String,Object> entry:map.entrySet()) {
                    String type = entry.getKey();
                    System.out.println(entry.getValue());
                    Map<String, Object> m = (HashMap<String, Object>)(entry.getValue());
                    for (Map.Entry<String,Object> e:m.entrySet()) {
                        Product p = ProductFactory.createProduct(type,(Map<String, Object>)(e.getValue()));
                        res+=("\n\n"+p.toString()); // for test
                    }
                }

                dataTestView.setText(res); // for test
            }

            @Override
            public void onCancelled(DatabaseError databaseError) {}
        };

        fireBaseDAO.addValueEventListener(productsListener);
    }

}