package com.example.petcare;

import android.Manifest;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.provider.MediaStore;
import android.view.View;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.EditText;
import android.widget.Toast;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;

public class MainActivity5 extends AppCompatActivity {

    private static final int REQUEST_IMAGE_CAPTURE = 1;
    private static final int PERMISSION_REQUEST_CODE = 100;

    private ImageView profileImage;
    private TextView tvPetName, tvPetAge, tvPetWeight;
    private EditText etPetName, etPetAge, etPetWeight;
    private Button btnEdit, btnLogout, btngallery;
    private ImageButton cameraIcon, deleteButton;

    private SharedPreferences sharedPreferences;
    private boolean isEditing = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main5);

        profileImage = findViewById(R.id.profile_image);
        tvPetName = findViewById(R.id.tv_name);
        tvPetAge = findViewById(R.id.tv_age);
        tvPetWeight = findViewById(R.id.tv_weight);
        etPetName = findViewById(R.id.et_name);
        etPetAge = findViewById(R.id.et_age);
        etPetWeight = findViewById(R.id.et_weight);
        btnEdit = findViewById(R.id.btn_edit);
        btnLogout = findViewById(R.id.btn_logout);
        cameraIcon = findViewById(R.id.camera_icon);
        btngallery = findViewById(R.id.btn_gallery);
        deleteButton = findViewById(R.id.delete_button);

        sharedPreferences = getSharedPreferences("PetProfileData", MODE_PRIVATE);

        if (!isPetDataSaved()) {
            Intent intent = new Intent(MainActivity5.this, MainActivity6.class);
            startActivity(intent);
            finish();
        } else {
            loadPetData();
        }

        loadProfileImage(); // Load the saved profile image on app start

        btnLogout.setOnClickListener(v -> logout());

        btnEdit.setOnClickListener(v -> {
            if (isEditing) {
                savePetData();
            } else {
                enableEditing();
            }
        });

        btngallery.setOnClickListener(v -> {
            Intent i = new Intent(MainActivity5.this, MainActivity8.class);
            startActivity(i);
        });

        cameraIcon.setOnClickListener(v -> {
            if (hasPermissions()) {
                openCamera();
            } else {
                Toast.makeText(this, "Please grant camera permission", Toast.LENGTH_SHORT).show();
                requestPermissions();
            }
        });

        deleteButton.setOnClickListener(v -> {
            profileImage.setImageResource(R.drawable.ic_placeholder);
            SharedPreferences.Editor editor = sharedPreferences.edit();
            editor.remove("profileImagePath");
            editor.apply();

            Toast.makeText(this, "Profile photo deleted", Toast.LENGTH_SHORT).show();
        });
    }

    private boolean isPetDataSaved() {
        return sharedPreferences.contains("pet_name");
    }

    private void logout() {
        SharedPreferences.Editor editor = sharedPreferences.edit();
        editor.clear();
        editor.apply();

        Toast.makeText(this, "Logged out successfully", Toast.LENGTH_SHORT).show();

        Intent intent = new Intent(MainActivity5.this, MainActivity4.class);
        startActivity(intent);
        finish();
    }

    private void enableEditing() {
        isEditing = true;
        tvPetName.setVisibility(View.GONE);
        tvPetAge.setVisibility(View.GONE);
        tvPetWeight.setVisibility(View.GONE);

        etPetName.setVisibility(View.VISIBLE);
        etPetAge.setVisibility(View.VISIBLE);
        etPetWeight.setVisibility(View.VISIBLE);

        etPetName.setText(tvPetName.getText());
        etPetAge.setText(tvPetAge.getText());
        etPetWeight.setText(tvPetWeight.getText());

        btnEdit.setText("Save");
    }

    private void savePetData() {
        String petName = etPetName.getText().toString().trim();
        String petAge = etPetAge.getText().toString().trim();
        String petWeight = etPetWeight.getText().toString().trim();

        if (petName.isEmpty() || petAge.isEmpty() || petWeight.isEmpty()) {
            Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show();
            return;
        }

        SharedPreferences.Editor editor = sharedPreferences.edit();
        editor.putString("pet_name", petName);
        editor.putString("pet_age", petAge);
        editor.putString("pet_weight", petWeight);
        editor.apply();

        tvPetName.setText(petName);
        tvPetAge.setText(petAge);
        tvPetWeight.setText(petWeight);

        isEditing = false;

        etPetName.setVisibility(View.GONE);
        etPetAge.setVisibility(View.GONE);
        etPetWeight.setVisibility(View.GONE);

        tvPetName.setVisibility(View.VISIBLE);
        tvPetAge.setVisibility(View.VISIBLE);
        tvPetWeight.setVisibility(View.VISIBLE);

        btnEdit.setText("Edit");

        Toast.makeText(this, "Pet details updated successfully", Toast.LENGTH_SHORT).show();
    }

    private void loadPetData() {
        String petName = sharedPreferences.getString("pet_name", "");
        String petAge = sharedPreferences.getString("pet_age", "");
        String petWeight = sharedPreferences.getString("pet_weight", "");

        tvPetName.setText(petName);
        tvPetAge.setText(petAge);
        tvPetWeight.setText(petWeight);

        tvPetName.setVisibility(View.VISIBLE);
        tvPetAge.setVisibility(View.VISIBLE);
        tvPetWeight.setVisibility(View.VISIBLE);

        etPetName.setVisibility(View.GONE);
        etPetAge.setVisibility(View.GONE);
        etPetWeight.setVisibility(View.GONE);
    }

    private boolean hasPermissions() {
        return ContextCompat.checkSelfPermission(this, Manifest.permission.CAMERA) == PackageManager.PERMISSION_GRANTED;
    }

    private void requestPermissions() {
        ActivityCompat.requestPermissions(this, new String[]{Manifest.permission.CAMERA}, PERMISSION_REQUEST_CODE);
    }

    private void openCamera() {
        Intent takePictureIntent = new Intent(MediaStore.ACTION_IMAGE_CAPTURE);
        if (takePictureIntent.resolveActivity(getPackageManager()) != null) {
            startActivityForResult(takePictureIntent, REQUEST_IMAGE_CAPTURE);
        } else {
            Toast.makeText(this, "Camera not available", Toast.LENGTH_SHORT).show();
        }
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        if (requestCode == REQUEST_IMAGE_CAPTURE && resultCode == RESULT_OK && data != null) {
            Bundle extras = data.getExtras();
            Bitmap imageBitmap = (Bitmap) extras.get("data");
            profileImage.setImageBitmap(imageBitmap);

            saveProfileImage(imageBitmap); // Save the captured image persistently
        }
    }

    private void saveProfileImage(Bitmap bitmap) {
        try {
            File file = new File(getFilesDir(), "profile_image.png");
            FileOutputStream outputStream = new FileOutputStream(file);
            bitmap.compress(Bitmap.CompressFormat.PNG, 100, outputStream);
            outputStream.close();

            SharedPreferences.Editor editor = sharedPreferences.edit();
            editor.putString("profileImagePath", file.getAbsolutePath());
            editor.apply();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void loadProfileImage() {
        String filePath = sharedPreferences.getString("profileImagePath", null);

        if (filePath != null) {
            File imgFile = new File(filePath);
            if (imgFile.exists()) {
                Bitmap bitmap = BitmapFactory.decodeFile(imgFile.getAbsolutePath());
                profileImage.setImageBitmap(bitmap);
            }
        }
    }
}
