package com.example.petcare;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageButton;
import android.widget.ImageView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.viewpager.widget.ViewPager;

import java.util.ArrayList;
import java.util.List;

public class MainActivity13 extends AppCompatActivity {
    ImageButton aaa,you, mapButton; // Added mapButton
    ImageView fif, first, third,alrm;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main12); // Ensure this matches your XML file name
        you = findViewById(R.id.you);
        aaa = findViewById(R.id.aaa);
        mapButton = findViewById(R.id.mapButton); // Initialize mapButton
        fif = findViewById(R.id.fif);
        first = findViewById(R.id.first);
        third = findViewById(R.id.third);
        alrm = findViewById(R.id.alrm);

        // Open MainActivity3
        aaa.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i = new Intent(MainActivity13.this, MainActivity3.class);
                startActivity(i);
            }
        });


        you.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i = new Intent(MainActivity13.this, MainActivity10.class);
                startActivity(i);
            }
        });

        // Open MainActivity5
        fif.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i = new Intent(MainActivity13.this, MainActivity5.class);
                startActivity(i);
            }
        });

        // Open MainActivity7
        first.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i = new Intent(MainActivity13.this, MainActivity7.class);
                startActivity(i);
            }
        });

        alrm.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i = new Intent(MainActivity13.this, MainActivity11.class);
                startActivity(i);
            }
        });
        third.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i = new Intent(MainActivity13.this, MainActivity9.class);
                startActivity(i);
            }
        });

        // Open Google Maps to search for a pet clinic
        mapButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                openGoogleMaps();
            }
        });

        // List of images for the carousel
        List<Integer> imageList = new ArrayList<>();
        imageList.add(R.drawable.drr); // Replace with your drawable resource names
        imageList.add(R.drawable.ffff);
        imageList.add(R.drawable.fod);

        // Set up the adapter
        carousel_item adapter = new carousel_item(this, imageList);
        @SuppressLint({"MissingInflatedId", "LocalSuppress"}) ViewPager viewPager = findViewById(R.id.carousel_viewpager);
        viewPager.setAdapter(adapter);
    }

    private void openGoogleMaps() {
        String query = "pet clinic";
        Uri gmmIntentUri = Uri.parse("geo:0,0?q=" + Uri.encode(query));
        Intent mapIntent = new Intent(Intent.ACTION_VIEW, gmmIntentUri);
        mapIntent.setPackage("com.google.android.apps.maps");

        if (mapIntent.resolveActivity(getPackageManager()) != null) {
            startActivity(mapIntent);
        } else {
            // Handle case where Google Maps app is not installed
            startActivity(new Intent(Intent.ACTION_VIEW, Uri.parse("https://www.google.com/maps/search/" + Uri.encode(query))));
        }
    }
}
