package com.example.android.Fragments;

import android.content.Intent;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import com.example.android.Adapters.Home_RecyclerViewAdapter;
import com.example.android.ChooseActivity;
import com.example.android.Models.HomeSearchModel;
import com.example.android.R;
import com.example.android.SearchActivity;
import com.example.android._data.dao.DatabaseHelper;
import com.example.android._data.model.AppleProduct;
import com.example.android._data.model.Product;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class HomeFragment extends Fragment {

    ArrayList<HomeSearchModel> homeSearchModels = new ArrayList<>();
    int[] homeSearchModelsImages = {R.drawable.iphone, R.drawable.macbook, R.drawable.ipad, R.drawable.ipad,
            R.drawable.iphone, R.drawable.ipad, R.drawable.iphone_old, R.drawable.macbook, R.drawable.ipad, R.drawable.ipad};
    static Map<String,Integer> map;
    TextView search;
    RecyclerView recyclerView;
    ImageView findFilter;

    static {
        map = new HashMap<>();
        map.put("iphone",R.drawable.iphone);
        map.put("ipad",R.drawable.ipad);
        map.put("macbook",R.drawable.iphone);
    }

    DatabaseHelper db;
    List<Product> productList;
    int productCount;
    int productIndex;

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
        recyclerView = view.findViewById(R.id.explore_recycler_view);

        db = DatabaseHelper.getInstance();
        productIndex = 0;
        db.getProducts(products -> {
            productList=products;
            productCount =0;
            for (int i=productIndex;i<products.size();++i) {
                productCount++;
                AppleProduct ap = (AppleProduct) products.get(i);
                homeSearchModels.add(
                        new HomeSearchModel(
                                ap.getModelName(),
                                ap.getColor()+", "+ap.getCondition(),
                                "AU $"+ap.getPrice(),
                                map.get(ap.getType())));
                if (productCount>=6) {
                    break;
                }
            }
            productIndex=productCount;
            Home_RecyclerViewAdapter adapter = new Home_RecyclerViewAdapter(view.getContext(),
                    homeSearchModels);
            recyclerView.setAdapter(adapter);
            recyclerView.setLayoutManager(new GridLayoutManager(view.getContext(), 2));

            recyclerView.addOnScrollListener(new RecyclerView.OnScrollListener() {
                @Override
                public void onScrollStateChanged(@NonNull RecyclerView recyclerView, int newState) {
                    super.onScrollStateChanged(recyclerView, newState);
                }
            });

            recyclerView.addOnScrollListener(new RecyclerView.OnScrollListener() {
                @Override
                public void onScrolled(@NonNull RecyclerView recyclerView, int dx, int dy) {
                    super.onScrolled(recyclerView, dx, dy);
                }
            });
        });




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
//        RecyclerView recyclerView = view.findViewById(R.id.explore_recycler_view);
//        setHomeSearchModels();
//        Home_RecyclerViewAdapter adapter = new Home_RecyclerViewAdapter(view.getContext(),
//                homeSearchModels);
//        recyclerView.setAdapter(adapter);
//        recyclerView.setLayoutManager(new GridLayoutManager(view.getContext(), 2));
        return view;
    }

//    private void setHomeSearchModels(){
//        String[] homeTitles = getResources().getStringArray(R.array.sample_home_titles);
//        String[] homeDetails = getResources().getStringArray(R.array.sample_home_details);
//        String[] homePrices = getResources().getStringArray(R.array.sample_home_price);
//
//        for (int i = 0; i < homeTitles.length; i++){
//            homeSearchModels.add(new HomeSearchModel(homeTitles[i],
//                    homeDetails[i], homePrices[i], homeSearchModelsImages[i]));
//        }
//    }
}