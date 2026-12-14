
package com.example.freshwaveapp;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class OrderManagementActivity extends AppCompatActivity {

    Spinner spinnerOrderStatus;

    TextView tvCurrentStatus;

    Button btnUpdateOrderStatus, btnBackOwnerDashboard;

    String currentStatus = "Pending";

    String[] orderStatuses = {
            "Pending",
            "Accepted",
            "Washing",
            "Ready for Collection",
            "Completed",
            "Cancelled"
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_order_management);

        spinnerOrderStatus = findViewById(R.id.spinnerOrderStatus);
        tvCurrentStatus = findViewById(R.id.tvCurrentStatus);

        btnUpdateOrderStatus = findViewById(R.id.btnUpdateOrderStatus);
        btnBackOwnerDashboard = findViewById(R.id.btnBackOwnerDashboard);

        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_item,
                orderStatuses
        );

        adapter.setDropDownViewResource(
                android.R.layout.simple_spinner_dropdown_item
        );

        spinnerOrderStatus.setAdapter(adapter);

        spinnerOrderStatus.setSelection(0);

        btnUpdateOrderStatus.setOnClickListener(v -> {

            currentStatus = spinnerOrderStatus
                    .getSelectedItem().toString();

            tvCurrentStatus.setText(
                    "Current status: " + currentStatus
            );

            Toast.makeText(this,
                    "Status updated to " + currentStatus,
                    Toast.LENGTH_SHORT).show();
        });

        btnBackOwnerDashboard.setOnClickListener(v -> finish());
    }
}
