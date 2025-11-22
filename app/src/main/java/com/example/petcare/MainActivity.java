package com.example.petcare;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.widget.ImageView;
import android.widget.MediaController;
import android.widget.VideoView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private static final int SPLASH_DELAY = 3000;
    private ImageView imageView;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Initialize VideoView
        imageView = findViewById(R.id.logo);
        MediaController mediaController = new MediaController(this);
        // Delay and check registration state
        new Handler().postDelayed(() -> {
            SharedPreferences sharedPreferences = getSharedPreferences("PetCarePrefs", MODE_PRIVATE);

            // Check if user is already registered
            if (sharedPreferences.getBoolean("isRegistered", false)) {
                // Redirect to the saved pet type page
                String petType = sharedPreferences.getString("petType", "");
                redirectToPetPage(petType);

            } else {
                // Redirect to registration page if not registered
                Intent intent = new Intent(MainActivity.this, MainActivity2.class);
                startActivity(intent);
            }

            finish(); // Close the splash screen
        }, SPLASH_DELAY);
    }

    private void redirectToPetPage(String petType) {
        Intent intent;
        if (petType.equals("Dog")) {
            intent = new Intent(MainActivity.this, MainActivity6.class);
        } else if (petType.equals("Cat")) {
            intent = new Intent(MainActivity.this, MainActivity12.class);
        } else if (petType.equals("hourse")) {
            intent = new Intent(MainActivity.this, MainActivity13.class);
        } else if (petType.equals("rabbit")) {
            intent = new Intent(MainActivity.this, MainActivity14.class);
        } else {
            intent = new Intent(MainActivity.this, MainActivity6.class);
        }
        startActivity(intent);
    }
}