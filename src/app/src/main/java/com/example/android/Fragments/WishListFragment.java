package com.example.android.Fragments;

import android.os.Bundle;

import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import com.example.android.Adapters.WishList_RecyclerViewAdapter;
import com.example.android.Models.WishListModel;
import com.example.android.R;
import com.example.android._data.dao.DatabaseHelper;
import com.example.android._data.model.AppleProduct;
import com.example.android._data.model.Product;
import com.google.firebase.auth.FirebaseAuth;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class WishListFragment extends Fragment {

    ArrayList<WishListModel> wishListModels;
//    int[] wishListModelImages = {R.drawable.iphone, R.drawable.macbook, R.drawable.ipad, R.drawable.ipad,
//            R.drawable.iphone, R.drawable.ipad, R.drawable.iphone_old};
    ImageView tickBox;
    Boolean selectAll = false;
    TextView delete;
    View view;
    RecyclerView recyclerView;
    boolean loading;
    WishList_RecyclerViewAdapter adapter;

    DatabaseHelper db;
    List<Product> productList;
    FirebaseAuth auth = FirebaseAuth.getInstance();

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        view = inflater.inflate(R.layout.fragment_wishlist, container, false);
        // Select all tick box
        recyclerView = view.findViewById(R.id.wishlist_recycler_view);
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

        wishListModels = new ArrayList<>();
        loading = false;


        db = DatabaseHelper.getInstance();
        db.getProducts(products -> {
            productList=products;

//            recyclerView.addOnScrollListener(new RecyclerView.OnScrollListener() {
//                @Override
//                public void onScrollStateChanged(RecyclerView recyclerView, int newState) {
//                    super.onScrollStateChanged(recyclerView, newState);
//                    if (!loading&&!recyclerView.canScrollVertically (-1)) {
//                        loading = true;
//                        setWishListModels();
//                    }
//                }
//            });

            loading = true;
            setWishListModels();
            });
        // Set up Delete button
        delete = view.findViewById(R.id.delete_button);
        delete.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (selectAll){
                    tickBox.setImageResource(R.drawable.ic_check);
                    selectAll = false;
                    db.getUser(auth.getUid(), user -> {
                        for (var str : user.getWishList()){
                            user.removeFromWishList(str);
                        }
                    });
                }
            }
        });
        adapter = new WishList_RecyclerViewAdapter(view.getContext(),
                wishListModels);
        recyclerView.setAdapter(adapter);
        recyclerView.setLayoutManager(new LinearLayoutManager(view.getContext()));
        return view;
    }

    private void setWishListModels(){
        String uid = "YdloJRptiFbeKOeRNZZclQfHVOp2";

        db.getUser(uid, user -> {
            wishListModels.clear();
            for (var item : user.getWishList()){
                db.getProduct(item, product -> {
                    System.out.println(product);
                    wishListModels.add(new WishListModel((AppleProduct) product));
                });
            }
        });
        loading=false;
//        db.onUserDataChange(uid, user -> {
//            for (var item : user.getWishList()){
//                db.getProduct(item, product -> {
//                    products.add((AppleProduct) product);
//                });
//            }
//            wishListModels = new ArrayList<>();
//            for (int i = 0; i < products.size(); i++){
//                wishListModels.add(new WishListModel(products.get(i)));
//            }
//        });





    }
}