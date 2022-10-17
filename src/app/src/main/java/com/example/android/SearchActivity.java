package com.example.android;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.os.Bundle;

import com.example.android.Adapters.Search_RecyclerViewAdapter;
import com.example.android.Models.HomeSearchModel;

import java.util.ArrayList;

public class SearchActivity extends AppCompatActivity {
    ArrayList<HomeSearchModel> homeSearchModels = new ArrayList<>();
    int[] searchModelsImages = {R.drawable.iphone, R.drawable.macbook, R.drawable.ipad, R.drawable.ipad,
            R.drawable.iphone, R.drawable.ipad, R.drawable.iphone_old};
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_search);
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