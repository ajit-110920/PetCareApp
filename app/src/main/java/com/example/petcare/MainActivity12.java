package com.example.petcare;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.viewpager.widget.ViewPager;

import java.util.ArrayList;
import java.util.List;

public class MainActivity12 extends AppCompatActivity {
    ImageButton aaa, you, mapButton;
    ImageView fif, first, third, alrm;
    private WebView webView;
    private ScrollView scrollView;
    private LinearLayout bottomNav;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main12);

        // Initialize UI elements
        you = findViewById(R.id.you);
        aaa = findViewById(R.id.aaa);
        mapButton = findViewById(R.id.mapButton);
        fif = findViewById(R.id.fif);
        first = findViewById(R.id.first);
        third = findViewById(R.id.third);
        alrm = findViewById(R.id.alrm);
        webView = findViewById(R.id.web1);
        scrollView = findViewById(R.id.scroll_view);
        bottomNav = findViewById(R.id.bottom_nav);

        // Initialize WebView
        webView.setWebViewClient(new WebViewClient());
        webView.getSettings().setJavaScriptEnabled(true);

        // Initialize Buttons and Set Click Listeners
        findViewById(R.id.a1).setOnClickListener(v -> loadWebsite("https://www.petmd.com/cat/care"));
        findViewById(R.id.a2).setOnClickListener(v -> loadWebsite("https://www.aspca.org/pet-care/cat-care/general-cat-care"));
        findViewById(R.id.a3).setOnClickListener(v -> loadWebsite("https://www.petmd.com/cat/conditions"));
        findViewById(R.id.a4).setOnClickListener(v -> loadWebsite("https://icatcare.org/advice/"));
        findViewById(R.id.a5).setOnClickListener(v -> loadWebsite("https://www.thesprucepets.com/cat-training-4162125"));
        findViewById(R.id.a6).setOnClickListener(v -> loadWebsite("https://www.petmd.com/cat"));

        // Navigation Button Click Listeners
        aaa.setOnClickListener(v -> startActivity(new Intent(MainActivity12.this, MainActivity3.class)));
        you.setOnClickListener(v -> startActivity(new Intent(MainActivity12.this, MainActivity10.class)));
        fif.setOnClickListener(v -> startActivity(new Intent(MainActivity12.this, MainActivity5.class)));
        first.setOnClickListener(v -> startActivity(new Intent(MainActivity12.this, MainActivity7.class)));
        alrm.setOnClickListener(v -> startActivity(new Intent(MainActivity12.this, MainActivity11.class)));
        third.setOnClickListener(v -> startActivity(new Intent(MainActivity12.this, MainActivity9.class)));

        // Open Google Maps to search for a pet clinic
        mapButton.setOnClickListener(v -> openGoogleMaps());

        // List of images for the carousel
        List<Integer> imageList = new ArrayList<>();
        imageList.add(R.drawable.be);
        imageList.add(R.drawable.ffff);
        imageList.add(R.drawable.fod);

        // Set up the adapter
        carousel_item adapter = new carousel_item(this, imageList);
        ViewPager viewPager = findViewById(R.id.carousel_viewpager);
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
            startActivity(new Intent(Intent.ACTION_VIEW, Uri.parse("https://www.google.com/maps/search/" + Uri.encode(query))));
        }
    }

    private void loadWebsite(String url) {
        scrollView.setVisibility(View.GONE);
        bottomNav.setVisibility(View.GONE);
        webView.setVisibility(View.VISIBLE);
        webView.loadUrl(url);
    }

    @Override
    public void onBackPressed() {
        if (webView.getVisibility() == View.VISIBLE) {
            if (webView.canGoBack()) {
                webView.goBack();
            } else {
                webView.setVisibility(View.GONE);
                scrollView.setVisibility(View.VISIBLE);
                bottomNav.setVisibility(View.VISIBLE);
            }
        } else {
            super.onBackPressed();
        }
    }
}