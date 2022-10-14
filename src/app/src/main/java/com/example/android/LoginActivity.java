package com.example.android;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;

public class LoginActivity extends AppCompatActivity {

//
//    final Database DB = Database.getInstance();
//
//    private void BuildTree(){
//        DB.DeleteTree();
//        DB.getUsers(DBUsers -> {
//            AVLTree buildTree = new AVLTree(DBUsers.get(0));
//            for(int i=1;i<DBUsers.size();i++){
//                buildTree = buildTree.insertNode(DBUsers.get(i),buildTree);
//            }
//            DB.AddAVL(buildTree);
//        });
//    }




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





        Button LoginButton = findViewById(R.id.loginButton);
        LoginButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String username = findUserEmail.getText().toString();
                String password = findPassword.getText().toString();

                BufferedReader bufferedReader;
                boolean isValid = false;
                User user = null;
                try {
                    bufferedReader = new BufferedReader(new InputStreamReader(getAssets().open("loginDetails.csv"), StandardCharsets.UTF_8));
                    String line;
                    while ((line = bufferedReader.readLine()) != null) {
                        String[] tokens = line.split(", ");
                        if (username.equals(tokens[1])) {
                            if (password.equals(tokens[2])) {

                                user = new User(Integer.parseInt(tokens[0]), tokens[1], tokens[2]);
                                isValid = true;
                                break;
                            }

                        }
                    }
                } catch (IOException e) {
                    e.printStackTrace();
                } finally {
                    if (isValid) {
                        Intent intent = new Intent(getApplicationContext(), MainActivity.class);
//                        intent.putExtra("USER", user);
                        startActivity(intent);
                    } else {
                        Toast.makeText(getApplicationContext(), "Please Check Username or Password", Toast.LENGTH_SHORT).show();
                    }
                }
            }
        });
    }



    public void onWindowFocusChanged(boolean hasFocus) {
        super.onWindowFocusChanged(hasFocus);
        //This is used to hide/show 'Status Bar' & 'System Bar'. Swip bar to get it as visible.
        View decorView = getWindow().getDecorView();
        if (hasFocus) {
            decorView.setSystemUiVisibility(
                    View.SYSTEM_UI_FLAG_LAYOUT_STABLE
                            | View.SYSTEM_UI_FLAG_LAYOUT_HIDE_NAVIGATION
                            | View.SYSTEM_UI_FLAG_LAYOUT_FULLSCREEN
                            | View.SYSTEM_UI_FLAG_HIDE_NAVIGATION
                            | View.SYSTEM_UI_FLAG_FULLSCREEN
                            | View.SYSTEM_UI_FLAG_IMMERSIVE_STICKY);
        }
    }
}