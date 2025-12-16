package com.example.myfoodapp;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.Locale;

public class BillItemAdapter extends ArrayAdapter<FoodItem> {

    public BillItemAdapter(Context context, ArrayList<FoodItem> orderList) {
        super(context, 0, orderList);
    }

    @NonNull
    @Override
    public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
        if (convertView == null) {
            convertView = LayoutInflater.from(getContext()).inflate(
                    R.layout.item_bill_row, parent, false);
        }

        FoodItem currentItem = getItem(position);

        if (currentItem != null) {
            TextView tvItemName = convertView.findViewById(R.id.tvItemName);
            TextView tvItemQuantity = convertView.findViewById(R.id.tvItemQuantity);
            TextView tvItemPrice = convertView.findViewById(R.id.tvItemPrice);
            TextView tvItemTotal = convertView.findViewById(R.id.tvItemTotal);

            tvItemName.setText(currentItem.getName());
            tvItemQuantity.setText("Qty: " + currentItem.getQuantity());
            tvItemPrice.setText(String.format(Locale.getDefault(), "₹%.2f", currentItem.getPrice()));
            tvItemTotal.setText(String.format(Locale.getDefault(), "₹%.2f", currentItem.getTotalPrice()));
        }

        return convertView;
    }
}