package com.example.android;


import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import com.example.android._data.dao.UserAuth;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.auth.AuthResult;

public class LoginActivity extends AppCompatActivity {

    EditText findUserEmail = findViewById(R.id.lg_email_input);
    EditText findPassword = findViewById(R.id.lg_password_input);
    TextView register = findViewById(R.id.forgot_password);
    Button LoginButton = findViewById(R.id.loginButton);
    ImageView findFacebook = findViewById(R.id.facebook);
    ImageView findGoogle = findViewById(R.id.google);
    ImageView findTwitter = findViewById(R.id.twitter);
//    int Sign = 1 ;



    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        register.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent();
                intent.setClass(LoginActivity.this,RegisterActivity.class);
//                startActivityForResult(intent,Sign);
            }
        });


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

        LoginButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                UserAuth userAuth = UserAuth.getInstance();
                String emailStr = findUserEmail.getText().toString();
                String passwordStr = findPassword.getText().toString();

                if (!checkEmail(emailStr)) {
                    Toast.makeText(LoginActivity.this, "Email is invalid", Toast.LENGTH_LONG).show();
                    return;
                }

                if (!checkPassword(passwordStr)) {
                    Toast.makeText(LoginActivity.this, "Password is invalid", Toast.LENGTH_LONG).show();
                    return;
                }

                userAuth.login(emailStr, passwordStr, user -> {
//                   if (user == null) {
//                       Toast.makeText(LoginActivity.this, "Email or Password is invalid", Toast.LENGTH_LONG).show();
//                   }else{
                       String e = user.getEmail();
                       Intent intent = new Intent(getApplicationContext(), MainActivity.class);
                       intent.putExtra("userEMAIL", e);
                       startActivity(intent);
                       // user.getIdToken(true);
//                   }
                });

            }
        });
    }

//    @Override
//    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
//        super.onActivityResult(requestCode, resultCode, data);
//        if (requestCode == Sign) {
//            if (requestCode == RESULT_OK) {
//                String email = data.getStringExtra("EMAIL");
//                String password = data.getStringExtra("PASSWORD");
//                findUserEmail.setText(email);
//                findPassword.setText(password);
//            }
//        }
//    }



    public boolean checkEmail(String email) {
        return email != null && !email.isEmpty();

    }

    public boolean checkPassword(String password) {
        return password != null && !password.isEmpty();
    }

}