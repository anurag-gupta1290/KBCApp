package com.example.myfoodapp;

import java.io.Serializable;

public class FoodItem implements Serializable {
    private String name;
    private String description;
    private double price;
    private double rating;
    private int quantity; // New field for quantity

    public FoodItem(String name, String description, double price, double rating) {
        this.name = name;
        this.description = description;
        this.price = price;
        this.rating = rating;
        this.quantity = 1; // Default quantity
    }

    // Getters and setters
    public String getName() { return name; }
    public String getDescription() { return description; }
    public double getPrice() { return price; }
    public double getRating() { return rating; }
    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }

    // Calculate total price for this item
    public double getTotalPrice() {
        return price * quantity;
    }
}