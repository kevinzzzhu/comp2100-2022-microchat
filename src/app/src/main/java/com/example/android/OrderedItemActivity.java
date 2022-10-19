package com.example.android;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;

public class OrderedItemActivity extends AppCompatActivity {

    Button soldout;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_ordered_item);
        soldout = findViewById(R.id.sold_out_button);
        soldout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Toast.makeText(OrderedItemActivity.this, "Item sold out!",
                        Toast.LENGTH_SHORT).show();
            }
        });
    }
}