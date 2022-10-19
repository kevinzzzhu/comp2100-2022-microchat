package com.example.android;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.TextView;

public class ItemActivity extends AppCompatActivity {
    Button buy;
    ImageButton like;
    TextView seller;
    Boolean clicked = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_item);
        // Set up buy button
        buy = findViewById(R.id.item_buy_button);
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
        like = findViewById(R.id.item_like);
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
        seller = findViewById(R.id.item_seller);
        seller.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(getApplicationContext(), ReadOnlyProfileActivity.class);
                startActivity(intent);
            }
        });
    }
}