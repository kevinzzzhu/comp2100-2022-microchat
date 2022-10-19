package com.example.android;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;

public class ChooseActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_choose);

        ImageView findIphone = findViewById(R.id.iphone);
        ImageView findIpad = findViewById(R.id.ipad);
        ImageView findMac = findViewById(R.id.macbook);

        findIphone.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(getApplicationContext(), IphoneFilterActivity.class);
                startActivity(intent);
            }
        });

        findIpad.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(getApplicationContext(), IpadFilterActivity.class);
                startActivity(intent);
            }
        });

        findMac.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(getApplicationContext(), MacbookFilterActivity.class);
                startActivity(intent);
            }
        });
    }


}