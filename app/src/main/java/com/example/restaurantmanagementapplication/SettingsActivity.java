package com.example.restaurantmanagementapplication;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.android.material.materialswitch.MaterialSwitch;

public class SettingsActivity extends AppCompatActivity {

    private static final String PREFS_NAME = "RestaurantSettings";
    private SharedPreferences sharedPreferences;
    private MaterialSwitch switchNewReservation, switchUpdatedReservation, switchCancelledReservation;
    private MaterialSwitch switchNewMenuItem, switchEditMenuItem, switchDeleteMenuItem;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_settings);

        sharedPreferences = getSharedPreferences(PREFS_NAME, MODE_PRIVATE);

        BottomNavigationView bottomNav = findViewById(R.id.bottomNavigation);
        bottomNav.setSelectedItemId(R.id.nav_settings);

        // Initialize switches
        switchNewReservation = findViewById(R.id.switchNewReservation);
        switchUpdatedReservation = findViewById(R.id.switchUpdatedReservation);
        switchCancelledReservation = findViewById(R.id.switchCancelledReservation);
        switchNewMenuItem = findViewById(R.id.switchNewMenuItem);
        switchEditMenuItem = findViewById(R.id.switchEditMenuItem);
        switchDeleteMenuItem = findViewById(R.id.switchDeleteMenuItem);

        // Load saved preferences
        loadSettings();

        // Set listeners to save preferences when changed
        switchNewReservation.setOnCheckedChangeListener((buttonView, isChecked) -> saveSetting("newReservation", isChecked));
        switchUpdatedReservation.setOnCheckedChangeListener((buttonView, isChecked) -> saveSetting("updatedReservation", isChecked));
        switchCancelledReservation.setOnCheckedChangeListener((buttonView, isChecked) -> saveSetting("cancelledReservation", isChecked));
        switchNewMenuItem.setOnCheckedChangeListener((buttonView, isChecked) -> saveSetting("newMenuItem", isChecked));
        switchEditMenuItem.setOnCheckedChangeListener((buttonView, isChecked) -> saveSetting("editMenuItem", isChecked));
        switchDeleteMenuItem.setOnCheckedChangeListener((buttonView, isChecked) -> saveSetting("deleteMenuItem", isChecked));

        bottomNav.setOnItemSelectedListener(item -> {
            int id = item.getItemId();

            if (id == R.id.nav_home) {
                startActivity(new Intent(this, StaffHomeActivity.class));
                overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out);
                finish();
                return true;
            }
            else if (id == R.id.nav_food) {
                startActivity(new Intent(this, FoodMenuManagementActivity.class));
                overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out);
                finish();
                return true;
            }
            else if (id == R.id.nav_reservations) {
                startActivity(new Intent(this, ReservationManagementActivity.class));
                overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out);
                finish();
                return true;
            }
            else if (id == R.id.nav_settings) {
                return true;
            }
            return false;
        });
    }

    private void loadSettings() {
        switchNewReservation.setChecked(sharedPreferences.getBoolean("newReservation", true));
        switchUpdatedReservation.setChecked(sharedPreferences.getBoolean("updatedReservation", true));
        switchCancelledReservation.setChecked(sharedPreferences.getBoolean("cancelledReservation", true));
        switchNewMenuItem.setChecked(sharedPreferences.getBoolean("newMenuItem", true));
        switchEditMenuItem.setChecked(sharedPreferences.getBoolean("editMenuItem", true));
        switchDeleteMenuItem.setChecked(sharedPreferences.getBoolean("deleteMenuItem", true));
    }

    private void saveSetting(String key, boolean value) {
        SharedPreferences.Editor editor = sharedPreferences.edit();
        editor.putBoolean(key, value);
        editor.apply();
    }
}