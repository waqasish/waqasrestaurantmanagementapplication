package com.example.restaurantmanagementapplication;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

public class FoodMenuAdapter extends RecyclerView.Adapter<FoodMenuAdapter.ViewHolder> {

    private ArrayList<FoodItem> list;
    private OnFoodItemClickListener listener;

    public interface OnFoodItemClickListener {
        void onEditClick(int position, FoodItem item);
        void onDeleteClick(int position, FoodItem item);
    }

    public FoodMenuAdapter(ArrayList<FoodItem> list) {
        this.list = list;
    }

    public void setOnFoodItemClickListener(OnFoodItemClickListener listener) {
        this.listener = listener;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_food_menu, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        FoodItem item = list.get(position);
        holder.tvName.setText(item.name);
        holder.tvDesc.setText(item.description);
        holder.tvPrice.setText("HK$ " + item.priceHKD);


        int imageRes = holder.itemView.getContext().getResources()
                .getIdentifier(item.imageName, "drawable", holder.itemView.getContext().getPackageName());
        if (imageRes != 0) {
            holder.ivImage.setImageResource(imageRes);
        }

        holder.btnEdit.setOnClickListener(v -> {
            if (listener != null) {
                listener.onEditClick(position, item);
            }
        });

        holder.btnDelete.setOnClickListener(v -> {
            if (listener != null) {
                listener.onDeleteClick(position, item);
            }
        });
    }

    @Override
    public int getItemCount() { return list.size(); }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvName, tvDesc, tvPrice, btnEdit, btnDelete;
        ImageView ivImage;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            ivImage = itemView.findViewById(R.id.ivFoodImage);
            tvName = itemView.findViewById(R.id.tvFoodName);
            tvDesc = itemView.findViewById(R.id.tvFoodDescription);
            tvPrice = itemView.findViewById(R.id.tvFoodPrice);
            btnEdit = itemView.findViewById(R.id.btnEditFood);
            btnDelete = itemView.findViewById(R.id.btnDeleteFood);
        }
    }
}