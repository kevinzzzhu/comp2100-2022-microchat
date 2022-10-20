package com.example.android;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.TextView;

import com.example.android._data.dao.DatabaseHelper;
import com.example.android._data.model.User;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.database.FirebaseDatabase;

public class ItemActivity extends AppCompatActivity {
    Button buy;
    ImageButton like;
    TextView seller, title, price, detail1, detail2, detail3;
    Boolean clicked = false;
    User u;
    DatabaseHelper db = DatabaseHelper.getInstance();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_item);
        buy = findViewById(R.id.item_buy_button);
        like = findViewById(R.id.item_like);
        seller = findViewById(R.id.item_seller);
        title = findViewById(R.id.item_title);
        price = findViewById(R.id.item_price);
        detail1 = findViewById(R.id.item_detail1);
        detail2 = findViewById(R.id.item_detail2);
        detail3 = findViewById(R.id.item_detail3);
        Intent intent = getIntent();
        String productID = intent.getStringExtra("PRODUCTID");

        db.getProduct(productID, product -> {

        });
        // Set up buy button
        buy.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(getApplicationContext(), CheckoutActivity.class);
                // put extra details for the item
                intent.putExtra("PRICE", 1);
                startActivity(intent);
            }
        });
        // Activate like button
        like.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (clicked){
                    like.setImageResource(R.drawable.ic_baseline_add_wishlist_unclicked_24);
                    clicked = false;
                }
                else{
                    like.setImageResource(R.drawable.ic_baseline_add_wishlist_clicked_24);
                    clicked = true;
                }
            }
        });
        // Set up seller
        seller.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(getApplicationContext(), ReadOnlyProfileActivity.class);
                startActivity(intent);
            }
        });
    }
}