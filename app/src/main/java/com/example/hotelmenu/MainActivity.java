package com.example.hotelmenu;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    // Declare buttons
    private Button btnPizza, btnChicken, btnSalad, btnBurger;
    private Button btnPasta, btnFish, btnSoup, btnCake;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Initialize buttons using findViewById
        initializeButtons();

        // Set up click listeners
        setupClickListeners();
    }

    private void initializeButtons() {
        // Find all buttons by their IDs
        btnPizza = findViewById(R.id.btnPizza);
        btnChicken = findViewById(R.id.btnChicken);
        btnSalad = findViewById(R.id.btnSalad);
        btnBurger = findViewById(R.id.btnBurger);
        btnPasta = findViewById(R.id.btnPasta);
        btnFish = findViewById(R.id.btnFish);
        btnSoup = findViewById(R.id.btnSoup);
        btnCake = findViewById(R.id.btnCake);
    }

    private void setupClickListeners() {
        // Pizza order
        btnPizza.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showOrderConfirmation("Margherita Pizza", "$12.99");
            }
        });

        // Chicken order
        btnChicken.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showOrderConfirmation("Grilled Chicken", "$15.99");
            }
        });

        // Salad order
        btnSalad.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showOrderConfirmation("Caesar Salad", "$8.99");
            }
        });

        // Burger order
        btnBurger.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showOrderConfirmation("Beef Burger", "$13.99");
            }
        });

        // Pasta order
        btnPasta.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showOrderConfirmation("Pasta Carbonara", "$14.99");
            }
        });

        // Fish order
        btnFish.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showOrderConfirmation("Fish & Chips", "$16.99");
            }
        });

        // Soup order
        btnSoup.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showOrderConfirmation("Vegetable Soup", "$6.99");
            }
        });

        // Cake order
        btnCake.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showOrderConfirmation("Chocolate Cake", "$7.99");
            }
        });
    }

    // Helper method to show order confirmation
    private void showOrderConfirmation(String itemName, String price) {
        String message = "Ordered: " + itemName + " - " + price;
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show();
    }
}