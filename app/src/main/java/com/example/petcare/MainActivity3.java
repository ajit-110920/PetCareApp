package com.example.petcare;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity3 extends AppCompatActivity {
    Button b,mee,ame;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main3);

        // Initialize Button 'b' if needed
        b = findViewById(R.id.b);
        ame = findViewById(R.id.ame);
        mee = findViewById(R.id.mee);

        // Button for Product 1
        findViewById(R.id.product1Button).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String url = "https://www.flipkart.com/search?q=pet+food&otracker=search&otracker1=search&marketplace=FLIPKART&as-show=on&as=off&sort=price_asc";
                openWebPage(url);
            }
        });

        // Button for Product 2
        findViewById(R.id.product2Button).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String url = "https://www.flipkart.com/search?q=pet+toy&otracker=search&otracker1=search&marketplace=FLIPKART&as-show=on&as=off&sort=relevance";
                openWebPage(url);
            }
        });

        // Button for Bed
        View bedButton = findViewById(R.id.bed);
        bedButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String url = "https://www.flipkart.com/search?q=pet+bed";
                openWebPage(url);
            }
        });

        // Button for Clothes
        View clouthButton = findViewById(R.id.clouth);
        clouthButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String url = "https://www.flipkart.com/search?q=pet+clothes";
                openWebPage(url);
            }
        });

        // Button for Belts
        View beltsButton = findViewById(R.id.belts);
        beltsButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String url = "https://www.flipkart.com/search?q=pet+belt&as=on&as-show=on&otracker=AS_Query_OrganicAutoSuggest_5_4_na_na_na&otracker1=AS_Query_OrganicAutoSuggest_5_4_na_na_na&as-pos=5&as-type=RECENT&suggestionId=pet+belt&requestId=c0b6e74b-77a3-4afb-add9-b09442d5f417&as-searchtext=pet%20belt";
                openWebPage(url);
            }
        });
        findViewById(R.id.mee).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String url = "https://www.meesho.com/pet-grooming/pl/9ug?srsltid=AfmBOoolRVWDoHQ8bJoQF_r3C3kW34JTd4W4r5vJwnp0RQ3uMhWK79tb";
                openWebPage(url);
            }
        });

        findViewById(R.id.ame).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String url = "https://www.amazon.in/Pet-Supplies/b/ref_=petsupseo?ie=UTF8&node=2454181031";
                openWebPage(url);
            }
        });
    }

    // Open a URL in the browser
    private void openWebPage(String url) {
        Intent intent = new Intent(Intent.ACTION_VIEW);
        intent.setData(Uri.parse(url));
        startActivity(intent);
    }
}