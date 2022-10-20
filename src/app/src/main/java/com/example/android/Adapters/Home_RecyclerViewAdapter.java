package com.example.android.Adapters;

import android.content.ClipData;
import android.content.Context;
import android.content.Intent;
import android.media.Image;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

import com.example.android.ItemActivity;
import com.example.android.Models.HomeSearchModel;
import com.example.android.Models.WishListModel;
import com.example.android.R;
import com.example.android.RegisterActivity;
import com.example.android._data.model.AppleProduct;
import com.example.android._data.model.Product;

import java.util.ArrayList;

public class Home_RecyclerViewAdapter extends RecyclerView.Adapter<Home_RecyclerViewAdapter.MyViewHolder> {

    Context context;
    ArrayList<HomeSearchModel> homeSearchModels;
//    Product[] products;

    public Home_RecyclerViewAdapter(Context context, ArrayList<HomeSearchModel> homeSearchModels){
        this.context = context;
        this.homeSearchModels = homeSearchModels;
    }

//    public Home_RecyclerViewAdapter(Product[] products){
//        this.products = products;
//    }

    @NonNull
    @Override
    public Home_RecyclerViewAdapter.MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        LayoutInflater inflater = LayoutInflater.from(context);
        View view = inflater.inflate(R.layout.item_home, parent, false);
        return new Home_RecyclerViewAdapter.MyViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull Home_RecyclerViewAdapter.MyViewHolder holder, int position) {
        holder.textViewTitle.setText(homeSearchModels.get(position).getTitle());
        holder.textViewDetail.setText(homeSearchModels.get(position).getDetails());
        holder.textViewPrice.setText(homeSearchModels.get(position).getPrice());
        holder.imageView.setImageResource(homeSearchModels.get(position).getImage());

        AppleProduct ap = homeSearchModels.get(position).getProduct();

        // Click item go to item page
        holder.cardView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                //implement onClick
                Intent intent = new Intent(context.getApplicationContext(), ItemActivity.class);
                // put extra details for the item
                intent.putExtra("productId",ap.getId());
                context.startActivity(intent);
            }
        });
    }

    @Override
    public int getItemCount() {
        return homeSearchModels.size();
    }

    public static class MyViewHolder extends RecyclerView.ViewHolder{

        private ImageView imageView;
        private TextView textViewTitle, textViewDetail, textViewPrice;
        private CardView cardView;

        public MyViewHolder(@NonNull View itemView) {
            super(itemView);

            imageView = itemView.findViewById(R.id.home_image);
            textViewTitle = itemView.findViewById(R.id.home_title);
            textViewPrice = itemView.findViewById(R.id.home_price);
            textViewDetail = itemView.findViewById(R.id.home_detail);
            cardView = (CardView) itemView.findViewById(R.id.cardView_home);
        }
    }
}
