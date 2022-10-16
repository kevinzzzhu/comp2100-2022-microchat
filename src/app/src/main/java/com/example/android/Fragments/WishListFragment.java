package com.example.android.Fragments;

import android.content.Intent;
import android.os.Bundle;

import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import com.example.android.Adapters.WishList_RecyclerViewAdapter;
import com.example.android.Models.WishListModel;
import com.example.android.R;
import com.example.android.RegisterActivity;

import java.util.ArrayList;

public class WishListFragment extends Fragment {

    ArrayList<WishListModel> wishListModels = new ArrayList<>();
    int[] wishListModelImages = {R.drawable.iphone, R.drawable.macbook, R.drawable.ipad, R.drawable.ipad,
            R.drawable.iphone, R.drawable.ipad, R.drawable.iphone_old};
    ImageView tickBox;
    Boolean selectAll = false;
    TextView delete;

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        View view = inflater.inflate(R.layout.fragment_wishlist, container, false);
        // Select all tick box
        tickBox = view.findViewById(R.id.iv_checked_all);
        tickBox.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (selectAll){
                    tickBox.setImageResource(R.drawable.ic_check);
                    selectAll = false;
                }
                else{
                    tickBox.setImageResource(R.drawable.ic_checked);
                    selectAll = true;
                }
            }
        });

        // Part for recycler view
        RecyclerView recyclerView = view.findViewById(R.id.recycler_view);
        setWishListModels();
        // Set up Delete button
        delete = view.findViewById(R.id.delete_button);
        delete.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (selectAll){
//                    wishListModels.clear();
                    tickBox.setImageResource(R.drawable.ic_check);
                    selectAll = false;
                    System.out.println("remove");
                }
            }
        });
        WishList_RecyclerViewAdapter adapter = new WishList_RecyclerViewAdapter(view.getContext(),
                wishListModels);
        recyclerView.setAdapter(adapter);
        recyclerView.setLayoutManager(new LinearLayoutManager(view.getContext()));
        return view;
    }

    private void setWishListModels(){
        String[] wishListTitles = getResources().getStringArray(R.array.sample_wishlist_title);
        String[] wishListPrice = getResources().getStringArray(R.array.sample_wishlist_price);

        for (int i = 0; i < wishListTitles.length; i++){
            wishListModels.add(new WishListModel(wishListTitles[i],
                    wishListPrice[i], wishListModelImages[i]));
        }
    }
}