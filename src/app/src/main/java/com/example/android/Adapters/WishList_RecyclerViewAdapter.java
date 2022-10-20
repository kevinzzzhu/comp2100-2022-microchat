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
import com.example.android.Models.WishListModel;
import com.example.android.R;
import com.example.android.RegisterActivity;
import com.example.android._data.model.AppleProduct;

import java.util.ArrayList;

public class WishList_RecyclerViewAdapter extends RecyclerView.Adapter<WishList_RecyclerViewAdapter.MyViewHolder> {

    Context context;
    ArrayList<WishListModel> wishListModels;
    Boolean clicked = false;

    public WishList_RecyclerViewAdapter(Context context, ArrayList<WishListModel> wishListModels){
        this.context = context;
        this.wishListModels = wishListModels;
    }

    @NonNull
    @Override
    public WishList_RecyclerViewAdapter.MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        LayoutInflater inflater = LayoutInflater.from(context);
        View view = inflater.inflate(R.layout.item_wishlist, parent, false);
        return new WishList_RecyclerViewAdapter.MyViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull WishList_RecyclerViewAdapter.MyViewHolder holder, int position) {
        holder.textViewTitle.setText(wishListModels.get(position).getTitle());
        holder.textViewPrice.setText(wishListModels.get(position).getPrice());
        holder.imageView.setImageResource(wishListModels.get(position).getImage());

        AppleProduct ap = wishListModels.get(position).getProduct();

        // Click item go to item page
        holder.cardView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                //implement onClick
                Intent intent = new Intent(context.getApplicationContext(), ItemActivity.class);
                // put extra details for the item
                intent.putExtra("PRODUCTID",ap.getId());
                context.startActivity(intent);
            }
        });

        // Activate tick box
        holder.tickBox.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                //change image
                if (clicked) {
                    holder.tickBox.setImageResource(R.drawable.ic_check);
                    clicked = false;
                }
                else {
                    holder.tickBox.setImageResource(R.drawable.ic_checked);
                    clicked = true;
                }
            }
        });
    }

    @Override
    public int getItemCount() {
        return wishListModels.size();
    }

    public static class MyViewHolder extends RecyclerView.ViewHolder{

        private ImageView imageView, tickBox;
        private TextView textViewTitle, textViewPrice;
        private CardView cardView;

        public MyViewHolder(@NonNull View itemView) {
            super(itemView);

            imageView = itemView.findViewById(R.id.wishList_image);
            textViewTitle = itemView.findViewById(R.id.wishList_title);
            textViewPrice = itemView.findViewById(R.id.wishList_price);
            tickBox = itemView.findViewById(R.id.wishList_tickBox);
            cardView = (CardView) itemView.findViewById(R.id.cardView_wishList);
        }
    }
}
