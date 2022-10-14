package com.example.android;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;

public class RegisterActivity extends AppCompatActivity {


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);

        EditText findUserEmail = findViewById(R.id.rg_email_input);
        EditText findPassword = findViewById(R.id.lg_password_input);

        TextView register = findViewById(R.id.forgot_password);

//        TextView Email = findViewById(R.id.email_input);
//        Username = findViewById(R.id.usernameInput);
//        Password = findViewById(R.id.password_input);
//        registerButton = findViewById(R.id.);
//        registerButton.setOnClickListener(ButtonListener);
    }
}