
package com.example.freshwaveapp;

import android.app.DatePickerDialog;
import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.Calendar;

public class BookingActivity extends AppCompatActivity {

    EditText etBasketQuantity, etCustomerName, etCustomerPhone,
            etCustomerLocation, etInstructions;

    RadioGroup rgDeliveryMethod;
    TextView tvTotalPrice;

    Button btnSubmitBooking, btnServiceDate;

    String selectedDate = "";

    final int PRICE_PER_BASKET = 450;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_booking);

        etBasketQuantity = findViewById(R.id.etBasketQuantity);
        etCustomerName = findViewById(R.id.etCustomerName);
        etCustomerPhone = findViewById(R.id.etCustomerPhone);
        etCustomerLocation = findViewById(R.id.etCustomerLocation);
        etInstructions = findViewById(R.id.etInstructions);

        rgDeliveryMethod = findViewById(R.id.rgDeliveryMethod);
        tvTotalPrice = findViewById(R.id.tvTotalPrice);

        btnSubmitBooking = findViewById(R.id.btnSubmitBooking);
        btnServiceDate = findViewById(R.id.btnServiceDate);

        etBasketQuantity.setText("1");
        updateTotal();

        // Update total price immediately
        etBasketQuantity.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start,
                                          int count, int after) {
            }

            @Override
            public void onTextChanged(CharSequence s, int start,
                                      int before, int count) {
                updateTotal();
            }

            @Override
            public void afterTextChanged(Editable s) {
            }
        });

        // Open calendar
        btnServiceDate.setOnClickListener(v -> {
            Calendar calendar = Calendar.getInstance();

            int year = calendar.get(Calendar.YEAR);
            int month = calendar.get(Calendar.MONTH);
            int day = calendar.get(Calendar.DAY_OF_MONTH);

            DatePickerDialog datePicker = new DatePickerDialog(
                    BookingActivity.this,
                    (view, selectedYear, selectedMonth, selectedDay) -> {

                        selectedDate = selectedDay + "/"
                                + (selectedMonth + 1) + "/"
                                + selectedYear;

                        btnServiceDate.setText(selectedDate);
                    },
                    year, month, day
            );

            // Prevent selecting dates in the past
            datePicker.getDatePicker().setMinDate(
                    System.currentTimeMillis()
            );

            datePicker.show();
        });

        btnSubmitBooking.setOnClickListener(v -> submitBooking());
    }

    private void updateTotal() {

        String quantityText =
                etBasketQuantity.getText().toString().trim();

        if (quantityText.isEmpty()) {
            tvTotalPrice.setText("Total: KSh 0");
            return;
        }

        try {
            int quantity = Integer.parseInt(quantityText);

            if (quantity < 1) {
                tvTotalPrice.setText("Enter at least 1 basket");
            } else if (quantity > Integer.MAX_VALUE / PRICE_PER_BASKET) {
                tvTotalPrice.setText("Quantity is too large");
            } else {
                int total = quantity * PRICE_PER_BASKET;
                tvTotalPrice.setText("Total: KSh " + total);
            }

        } catch (NumberFormatException e) {
            tvTotalPrice.setText("Enter a valid quantity");
        }
    }

    private void submitBooking() {

        String quantityText =
                etBasketQuantity.getText().toString().trim();

        String name = etCustomerName.getText().toString().trim();
        String phone = etCustomerPhone.getText().toString().trim();
        String location = etCustomerLocation.getText().toString().trim();
        String instructions = etInstructions.getText().toString().trim();
        String date = selectedDate;

        if (quantityText.isEmpty() || name.isEmpty()
                || phone.isEmpty() || location.isEmpty()
                || date.isEmpty()
                || rgDeliveryMethod.getCheckedRadioButtonId() == -1) {

            Toast.makeText(this,
                    "Please complete all required fields",
                    Toast.LENGTH_SHORT).show();
            return;
        }

        int quantity;

        try {
            quantity = Integer.parseInt(quantityText);

            if (quantity < 1 ||
                    quantity > Integer.MAX_VALUE / PRICE_PER_BASKET) {
                Toast.makeText(this,
                        "Please enter a valid basket quantity",
                        Toast.LENGTH_SHORT).show();
                return;
            }

        } catch (NumberFormatException e) {
            Toast.makeText(this,
                    "Please enter a valid basket quantity",
                    Toast.LENGTH_SHORT).show();
            return;
        }

        int total = quantity * PRICE_PER_BASKET;

        int selectedMethodId =
                rgDeliveryMethod.getCheckedRadioButtonId();

        String method;

        if (selectedMethodId == R.id.rbPickup) {
            method = "Pickup from my location";
        } else {
            method = "Customer drop-off";
        }

        Intent intent = new Intent(
                BookingActivity.this,
                BookingConfirmationActivity.class
        );

        intent.putExtra("quantity", quantity);
        intent.putExtra("total", total);
        intent.putExtra("name", name);
        intent.putExtra("phone", phone);
        intent.putExtra("location", location);
        intent.putExtra("date", date);
        intent.putExtra("instructions", instructions);
        intent.putExtra("method", method);

        startActivity(intent);
    }
}
