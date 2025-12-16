package com.example.myfoodapp;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.RatingBar;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import java.util.ArrayList;
import java.util.Locale;

public class FoodAdapter extends ArrayAdapter<FoodItem> {

    private OnOrderClickListener orderClickListener;

    public interface OnOrderClickListener {
        void onOrderClick(FoodItem foodItem, int quantity);
    }

    public FoodAdapter(Context context, ArrayList<FoodItem> foodList, OnOrderClickListener orderClickListener) {
        super(context, 0, foodList);
        this.orderClickListener = orderClickListener;
    }

    @NonNull
    @Override
    public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
        ViewHolder holder;

        if (convertView == null) {
            convertView = LayoutInflater.from(getContext()).inflate(
                    R.layout.item_food, parent, false);
            holder = new ViewHolder(convertView);
            convertView.setTag(holder);
        } else {
            holder = (ViewHolder) convertView.getTag();
        }

        FoodItem currentFood = getItem(position);

        if (currentFood != null) {
            holder.foodName.setText(currentFood.getName());
            holder.foodDescription.setText(currentFood.getDescription());
            holder.foodPrice.setText(String.format(Locale.getDefault(), "₹%.2f", currentFood.getPrice()));
            holder.foodRating.setRating((float) currentFood.getRating());

            holder.orderButton.setOnClickListener(v -> {
                showQuantityDialog(currentFood, position);
            });
        }

        return convertView;
    }

    private void showQuantityDialog(FoodItem foodItem, int position) {
        AlertDialog.Builder builder = new AlertDialog.Builder(getContext());
        builder.setTitle("Select Quantity for " + foodItem.getName());

        String[] quantities = {"1", "2", "3", "4", "5", "6", "7", "8", "9", "10"};
        builder.setItems(quantities, (dialog, which) -> {
            int quantity = Integer.parseInt(quantities[which]);

            // Update the food item with selected quantity
            foodItem.setQuantity(quantity);

            if (orderClickListener != null) {
                orderClickListener.onOrderClick(foodItem, quantity);
            }
        });

        builder.setNegativeButton("Cancel", null);
        builder.show();
    }

    // ViewHolder class for better performance
    private static class ViewHolder {
        TextView foodName, foodDescription, foodPrice;
        RatingBar foodRating;
        Button orderButton;

        ViewHolder(View view) {
            foodName = view.findViewById(R.id.foodName);
            foodDescription = view.findViewById(R.id.foodDescription);
            foodPrice = view.findViewById(R.id.foodPrice);
            foodRating = view.findViewById(R.id.foodRating);
            orderButton = view.findViewById(R.id.orderButton);
        }
    }
}