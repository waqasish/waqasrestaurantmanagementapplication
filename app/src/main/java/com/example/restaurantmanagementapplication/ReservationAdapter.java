package com.example.restaurantmanagementapplication;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

public class ReservationAdapter extends RecyclerView.Adapter<ReservationAdapter.ViewHolder> {

    private ArrayList<Reservation> list;
    private OnReservationClickListener listener;

    public interface OnReservationClickListener {
        void onEditClick(int position, Reservation reservation);
        void onCancelClick(int position, Reservation reservation);
    }

    public ReservationAdapter(ArrayList<Reservation> list) {
        this.list = list;
    }

    public void setOnReservationClickListener(OnReservationClickListener listener) {
        this.listener = listener;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_reservation, parent, false);
        return new ViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder h, int p) {
        Reservation r = list.get(p);
        h.tvDateTime.setText(r.dateTime);
        h.tvName.setText(r.name);
        h.tvTable.setText(r.table);

        h.btnEdit.setOnClickListener(v -> {
            if (listener != null) {
                listener.onEditClick(p, r);
            }
        });

        h.btnCancel.setOnClickListener(v -> {
            if (listener != null) {
                listener.onCancelClick(p, r);
            }
        });
    }

    @Override
    public int getItemCount() { return list.size(); }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvDateTime, tvName, tvTable, btnEdit, btnCancel;
        public ViewHolder(@NonNull View v) {
            super(v);
            tvDateTime = v.findViewById(R.id.tvDateTime);
            tvName = v.findViewById(R.id.tvName);
            tvTable = v.findViewById(R.id.tvTable);
            btnEdit = v.findViewById(R.id.btnEditReservation);
            btnCancel = v.findViewById(R.id.btnCancelReservation);
        }
    }
}