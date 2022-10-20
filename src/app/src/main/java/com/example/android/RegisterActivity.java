package com.example.android;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;


import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Toast;


import com.example.android._data.dao.DatabaseHelper;
import com.example.android._data.dao.UserAuth;
import com.example.android._data.model.User;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.auth.AuthResult;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.database.FirebaseDatabase;

import static android.content.ContentValues.TAG;

public class RegisterActivity extends AppCompatActivity {


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);

        EditText email = findViewById(R.id.rg_email_input);
        EditText username = findViewById(R.id.rg_username_input);
        EditText password = findViewById(R.id.rg_password_input);
        Button register = findViewById(R.id.registerButton);

        register.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String emailStr = email.getText().toString();
                String passwordStr = password.getText().toString();
                String usernameStr = username.getText().toString();

                if (!checkEmail(emailStr)) {
                    Toast.makeText(RegisterActivity.this, "Email is invalid", Toast.LENGTH_LONG).show();
                    return;
                }

                if (!checkPassword(passwordStr)) {
                    Toast.makeText(RegisterActivity.this, "Password is invalid", Toast.LENGTH_LONG).show();
                    return;
                }

                UserAuth userAuth = UserAuth.getInstance();

                userAuth.register(emailStr,passwordStr, (user) -> {
                    if (user == null) {
                        Toast.makeText(RegisterActivity.this, "Email or password is invalid", Toast.LENGTH_LONG).show();
                    }else{
                        user.getIdToken(true);
                        String id = user.getUid();
                        String e = user.getEmail();
                        DatabaseHelper dbHelper = DatabaseHelper.getInstance();
                        dbHelper.AddUser(new User(id, e, usernameStr));
                        Toast.makeText(RegisterActivity.this, "Register success", Toast.LENGTH_SHORT).show();
                        Intent intent = new Intent(getApplicationContext(), LoginActivity.class);
                        intent.putExtra("EMAIL", emailStr);
                        intent.putExtra("PASSWORD", passwordStr);
                        startActivity(intent);
                    }
                });
            }
        });

        ImageView findFacebook = findViewById(R.id.facebook_r);
        ImageView findGoogle = findViewById(R.id.google_r);
        ImageView findTwitter = findViewById(R.id.twitter_r);

        findFacebook.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(getApplicationContext(), WebActivity.class);
                intent.putExtra("URL", getResources().getString(R.string.facebook_link));
                startActivity(intent);
            }
        });

        findGoogle.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(getApplicationContext(), WebActivity.class);
                intent.putExtra("URL",  getResources().getString(R.string.google_link));
                startActivity(intent);
            }
        });

        findTwitter.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(getApplicationContext(), WebActivity.class);
                intent.putExtra("URL",  getResources().getString(R.string.twitter_link));
                startActivity(intent);
            }
        });
    }

    public boolean checkEmail(String email) {
        return email != null && !email.isEmpty();
    }

    public boolean checkPassword(String password) {
        return password != null && !password.isEmpty();
    }
}