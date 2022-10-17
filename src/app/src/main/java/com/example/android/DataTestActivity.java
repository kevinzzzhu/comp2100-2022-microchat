package com.example.android;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;

import com.example.android.ui.main.DataTestFragment;

public class DataTestActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_data_test);
        if (savedInstanceState == null) {
            getSupportFragmentManager().beginTransaction()
                    .replace(R.id.container, DataTestFragment.newInstance())
                    .commitNow();
        }
    }
}