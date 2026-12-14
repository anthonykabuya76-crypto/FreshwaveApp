
package com.example.freshwaveapp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class BookingConfirmationActivity extends AppCompatActivity {

    TextView tvConfirmName, tvConfirmPhone, tvConfirmQuantity;
    TextView tvConfirmMethod, tvConfirmLocation, tvConfirmDate;
    TextView tvConfirmInstructions, tvConfirmTotal;

    Button btnConfirmBooking, btnEditBooking;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_booking_confirmation);

        tvConfirmName = findViewById(R.id.tvConfirmName);
        tvConfirmPhone = findViewById(R.id.tvConfirmPhone);
        tvConfirmQuantity = findViewById(R.id.tvConfirmQuantity);
        tvConfirmMethod = findViewById(R.id.tvConfirmMethod);
        tvConfirmLocation = findViewById(R.id.tvConfirmLocation);
        tvConfirmDate = findViewById(R.id.tvConfirmDate);
        tvConfirmInstructions = findViewById(R.id.tvConfirmInstructions);
        tvConfirmTotal = findViewById(R.id.tvConfirmTotal);

        btnConfirmBooking = findViewById(R.id.btnConfirmBooking);
        btnEditBooking = findViewById(R.id.btnEditBooking);

        // Receive booking details from BookingActivity
        int quantity = getIntent().getIntExtra("quantity", 1);
        int total = getIntent().getIntExtra("total", 450);

        String name = getIntent().getStringExtra("name");
        String phone = getIntent().getStringExtra("phone");
        String method = getIntent().getStringExtra("method");
        String location = getIntent().getStringExtra("location");
        String date = getIntent().getStringExtra("date");
        String instructions = getIntent().getStringExtra("instructions");

        tvConfirmName.setText("Customer: " + name);
        tvConfirmPhone.setText("Phone: " + phone);
        tvConfirmQuantity.setText("Baskets: " + quantity);
        tvConfirmMethod.setText("Collection method: " + method);
        tvConfirmLocation.setText("Location: " + location);
        tvConfirmDate.setText("Preferred date: " + date);

        if (instructions == null || instructions.trim().isEmpty()) {
            tvConfirmInstructions.setText("Special instructions: None");
        } else {
            tvConfirmInstructions.setText("Special instructions: " + instructions);
        }

        tvConfirmTotal.setText("Total: KSh " + total);

        btnConfirmBooking.setOnClickListener(v -> {

            Toast.makeText(this,
                    "Booking received successfully!",
                    Toast.LENGTH_SHORT).show();

            Intent intent = new Intent(
                    BookingConfirmationActivity.this,
                    DashboardActivity.class
            );

            intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP
                    | Intent.FLAG_ACTIVITY_SINGLE_TOP);

            startActivity(intent);
            finish();
        });

        btnEditBooking.setOnClickListener(v -> finish());
    }
}
