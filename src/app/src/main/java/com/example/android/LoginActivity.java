package com.example.android;


import androidx.annotation.NonNull;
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


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        EditText findUserEmail = findViewById(R.id.lg_email_input);
        EditText findPassword = findViewById(R.id.lg_password_input);
        TextView register = findViewById(R.id.forgot_password);

        register.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(getApplicationContext(), RegisterActivity.class);
                startActivity(intent);
            }
        });

        ImageView findFacebook = findViewById(R.id.facebook);
        ImageView findGoogle = findViewById(R.id.google);
        ImageView findTwitter = findViewById(R.id.twitter);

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



        Button LoginButton = findViewById(R.id.loginButton);
        EditText email = findViewById(R.id.lg_email_input);
        EditText password = findViewById(R.id.lg_password_input);

        LoginButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                UserAuth userAuth = UserAuth.getInstance();
                String emailStr = email.getText().toString();
                String passwordStr = password.getText().toString();

                if (!checkEmail(emailStr)) {
                    Toast.makeText(LoginActivity.this, "Email is invalid", Toast.LENGTH_LONG).show();
                    return;
                }

                if (!checkPassword(passwordStr)) {
                    Toast.makeText(LoginActivity.this, "Password is invalid", Toast.LENGTH_LONG).show();
                    return;
                }

                userAuth.login(emailStr, passwordStr, user -> {
                   if (user == null) {
                       // TODO 登录失败
                   }else{
                       // TODO 登录成功
                       // user.getIdToken(true);
                       String e = user.getEmail();
                   }
                });

            }
        });
    }

    public boolean checkEmail(String email) {
        //TODO
        return true;
    }

    public boolean checkPassword(String password) {
        //TODO
        return true;
    }

}