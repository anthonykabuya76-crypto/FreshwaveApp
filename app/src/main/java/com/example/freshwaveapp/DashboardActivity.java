
package com.example.freshwaveapp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class DashboardActivity extends AppCompatActivity {

    TextView tvWelcome;
    Button btnBookLaundry, btnMyOrders, btnProfile;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dashboard);

        tvWelcome = findViewById(R.id.tvWelcome);
        btnBookLaundry = findViewById(R.id.btnBookLaundry);
        btnMyOrders = findViewById(R.id.btnMyOrders);
        btnProfile = findViewById(R.id.btnProfile);

        btnBookLaundry.setOnClickListener(v -> {
            Intent intent = new Intent(
                    DashboardActivity.this,
                    BookingActivity.class
            );
            startActivity(intent);
        });

        btnMyOrders.setOnClickListener(v -> {
            Intent intent = new Intent(
                    DashboardActivity.this,
                    MyOrdersActivity.class
            );
            startActivity(intent);
        });

        btnProfile.setOnClickListener(v -> {
            Intent intent = new Intent(
                    DashboardActivity.this,
                    ProfileActivity.class
            );
            startActivity(intent);
        });
    }
}
