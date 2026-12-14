
package com.example.freshwaveapp;

import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

public class MyOrdersActivity extends AppCompatActivity {

    Button btnBackToDashboard;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_my_orders);

        btnBackToDashboard = findViewById(R.id.btnBackToDashboard);

        btnBackToDashboard.setOnClickListener(v -> finish());
    }
}
