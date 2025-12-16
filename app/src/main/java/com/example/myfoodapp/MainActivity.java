package com.example.myfoodapp;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.card.MaterialCardView;
import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    ListView listView;
    ArrayList<FoodItem> foodList;
    ArrayList<FoodItem> orderList;
    FoodAdapter adapter;
    TextView totalTextView, itemCountTextView;
    Button viewBillButton;
    MaterialCardView orderSummaryCard;
    double totalPrice = 0.0;
    int totalItems = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        initializeViews();
        setupFoodList();
        setupAdapter();
        setupClickListeners();
    }

    private void initializeViews() {
        listView = findViewById(R.id.foodListView);
        totalTextView = findViewById(R.id.totalTextView);
        itemCountTextView = findViewById(R.id.itemCountTextView); // Add this TextView in XML
        viewBillButton = findViewById(R.id.viewBillButton);
        orderSummaryCard = findViewById(R.id.orderSummaryCard);

        foodList = new ArrayList<>();
        orderList = new ArrayList<>();
    }

    private void setupFoodList() {
        // Enhanced food items with ratings
        foodList.add(new FoodItem("Margherita Pizza", "Fresh tomato sauce, mozzarella, and basil", 212.99, 4.5));
        foodList.add(new FoodItem("Cheese Burger", "Beef patty with cheese, lettuce, and special sauce", 228.99, 4.2));
        foodList.add(new FoodItem("Alfredo Pasta", "Creamy Alfredo sauce with fettuccine pasta", 110.49, 4.7));
        foodList.add(new FoodItem("French Fries", "Crispy golden fries with sea salt", 223.99, 4.0));
        foodList.add(new FoodItem("Veggie Sandwich", "Fresh vegetables with mayo and whole wheat bread", 116.99, 4.3));
        foodList.add(new FoodItem("Caesar Salad", "Fresh romaine lettuce with Caesar dressing", 117.49, 4.1));
        foodList.add(new FoodItem("Fruit Smoothie", "Mixed berries with yogurt and honey", 114.99, 4.4));
        foodList.add(new FoodItem("Chocolate Cake", "Rich chocolate cake with frosting", 335.49, 4.6));
    }

    private void setupAdapter() {
        adapter = new FoodAdapter(this, foodList, new FoodAdapter.OnOrderClickListener() {
            @Override
            public void onOrderClick(FoodItem foodItem, int quantity) {
                addToOrder(foodItem, quantity);
            }
        });

        listView.setAdapter(adapter);
    }

    private void setupClickListeners() {
        viewBillButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (orderList.isEmpty()) {
                    showToast("Please add items to your order first!");
                    return;
                }
                openBillActivity();
            }
        });
    }

    private void addToOrder(FoodItem foodItem, int quantity) {
        // Check if item already exists in order
        boolean itemExists = false;
        for (FoodItem item : orderList) {
            if (item.getName().equals(foodItem.getName())) {
                // Update existing item quantity
                item.setQuantity(item.getQuantity() + quantity);
                itemExists = true;
                break;
            }
        }

        if (!itemExists) {
            // Add new item to order
            FoodItem orderedItem = new FoodItem(
                    foodItem.getName(),
                    foodItem.getDescription(),
                    foodItem.getPrice(),
                    foodItem.getRating()
            );
            orderedItem.setQuantity(quantity);
            orderList.add(orderedItem);
        }

        // Update totals
        totalItems += quantity;
        totalPrice += foodItem.getPrice() * quantity;

        updateOrderSummary();
        showSuccessToast("Added " + quantity + " x " + foodItem.getName());

        // Add animation effect
        animateAddToCart();
    }

    private void updateOrderSummary() {
        totalTextView.setText(String.format("₹%.2f", totalPrice));
        itemCountTextView.setText(totalItems + " items"); // Update item count

        // Show order summary card when items are added
        if (orderList.size() > 0) {
            orderSummaryCard.setVisibility(View.VISIBLE);
        }
    }

    private void openBillActivity() {
        Intent intent = new Intent(MainActivity.this, BillActivity.class);
        intent.putExtra("order_list", orderList);
        intent.putExtra("total_price", totalPrice);
        startActivity(intent);
    }

    private void showToast(String message) {
        Toast.makeText(MainActivity.this, message, Toast.LENGTH_SHORT).show();
    }

    private void showSuccessToast(String message) {
        Toast.makeText(MainActivity.this, "✅ " + message, Toast.LENGTH_SHORT).show();
    }

    private void animateAddToCart() {
        viewBillButton.animate()
                .scaleX(1.1f)
                .scaleY(1.1f)
                .setDuration(150)
                .withEndAction(() -> viewBillButton.animate()
                        .scaleX(1.0f)
                        .scaleY(1.0f)
                        .setDuration(150))
                .start();
    }

    @Override
    protected void onResume() {
        super.onResume();
        // Reset order when returning from bill activity
        if (orderList != null && !orderList.isEmpty()) {
            resetOrder();
        }
    }

    private void resetOrder() {
        totalPrice = 0.0;
        totalItems = 0;
        orderList.clear();
        orderSummaryCard.setVisibility(View.GONE);
        totalTextView.setText("₹0.00");
        itemCountTextView.setText("0 items");

        // Reset quantities in food list
        for (FoodItem item : foodList) {
            item.setQuantity(1);
        }
    }
}