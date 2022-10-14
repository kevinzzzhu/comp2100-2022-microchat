package com.example.android.Fragments;

import android.os.Bundle;

import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;

import com.example.android.Adapters.Purchase_RecyclerViewAdapter;
import com.example.android.Models.PurchaseModel;
import com.example.android.R;
import com.example.android.databinding.FragmentHomeBinding;

import java.util.ArrayList;

public class MyFragment extends Fragment {

    ArrayList<PurchaseModel> purchaseModels = new ArrayList<>();
    int[] purchaseModelImages = {R.drawable.iphone, R.drawable.macbook, R.drawable.ipad, R.drawable.ipad,
            R.drawable.iphone, R.drawable.ipad, R.drawable.iphone_old};
    ImageButton button;

    View.OnClickListener imgButtonHandler = new View.OnClickListener() {
        public void onClick(View v) {
            button.setImageResource(R.drawable.twitter_logo);
        }
    };




    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        View view = inflater.inflate(R.layout.fragment_my, container, false);
        // Part for change avatar
        button= (ImageButton)view.findViewById(R.id.image_user);
        button.setOnClickListener(imgButtonHandler);
        // Part for recycler view
        RecyclerView recyclerView = view.findViewById(R.id.recycler_view);
        setUpPurchaseModels();
        Purchase_RecyclerViewAdapter adapter = new Purchase_RecyclerViewAdapter(view.getContext(),
                purchaseModels);
        recyclerView.setAdapter(adapter);
        recyclerView.setLayoutManager(new LinearLayoutManager(view.getContext()));
        //
        return view;
    }

    private void setUpPurchaseModels(){
        String[] purchaseTitles = getResources().getStringArray(R.array.my_sample_purchase_title);
        String[] purchaseDates = getResources().getStringArray(R.array.my_sample_purchase_date);
        String[] purchaseStatus = getResources().getStringArray(R.array.my_sample_purchase_status);

        for (int i = 0; i < purchaseDates.length; i++){
            purchaseModels.add(new PurchaseModel(purchaseTitles[i],
                    purchaseDates[i], purchaseStatus[i], purchaseModelImages[i]));
        }
    }
}