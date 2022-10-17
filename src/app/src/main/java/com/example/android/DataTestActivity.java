package com.example.android;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.widget.TextView;

import com.example.android._data.dao.ProductCSVFileDAO;
import com.example.android._data.model.Product;

import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.List;

public class DataTestActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_data_test);

        TextView dataTestView = findViewById(R.id.dataTextView);

        try {
            ProductCSVFileDAO dao = new ProductCSVFileDAO();
            List<Product> products = dao.findAllProducts(new InputStreamReader(getAssets().open("_data.csv"), StandardCharsets.UTF_8));

            String res = "";

            for (Product p:products) {
                res+=(p.toString()+"\n\n");
            }

            dataTestView.setText(res);

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}