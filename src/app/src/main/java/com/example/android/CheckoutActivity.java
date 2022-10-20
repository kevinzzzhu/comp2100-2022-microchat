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
import com.example.android._data.model.AppleProduct;
import com.google.firebase.auth.FirebaseAuth;

public class CheckoutActivity extends AppCompatActivity {

    ImageButton selectPayment;
    Button buy;
    TextView title, price;
    ImageView image;

    DatabaseHelper db = DatabaseHelper.getInstance();
    FirebaseAuth auth = FirebaseAuth.getInstance();



    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_checkout);
        title = findViewById(R.id.checkout_title);
        price = findViewById(R.id.checkout_price);
        buy = findViewById(R.id.item_buy_button);
        image = findViewById(R.id.checkout_image);
        Intent intent = getIntent();
        String productID = intent.getStringExtra("PRODUCTID");

        db.getProduct(productID, product -> {
            price.setText("AU$ " + Double.toString(((AppleProduct) product).getPrice()));
            title.setText(((AppleProduct) product).getModelName());
            if (product.getType().equals("ipad")){
                image.setImageResource(R.drawable.ipad2022);
            }
            if (product.getType().equals("iphone")){
                image.setImageResource(R.drawable.iphone13);
            }
        });
        // Change method image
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
        selectPayment.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(getApplicationContext(), SelectPaymentMethodActivity.class);
                // put extra details for the item
                intent.putExtra("PRODUCTID", productID);
                startActivity(intent);
            }
        });
        // Made payment
        buy.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (selected != null){
                    Intent intent = new Intent(getApplicationContext(), OrderSuccessActivity.class);
                    if (selected.equals("balance")){
                        db.getProduct(productID, product -> {
                            db.getUser(auth.getUid(), user -> {
                                if (user.getBalance() > ((AppleProduct) product).getPrice()){
                                    user.setBalance(user.getBalance() - ((AppleProduct) product).getPrice());
                                    db.updateUser(user);
                                }
                                // Not enough balance
                                else{
                                    Toast.makeText(CheckoutActivity.this, "Not enough balance, check your balance!",
                                            Toast.LENGTH_LONG).show();
                                }
                            });
                        });
                    }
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