package com.example.android;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import com.example.android._data.dao.DatabaseHelper;
import com.google.firebase.auth.FirebaseAuth;

public class SelectPaymentMethodActivity extends AppCompatActivity {

    Boolean paypalSelected = false, googlepaySelected = false, mastercardSelected = false, balanceSelected = false;
    ImageView paypal, googlepay, mastercard, balance;
    Button confirm;
    DatabaseHelper db = DatabaseHelper.getInstance();
    FirebaseAuth auth = FirebaseAuth.getInstance();
    TextView balanceAmount;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_select_payment_method);
        Intent intent = getIntent();
        String productID = intent.getStringExtra("PRODUCTID");
        balanceAmount = findViewById(R.id.checkout_balance);
        db.getUser(auth.getUid(), user -> {
            balanceAmount.setText(Double.toString(user.getBalance()));
        });
        // Set up clickable for each choice and return back
        paypal = findViewById(R.id.buttonPaypal);
        paypal.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (!(googlepaySelected || mastercardSelected || balanceSelected)){
                    if (paypalSelected){
                        paypalSelected = false;
                        paypal.setImageResource(R.drawable.ic_check);
                    }
                    else {
                        paypalSelected = true;
                        paypal.setImageResource(R.drawable.ic_checked);
                    }
                }
            }
        });
        googlepay = findViewById(R.id.buttonGooglePay);
        googlepay.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (!(paypalSelected || mastercardSelected || balanceSelected)){
                    if (googlepaySelected){
                        googlepaySelected = false;
                        googlepay.setImageResource(R.drawable.ic_check);
                    }
                    else {
                        googlepaySelected = true;
                        googlepay.setImageResource(R.drawable.ic_checked);
                    }
                }
            }
        });
        mastercard = findViewById(R.id.buttonMastercard);
        mastercard.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (!(paypalSelected || googlepaySelected || balanceSelected)){
                    if (mastercardSelected){
                        mastercardSelected = false;
                        mastercard.setImageResource(R.drawable.ic_check);
                    }
                    else {
                        mastercardSelected = true;
                        mastercard.setImageResource(R.drawable.ic_checked);
                    }
                }
            }
        });
        balance = findViewById(R.id.buttonBalance);
        balance.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (!(paypalSelected || googlepaySelected || mastercardSelected)) {
                    if (balanceSelected) {
                        balanceSelected = false;
                        balance.setImageResource(R.drawable.ic_check);
                    } else {
                        balanceSelected = true;
                        balance.setImageResource(R.drawable.ic_checked);
                    }
                }
            }
        });

        confirm = findViewById(R.id.buttonConfirm);
        confirm.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(getApplicationContext(), CheckoutActivity.class);
                if (paypalSelected) intent.putExtra("SELECTED", "paypal");
                if (googlepaySelected) intent.putExtra("SELECTED", "googlepay");
                if (mastercardSelected) intent.putExtra("SELECTED", "mastercard");
                if (balanceSelected) intent.putExtra("SELECTED", "balance");
                intent.putExtra("PRODUCTID", productID);
                startActivity(intent);
            }
        });
    }
}