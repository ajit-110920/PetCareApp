package com.example.petcare;
import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity2 extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main2);

        // Find Buttons
        @SuppressLint({"MissingInflatedId", "LocalSuppress"}) Button signUpButton = findViewById(R.id.signUpButton);
        // Set onClickListener for Sign Up button
        signUpButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(MainActivity2.this, "Sign Up clicked!", Toast.LENGTH_SHORT).show();
                // Navigate to Sign Up Activity (Replace with your own intent)
                Intent signUpIntent = new Intent(MainActivity2.this, MainActivity4.class);
                startActivity(signUpIntent);
            }
        });

        // Set onClickListener for Login button


}}