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
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import java.util.ArrayList;

public class FoodMenuManagementActivity extends AppCompatActivity implements FoodMenuAdapter.OnFoodItemClickListener {

    private RecyclerView rv;
    private FoodMenuAdapter adapter;
    private ArrayList<FoodItem> foodList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_food_menu_management);

        BottomNavigationView bottomNav = findViewById(R.id.bottomNavigation);
        bottomNav.setSelectedItemId(R.id.nav_food);

        rv = findViewById(R.id.rvMenuItems);
        rv.setLayoutManager(new GridLayoutManager(this, 2));

        foodList = new ArrayList<>();
        foodList.add(new FoodItem("Grilled Salmon", "Fresh Atlantic salmon with lemon butter & herbs", "placeholder_food", 268));
        foodList.add(new FoodItem("Wagyu Beef Burger", "A5 Japanese wagyu patty, truffle mayo", "placeholder_food", 388));
        foodList.add(new FoodItem("Lobster Bisque", "Rich creamy soup with fresh lobster", "placeholder_food", 198));
        foodList.add(new FoodItem("Truffle Pasta", "Handmade tagliatelle with black truffle", "placeholder_food", 298));
        foodList.add(new FoodItem("Tiramisu", "Classic Italian dessert", "placeholder_food", 98));
        foodList.add(new FoodItem("Caesar Salad", "Romaine lettuce, parmesan", "placeholder_food", 128));
        foodList.add(new FoodItem("Ribeye Steak 300g", "Australian grain-fed with pepper sauce", "placeholder_food", 488));
        foodList.add(new FoodItem("Sashimi Platter", "Fresh tuna, salmon, hamachi", "placeholder_food", 458));

        adapter = new FoodMenuAdapter(foodList);
        adapter.setOnFoodItemClickListener(this);
        rv.setAdapter(adapter);

        FloatingActionButton fabAddItem = findViewById(R.id.fabAddItem);
        fabAddItem.setOnClickListener(v -> showAddEditDialog(-1, null));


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

    private void showAddEditDialog(int position, FoodItem existingItem) {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        View dialogView = LayoutInflater.from(this).inflate(R.layout.dialog_food_item, null);
        builder.setView(dialogView);

        EditText etName = dialogView.findViewById(R.id.etFoodName);
        EditText etDescription = dialogView.findViewById(R.id.etFoodDescription);
        EditText etPrice = dialogView.findViewById(R.id.etFoodPrice);

        String dialogTitle = "Add Food Item";
        if (existingItem != null) {
            dialogTitle = "Edit Food Item";
            etName.setText(existingItem.name);
            etDescription.setText(existingItem.description);
            etPrice.setText(String.valueOf(existingItem.priceHKD));
        }

        builder.setTitle(dialogTitle)
                .setPositiveButton("Save", null)
                .setNegativeButton("Cancel", null);

        AlertDialog dialog = builder.create();
        dialog.show();
        
        // Override the positive button to prevent auto-dismissal on validation failure
        dialog.getButton(AlertDialog.BUTTON_POSITIVE).setOnClickListener(v -> {
            String name = etName.getText().toString().trim();
            String description = etDescription.getText().toString().trim();
            String priceStr = etPrice.getText().toString().trim();

            if (TextUtils.isEmpty(name)) {
                etName.setError("Name is required");
                etName.requestFocus();
                return;
            }
            if (TextUtils.isEmpty(description)) {
                etDescription.setError("Description is required");
                etDescription.requestFocus();
                return;
            }
            if (TextUtils.isEmpty(priceStr)) {
                etPrice.setError("Price is required");
                etPrice.requestFocus();
                return;
            }

            try {
                int price = Integer.parseInt(priceStr);
                if (position == -1) {
                    // Add new item
                    foodList.add(new FoodItem(name, description, "placeholder_food", price));
                    adapter.notifyItemInserted(foodList.size() - 1);
                    Toast.makeText(this, "Food item added", Toast.LENGTH_SHORT).show();
                } else {
                    // Update existing item
                    FoodItem item = foodList.get(position);
                    item.name = name;
                    item.description = description;
                    item.priceHKD = price;
                    adapter.notifyItemChanged(position);
                    Toast.makeText(this, "Food item updated", Toast.LENGTH_SHORT).show();
                }
                dialog.dismiss();
            } catch (NumberFormatException e) {
                etPrice.setError("Invalid price");
                etPrice.requestFocus();
            }
        });
    }

    @Override
    public void onEditClick(int position, FoodItem item) {
        showAddEditDialog(position, item);
    }

    @Override
    public void onDeleteClick(int position, FoodItem item) {
        new AlertDialog.Builder(this)
                .setTitle("Delete Food Item")
                .setMessage("Are you sure you want to delete \"" + item.name + "\"?")
                .setPositiveButton("Delete", (dialog, which) -> {
                    foodList.remove(position);
                    adapter.notifyItemRemoved(position);
                    Toast.makeText(this, "Food item deleted", Toast.LENGTH_SHORT).show();
                })
                .setNegativeButton("Cancel", null)
                .show();
    }
}