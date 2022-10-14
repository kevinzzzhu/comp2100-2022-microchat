package com.example.android;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;

public class RegisterActivity extends AppCompatActivity {


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);

//        TextView Email = findViewById(R.id.email_input);
//        Username = findViewById(R.id.usernameInput);
//        Password = findViewById(R.id.password_input);
//        registerButton = findViewById(R.id.);
//        registerButton.setOnClickListener(ButtonListener);

        ImageView findFacebook = findViewById(R.id.facebook_r);
        ImageView findGoogle = findViewById(R.id.google_r);
        ImageView findTwitter = findViewById(R.id.twitter_r);

        findFacebook.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(getApplicationContext(), WebActivity.class);
                intent.putExtra("URL", "https://facebook.com/");
                startActivity(intent);
            }
        });

        findGoogle.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(getApplicationContext(), WebActivity.class);
                intent.putExtra("URL", "https://accounts.google.com/");
                startActivity(intent);
            }
        });

        findTwitter.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(getApplicationContext(), WebActivity.class);
                intent.putExtra("URL", "https://twitter.com/");
                startActivity(intent);
            }
        });
    }
}