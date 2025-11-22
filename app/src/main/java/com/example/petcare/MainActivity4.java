package com.example.petcare;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity4 extends AppCompatActivity {

    private EditText etPetName, etPetAge, etPetWeight;
    private RadioGroup rgPetType;
    private Button btnRegister;
    private SharedPreferences sharedPreferences;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main4);

        etPetName = findViewById(R.id.et_pet_name);
        etPetAge = findViewById(R.id.et_pet_age);
        etPetWeight = findViewById(R.id.et_pet_weight);
        rgPetType = findViewById(R.id.rgPetType);
        btnRegister = findViewById(R.id.btn_register);

        sharedPreferences = getSharedPreferences("PetProfileData", MODE_PRIVATE);

        // Check if the user is already registered
        if (isPetDataSaved()) {
            String petType = sharedPreferences.getString("pet_type", "");
            navigateToPetPage(petType);
            return;
        }

        btnRegister.setOnClickListener(v -> {
            String petName = etPetName.getText().toString().trim();
            String petAge = etPetAge.getText().toString().trim();
            String petWeight = etPetWeight.getText().toString().trim();
            int selectedPetTypeId = rgPetType.getCheckedRadioButtonId();

            if (petName.isEmpty() || petAge.isEmpty() || petWeight.isEmpty() || selectedPetTypeId == -1) {
                Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show();
                return;
            }

            if (!isNumeric(petAge) || !isNumeric(petWeight)) {
                Toast.makeText(this, "Age and weight must be valid numbers", Toast.LENGTH_SHORT).show();
                return;
            }

            RadioButton selectedPetType = findViewById(selectedPetTypeId);
            String petType = selectedPetType.getText().toString();

            // Save pet data in SharedPreferences
            SharedPreferences.Editor editor = sharedPreferences.edit();
            editor.putString("pet_name", petName);
            editor.putString("pet_age", petAge);
            editor.putString("pet_weight", petWeight);
            editor.putString("pet_type", petType);
            editor.putBoolean("isRegistered", true);
            editor.clear();
            editor.apply();
            Toast.makeText(this, "Registration successful!", Toast.LENGTH_SHORT).show();

            // Navigate to specific pet page
            navigateToPetPage(petType);
        });
    }

    private boolean isPetDataSaved() {
        return sharedPreferences.contains("pet_name");
    }

    private void navigateToPetPage(String petType) {
        if (petType == null) {
            Toast.makeText(this, "Error: Pet type is null", Toast.LENGTH_SHORT).show();
            return;
        }

        petType = petType.trim().toLowerCase(); // Ensure proper case handling

        Intent intent;
        switch (petType) {
            case "dog":
                intent = new Intent(MainActivity4.this, MainActivity6.class);
                break;
            case "cat":
                intent = new Intent(MainActivity4.this, MainActivity12.class);
                break;
            case "horse":
                intent = new Intent(MainActivity4.this, MainActivity13.class);
                break;
            case "rabbit":
                intent = new Intent(MainActivity4.this, MainActivity14.class);
                break;
            default:
                Toast.makeText(this, "Unknown pet type: " + petType, Toast.LENGTH_SHORT).show();
                intent = new Intent(MainActivity4.this, MainActivity6.class); // Fallback
                break;
        }
        startActivity(intent);
        finish();
    }


    private boolean isNumeric(String str) {
        try {
            Double.parseDouble(str);
            return true;
        } catch (NumberFormatException e) {
            return false;
        }
    }
}
