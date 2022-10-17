package com.example.android;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.widget.TextView;

import com.example.android._data.dao.ProductCSVFileDAO;
import com.example.android._data.dao.ProductFireBaseDAO;
import com.example.android._data.model.Product;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.nio.charset.StandardCharsets;
import java.util.List;

public class DataTestActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_data_test);

        TextView dataTestView = findViewById(R.id.dataTextView);

        try {
            InputStreamReader inputStream = new InputStreamReader(getAssets().open("_data.csv"), StandardCharsets.UTF_8);
            ProductCSVFileDAO fileDAO = new ProductCSVFileDAO(inputStream);
            List<Product> products = fileDAO.findAllProducts();

            String res = "read " + products.size() + " products from _data.csv";
//            for (Product p:products) {
//                res+=(p.toString()+"\n\n");
//            }

            DatabaseReference mDatabase = FirebaseDatabase.getInstance().getReference();
            ProductFireBaseDAO fireBaseDAO = new ProductFireBaseDAO(mDatabase);

            fireBaseDAO.saveProducts(products);
            res+="\n\nsave all products to firebase completed.";

//            fireBaseDAO.deleteAllProducts();
//            res+="\n\ndeleted all products from firebase completed.";

            dataTestView.setText(res);

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}