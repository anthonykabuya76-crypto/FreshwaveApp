
package com.example.freshwaveapp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class ProfileActivity extends AppCompatActivity {

    EditText etProfileName, etProfilePhone, etProfileEmail;
    TextView tvProfileName;

    Button btnSaveProfile, btnLogout, btnProfileBack;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile);

        etProfileName = findViewById(R.id.etProfileName);
        etProfilePhone = findViewById(R.id.etProfilePhone);
        etProfileEmail = findViewById(R.id.etProfileEmail);

        tvProfileName = findViewById(R.id.tvProfileName);

        btnSaveProfile = findViewById(R.id.btnSaveProfile);
        btnLogout = findViewById(R.id.btnLogout);
        btnProfileBack = findViewById(R.id.btnProfileBack);

        btnSaveProfile.setOnClickListener(v -> {

            String name = etProfileName.getText().toString().trim();
            String phone = etProfilePhone.getText().toString().trim();
            String email = etProfileEmail.getText().toString().trim();

            if (name.isEmpty() || phone.isEmpty() || email.isEmpty()) {

                Toast.makeText(this,
                        "Please complete all fields",
                        Toast.LENGTH_SHORT).show();

            } else {

                tvProfileName.setText(name);

                Toast.makeText(this,
                        "Profile updated successfully!",
                        Toast.LENGTH_SHORT).show();
            }
        });

        btnProfileBack.setOnClickListener(v -> finish());

        btnLogout.setOnClickListener(v -> {

            Intent intent = new Intent(
                    ProfileActivity.this,
                    MainActivity.class
            );

            intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK
                    | Intent.FLAG_ACTIVITY_CLEAR_TASK);

            startActivity(intent);
            finish();
        });
    }
}
