package com.example.android.Fragments;

import android.content.Intent;
import android.os.Bundle;

import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.TextView;

import com.example.android.Adapters.Purchase_RecyclerViewAdapter;
import com.example.android.Models.PurchaseModel;
import com.example.android.ProfileActivity;
import com.example.android.R;
import com.example.android._data.dao.DatabaseHelper;
import com.example.android._data.model.User;
import com.google.firebase.auth.FirebaseAuth;

import java.util.ArrayList;

public class MyFragment extends Fragment {

    ArrayList<PurchaseModel> purchaseModels = new ArrayList<>();
    int[] purchaseModelImages = {R.drawable.iphone, R.drawable.macbook, R.drawable.ipad, R.drawable.ipad,
            R.drawable.iphone, R.drawable.ipad, R.drawable.iphone_old};
    ImageButton button;
    TextView username;
    User u;
    DatabaseHelper db = DatabaseHelper.getInstance();
    FirebaseAuth auth = FirebaseAuth.getInstance();

    View.OnClickListener imgButtonHandler = new View.OnClickListener() {
        public void onClick(View v) {
            Intent intent = new Intent(getActivity().getApplicationContext(), ProfileActivity.class);
            startActivity(intent);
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
        RecyclerView recyclerView = view.findViewById(R.id.recycler_view);
        button = (ImageButton)view.findViewById(R.id.image_user);
        username = view.findViewById(R.id.text_user_name);
        db.getUser(auth.getUid(), user -> {
            username.setText(user.getUsername());
        });
        // Part for change avatar
        button.setOnClickListener(imgButtonHandler);
        // Part for recycler view
        setUpPurchaseModels();
        Purchase_RecyclerViewAdapter adapter = new Purchase_RecyclerViewAdapter(view.getContext(),
                purchaseModels);
        recyclerView.setAdapter(adapter);
        recyclerView.setLayoutManager(new LinearLayoutManager(view.getContext()));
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