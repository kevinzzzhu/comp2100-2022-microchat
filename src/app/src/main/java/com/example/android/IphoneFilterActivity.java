package com.example.android;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;

public class IphoneFilterActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_iphone_filter);

        Button white = findViewById(R.id.button1);
        Button black= findViewById(R.id.button2);
        Button gold = findViewById(R.id.button3);
        Button purple = findViewById(R.id.button4);
        Button red = findViewById(R.id.button5);
        Button pink = findViewById(R.id.button6);
        Button neverused = findViewById(R.id.button7);
        Button news = findViewById(R.id.button8);
        Button used = findViewById(R.id.button9);
        Button low = findViewById(R.id.button10);
        Button mid = findViewById(R.id.button11);
        Button high = findViewById(R.id.button12);




    }
}