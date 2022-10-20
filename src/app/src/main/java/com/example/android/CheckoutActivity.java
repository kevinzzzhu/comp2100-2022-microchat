package com.example.android;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.Toast;

import com.example.android._data.dao.DatabaseHelper;
import com.google.firebase.auth.FirebaseAuth;

public class CheckoutActivity extends AppCompatActivity {

    ImageButton selectPayment;
    Button buy;

    DatabaseHelper db = DatabaseHelper.getInstance();
    FirebaseAuth auth = FirebaseAuth.getInstance();



    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_checkout);

        // Change method image
        Intent intent = getIntent();
        String selected = intent.getStringExtra("SELECTED");
        selectPayment = findViewById(R.id.payment_method);
        if (selected != null){
            if (selected.equals("paypal")){
                selectPayment.setImageResource(R.drawable.paypal_small);
            }
            else if (selected.equals("googlepay")){
                selectPayment.setImageResource(R.drawable.googlepay_small);
            }
            else if (selected.equals("mastercard")){
                selectPayment.setImageResource(R.drawable.mastercard_small);
            }
            else if (selected.equals("balance")){
                selectPayment.setImageResource(R.drawable.balance_small);
            }
        }
        // Select payment
        selectPayment = findViewById(R.id.payment_method);
        selectPayment.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(getApplicationContext(), SelectPaymentMethodActivity.class);
                startActivity(intent);
            }
        });
        // Made payment
        buy = findViewById(R.id.item_buy_button);
        buy.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (selected != null){
                    Intent intent = new Intent(getApplicationContext(), OrderSuccessActivity.class);
                    startActivity(intent);
                }
                else {
                    Toast.makeText(CheckoutActivity.this, "Select your purchase method",
                            Toast.LENGTH_SHORT).show();
                }
            }
        });
    }
}