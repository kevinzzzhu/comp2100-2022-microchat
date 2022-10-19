package com.example.android.Fragments;

import android.content.Intent;
import android.os.Bundle;

import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;

import com.example.android.Adapters.Home_RecyclerViewAdapter;
import com.example.android.ChooseActivity;
import com.example.android.Models.HomeSearchModel;
import com.example.android.R;
import com.example.android.SearchActivity;
import com.example.android.SelectPaymentMethodActivity;

import java.util.ArrayList;

public class HomeFragment extends Fragment {

    ArrayList<HomeSearchModel> homeSearchModels = new ArrayList<>();
    int[] homeSearchModelsImages = {R.drawable.iphone, R.drawable.macbook, R.drawable.ipad, R.drawable.ipad,
            R.drawable.iphone, R.drawable.ipad, R.drawable.iphone_old, R.drawable.macbook, R.drawable.ipad, R.drawable.ipad};

    TextView search;

    ImageView findFilter;

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        View view = inflater.inflate(R.layout.fragment_home, container, false);
        // Search functionality


        findFilter = view.findViewById(R.id.home_filter);
        findFilter.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(getActivity().getApplicationContext(), ChooseActivity.class);
                startActivity(intent);
            }
        });

        search = view.findViewById(R.id.home_search);
        search.setOnKeyListener(new View.OnKeyListener() {
            public boolean onKey(View v, int keyCode, KeyEvent event) {
                // If the event is a key-down event on the "enter" button
                if ((event.getAction() == KeyEvent.ACTION_DOWN) &&
                        (keyCode == KeyEvent.KEYCODE_ENTER)) {
                    Intent intent = new Intent(getActivity().getApplicationContext(), SearchActivity.class);
                    // put extra details for the item
                    intent.putExtra("SEARCH", search.getText().toString());
                    startActivity(intent);
                    return true;
                }
                return false;
            }
        });
        // Part for recycler view
        RecyclerView recyclerView = view.findViewById(R.id.explore_recycler_view);
        setHomeSearchModels();
        Home_RecyclerViewAdapter adapter = new Home_RecyclerViewAdapter(view.getContext(),
                homeSearchModels);
        recyclerView.setAdapter(adapter);
        recyclerView.setLayoutManager(new GridLayoutManager(view.getContext(), 2));
        return view;
    }

    private void setHomeSearchModels(){
        String[] homeTitles = getResources().getStringArray(R.array.sample_home_titles);
        String[] homeDetails = getResources().getStringArray(R.array.sample_home_details);
        String[] homePrices = getResources().getStringArray(R.array.sample_home_price);

        for (int i = 0; i < homeTitles.length; i++){
            homeSearchModels.add(new HomeSearchModel(homeTitles[i],
                    homeDetails[i], homePrices[i], homeSearchModelsImages[i]));
        }
    }
}