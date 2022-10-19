package com.example.android.Adapters;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

import com.example.android.ItemActivity;
import com.example.android.Models.PurchaseModel;
import com.example.android.OrderedItemActivity;
import com.example.android.R;

import java.util.ArrayList;

public class Purchase_RecyclerViewAdapter extends RecyclerView.Adapter<Purchase_RecyclerViewAdapter.MyViewHolder> {

    Context context;
    ArrayList<PurchaseModel> purchaseModels;

    public Purchase_RecyclerViewAdapter(Context context, ArrayList<PurchaseModel> purchaseModels){
        this.context = context;
        this.purchaseModels = purchaseModels;
    }
    @NonNull
    @Override
    public Purchase_RecyclerViewAdapter.MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        LayoutInflater inflater = LayoutInflater.from(context);
        View view = inflater.inflate(R.layout.item_purchase, parent, false);
        return new Purchase_RecyclerViewAdapter.MyViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull Purchase_RecyclerViewAdapter.MyViewHolder holder, int position) {
        holder.textViewTitle.setText(purchaseModels.get(position).getTitle());
        holder.textViewDate.setText(purchaseModels.get(position).getDate());
        holder.textViewStatus.setText(purchaseModels.get(position).getStatus());
        holder.imageView.setImageResource(purchaseModels.get(position).getImage());

        holder.cardView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                //implement onClick
                Intent intent = new Intent(context.getApplicationContext(), OrderedItemActivity.class);
                // put extra details for the item
                intent.putExtra("ITEM", 1);
                context.startActivity(intent);
            }
        });
    }

    @Override
    public int getItemCount() {
        return purchaseModels.size();
    }

    public static class MyViewHolder extends RecyclerView.ViewHolder{

        private ImageView imageView;
        private TextView textViewTitle, textViewDate, textViewStatus;
        private CardView cardView;


        public MyViewHolder(@NonNull View itemView) {
            super(itemView);

            imageView = itemView.findViewById(R.id.purchase_image);
            textViewTitle = itemView.findViewById(R.id.purchase_title);
            textViewDate = itemView.findViewById(R.id.purchase_date);
            textViewStatus = itemView.findViewById(R.id.purchase_status);
            cardView = (CardView) itemView.findViewById(R.id.cardView_purchase);
        }
    }
}
