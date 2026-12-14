
package com.example.freshwaveapp;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;

import androidx.appcompat.app.AppCompatActivity;

public class OwnerDashboardActivity extends AppCompatActivity {

    Button btnManageOrders, btnOwnerProfile, btnOwnerLogout;

    LinearLayout businessProfileSection;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_owner_dashboard);

        btnManageOrders = findViewById(R.id.btnManageOrders);
        btnOwnerProfile = findViewById(R.id.btnOwnerProfile);
        btnOwnerLogout = findViewById(R.id.btnOwnerLogout);

        businessProfileSection =
                findViewById(R.id.businessProfileSection);

        btnManageOrders.setOnClickListener(v -> {
            Intent intent = new Intent(
                    OwnerDashboardActivity.this,
                    OrderManagementActivity.class
            );
            startActivity(intent);
        });

        btnOwnerProfile.setOnClickListener(v -> {

            if (businessProfileSection.getVisibility() == View.GONE) {

                businessProfileSection.setVisibility(View.VISIBLE);

                btnOwnerProfile.setText("Hide Business Profile");

            } else {

                businessProfileSection.setVisibility(View.GONE);

                btnOwnerProfile.setText("Business Profile");
            }
        });

        btnOwnerLogout.setOnClickListener(v -> {

            Intent intent = new Intent(
                    OwnerDashboardActivity.this,
                    MainActivity.class
            );

            intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK
                    | Intent.FLAG_ACTIVITY_CLEAR_TASK);

            startActivity(intent);
            finish();
        });
    }
}
