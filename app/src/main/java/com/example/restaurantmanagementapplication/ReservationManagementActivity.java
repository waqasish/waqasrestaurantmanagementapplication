package com.example.restaurantmanagementapplication;

import android.app.AlertDialog;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import java.util.ArrayList;

public class ReservationManagementActivity extends AppCompatActivity implements ReservationAdapter.OnReservationClickListener {

    private RecyclerView rv;
    private ReservationAdapter adapter;
    private ArrayList<Reservation> reservationList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_reservation_management);

        BottomNavigationView bottomNav = findViewById(R.id.bottomNavigation);
        bottomNav.setSelectedItemId(R.id.nav_reservations);

        rv = findViewById(R.id.rvReservations);
        rv.setLayoutManager(new LinearLayoutManager(this));

        reservationList = new ArrayList<>();
        reservationList.add(new Reservation("16 Nov, 7:30 PM", "Ahmed Khan", "Table 3"));
        reservationList.add(new Reservation("16 Nov, 8:00 PM", "Emily Wong", "Table 8"));
        reservationList.add(new Reservation("16 Nov, 9:15 PM", "David Chen", "Table 12"));
        reservationList.add(new Reservation("17 Nov, 6:30 PM", "Sarah Lim", "Table 5"));
        reservationList.add(new Reservation("17 Nov, 8:45 PM", "Michael Lau", "Table 10"));

        adapter = new ReservationAdapter(reservationList);
        adapter.setOnReservationClickListener(this);
        rv.setAdapter(adapter);

        FloatingActionButton fabAddReservation = findViewById(R.id.fabAddReservation);
        fabAddReservation.setOnClickListener(v -> showAddEditDialog(-1, null));

        bottomNav.setOnItemSelectedListener(item -> {
            int id = item.getItemId();

            if (id == R.id.nav_home) {
                startActivity(new Intent(this, StaffHomeActivity.class));
                overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out);
                finish();
                return true;
            }
            if (id == R.id.nav_food) {
                startActivity(new Intent(this, FoodMenuManagementActivity.class));
                overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out);
                finish();
                return true;
            }
            if (id == R.id.nav_reservations) {
                startActivity(new Intent(this, ReservationManagementActivity.class));
                overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out);
                finish();
                return true;
            }
            if (id == R.id.nav_settings) {
                startActivity(new Intent(this, SettingsActivity.class));
                overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out);
                finish();
                return true;
            }

            return false;
        });
    }

    private void showAddEditDialog(int position, Reservation existingReservation) {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        View dialogView = LayoutInflater.from(this).inflate(R.layout.dialog_reservation, null);
        builder.setView(dialogView);

        EditText etDateTime = dialogView.findViewById(R.id.etDateTime);
        EditText etName = dialogView.findViewById(R.id.etReservationName);
        EditText etTable = dialogView.findViewById(R.id.etTable);

        String dialogTitle = "Add Reservation";
        if (existingReservation != null) {
            dialogTitle = "Edit Reservation";
            etDateTime.setText(existingReservation.dateTime);
            etName.setText(existingReservation.name);
            etTable.setText(existingReservation.table);
        }

        builder.setTitle(dialogTitle)
                .setPositiveButton("Save", null)
                .setNegativeButton("Cancel", null);

        AlertDialog dialog = builder.create();
        dialog.show();
        
        // Override the positive button to prevent auto-dismissal on validation failure
        dialog.getButton(AlertDialog.BUTTON_POSITIVE).setOnClickListener(v -> {
            String dateTime = etDateTime.getText().toString().trim();
            String name = etName.getText().toString().trim();
            String table = etTable.getText().toString().trim();

            if (TextUtils.isEmpty(dateTime)) {
                etDateTime.setError("Date/Time is required");
                etDateTime.requestFocus();
                return;
            }
            if (TextUtils.isEmpty(name)) {
                etName.setError("Name is required");
                etName.requestFocus();
                return;
            }
            if (TextUtils.isEmpty(table)) {
                etTable.setError("Table is required");
                etTable.requestFocus();
                return;
            }

            if (position == -1) {
                // Add new reservation
                reservationList.add(new Reservation(dateTime, name, table));
                adapter.notifyItemInserted(reservationList.size() - 1);
                Toast.makeText(this, "Reservation added", Toast.LENGTH_SHORT).show();
            } else {
                // Update existing reservation
                Reservation reservation = reservationList.get(position);
                reservation.dateTime = dateTime;
                reservation.name = name;
                reservation.table = table;
                adapter.notifyItemChanged(position);
                Toast.makeText(this, "Reservation updated", Toast.LENGTH_SHORT).show();
            }
            dialog.dismiss();
        });
    }

    @Override
    public void onEditClick(int position, Reservation reservation) {
        showAddEditDialog(position, reservation);
    }

    @Override
    public void onCancelClick(int position, Reservation reservation) {
        new AlertDialog.Builder(this)
                .setTitle("Cancel Reservation")
                .setMessage("Are you sure you want to cancel the reservation for \"" + reservation.name + "\"?")
                .setPositiveButton("Cancel Reservation", (dialog, which) -> {
                    reservationList.remove(position);
                    adapter.notifyItemRemoved(position);
                    Toast.makeText(this, "Reservation cancelled", Toast.LENGTH_SHORT).show();
                })
                .setNegativeButton("Keep", null)
                .show();
    }
}