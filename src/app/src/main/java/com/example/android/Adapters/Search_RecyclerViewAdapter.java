package com.example.android.Adapters;

import android.content.Context;
import android.content.Intent;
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
import com.example.android.R;

import java.util.ArrayList;

public class Search_RecyclerViewAdapter extends RecyclerView.Adapter<Search_RecyclerViewAdapter.MyViewHolder> {

    Context context;
    ArrayList<HomeSearchModel> homeSearchModel;

    public Search_RecyclerViewAdapter(Context context, ArrayList<HomeSearchModel> homeSearchModel){
        this.context = context;
        this.homeSearchModel = homeSearchModel;
    }
    @NonNull
    @Override
    public Search_RecyclerViewAdapter.MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        LayoutInflater inflater = LayoutInflater.from(context);
        View view = inflater.inflate(R.layout.item_search, parent, false);
        return new Search_RecyclerViewAdapter.MyViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull Search_RecyclerViewAdapter.MyViewHolder holder, int position) {
        holder.textViewTitle.setText(homeSearchModel.get(position).getTitle());
        holder.textViewDetails.setText(homeSearchModel.get(position).getDetails());
        holder.textViewPrice.setText(homeSearchModel.get(position).getPrice());
        holder.imageView.setImageResource(homeSearchModel.get(position).getImage());

        holder.cardView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                //implement onClick
                Intent intent = new Intent(context.getApplicationContext(), ItemActivity.class);
                // put extra details for the item
                intent.putExtra("ITEM", 1);
                context.startActivity(intent);
            }
        });
    }

    @Override
    public int getItemCount() {
        return homeSearchModel.size();
    }

    public static class MyViewHolder extends RecyclerView.ViewHolder{

        private ImageView imageView;
        private TextView textViewTitle, textViewDetails, textViewPrice;
        private CardView cardView;


        public MyViewHolder(@NonNull View itemView) {
            super(itemView);

            imageView = itemView.findViewById(R.id.search_image);
            textViewTitle = itemView.findViewById(R.id.search_title);
            textViewDetails = itemView.findViewById(R.id.search_details);
            textViewPrice = itemView.findViewById(R.id.search_price);
            cardView = (CardView) itemView.findViewById(R.id.cardView_search);
        }
    }
}
