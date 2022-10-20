package com.example.android;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import com.example.android.Adapters.Search_RecyclerViewAdapter;
import com.example.android.Models.HomeSearchModel;
import com.example.android._data.model.Product;

import java.util.ArrayList;
import java.util.List;

public class SearchActivity extends AppCompatActivity {
    ArrayList<HomeSearchModel> homeSearchModels = new ArrayList<>();
    int[] searchModelsImages = {R.drawable.iphone, R.drawable.macbook, R.drawable.ipad, R.drawable.ipad,
            R.drawable.iphone, R.drawable.ipad, R.drawable.iphone_old};

    TextView search;
    ImageView findFilter;

    List<Product> results;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_search);
        // Update search text
        Intent intent = getIntent();
        String search_content = intent.getStringExtra("SEARCH");
        search = findViewById(R.id.search_bar);
        search.setText(search_content);
        search.setOnKeyListener(new View.OnKeyListener() {
            public boolean onKey(View v, int keyCode, KeyEvent event) {
                // If the event is a key-down event on the "enter" button
                if ((event.getAction() == KeyEvent.ACTION_DOWN) &&
                        (keyCode == KeyEvent.KEYCODE_ENTER)) {
                    Intent intent = new Intent(getApplicationContext(), SearchActivity.class);
                    // put extra details for the item
                    intent.putExtra("SEARCH", search.getText().toString());
                    startActivity(intent);
                    return true;
                }
                return false;
            }
        });
        findFilter = findViewById(R.id.filter_image);
        findFilter.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(getApplicationContext(), ChooseActivity.class);
                startActivity(intent);
            }
        });
        // Part for recycler view
        RecyclerView recyclerView = findViewById(R.id.recycler_view);
        setUpSearcbModels();
        Search_RecyclerViewAdapter adapter = new Search_RecyclerViewAdapter(this,
                homeSearchModels);
        recyclerView.setAdapter(adapter);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
    }

    private void setUpSearcbModels(){
        String[] searchTitles = getResources().getStringArray(R.array.sample_search_titles);
        String[] searchDetails = getResources().getStringArray(R.array.sample_search_details);
        String[] searchPrice = getResources().getStringArray(R.array.sample_wishlist_price);

        for (int i = 0; i < searchTitles.length; i++){
            homeSearchModels.add(new HomeSearchModel(searchTitles[i],
                    searchDetails[i], searchPrice[i], searchModelsImages[i]));
        }
    }
}