package com.example.myfoodapp;

import android.os.Bundle;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.button.MaterialButton;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Locale;

public class BillActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_bill);

        // Get data from intent
        ArrayList<FoodItem> orderList = (ArrayList<FoodItem>) getIntent().getSerializableExtra("order_list");
        double totalPrice = getIntent().getDoubleExtra("total_price", 0.0);

        // Calculate GST and final total
        double gst = totalPrice * 0.18; // 18% GST
        double finalTotal = totalPrice + gst;

        // Current date and time
        String currentDate = new SimpleDateFormat("dd-MM-yyyy", Locale.getDefault()).format(new Date());
        String currentTime = new SimpleDateFormat("HH:mm:ss", Locale.getDefault()).format(new Date());

        // Set values to views
        TextView tvDate = findViewById(R.id.tvDate);
        TextView tvTime = findViewById(R.id.tvTime);
        TextView tvTotal = findViewById(R.id.tvTotal);
        TextView tvGst = findViewById(R.id.tvGst);
        TextView tvFinalTotal = findViewById(R.id.tvFinalTotal);
        ListView orderItemsListView = findViewById(R.id.orderItemsListView);

        // Set date and time
        tvDate.setText(currentDate);
        tvTime.setText(currentTime);

        // Set bill amounts
        tvTotal.setText(String.format("₹%.2f", totalPrice));
        tvGst.setText(String.format("₹%.2f", gst));
        tvFinalTotal.setText(String.format("₹%.2f", finalTotal));

        // Display order items
        if (orderList != null && !orderList.isEmpty()) {
            BillItemAdapter billAdapter = new BillItemAdapter(this, orderList);
            orderItemsListView.setAdapter(billAdapter);

            // Calculate total items count
            int totalItems = 0;
            for (FoodItem item : orderList) {
                totalItems += item.getQuantity();
            }

            TextView tvOrderSummary = findViewById(R.id.tvOrderSummary);
            tvOrderSummary.setText("Order Summary (" + totalItems + " items)");
        }

        // ===== DUMMY PAYMENT FEATURE =====
        // Add a MaterialButton in your activity_bill.xml with id: btnPay
        MaterialButton btnPay = findViewById(R.id.btnPay);
        btnPay.setText("Pay ₹" + String.format("%.2f", finalTotal));

        btnPay.setOnClickListener(v -> showDummyPaymentDialog(finalTotal));
    }

    // Optional dummy payment dialog
    private void showDummyPaymentDialog(double amount) {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("UPI Payment")
                .setMessage("Proceed to pay ₹" + String.format("%.2f", amount) + " via UPI?")
                .setPositiveButton("Pay", (dialog, which) -> {
                    Toast.makeText(this, "✅ Payment Successful!", Toast.LENGTH_LONG).show();
                    finish(); // Close BillActivity after success
                })
                .setNegativeButton("Cancel", (dialog, which) ->
                        Toast.makeText(this, "❌ Payment Cancelled", Toast.LENGTH_LONG).show()
                )
                .setCancelable(false)
                .show();
    }
}
