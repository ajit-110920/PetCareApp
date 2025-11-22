package com.example.petcare;

import android.Manifest;
import android.annotation.SuppressLint;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.provider.MediaStore;
import android.util.Base64;
import android.widget.Button;
import android.widget.GridView;
import android.widget.Toast;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;

import org.json.JSONArray;
import org.json.JSONException;

import java.io.ByteArrayOutputStream;
import java.util.ArrayList;

public class MainActivity8 extends AppCompatActivity {
    private static final int CAMERA_PERMISSION_REQUEST = 100;
    private static final int GALLERY_PERMISSION_REQUEST = 101;

    private ArrayList<Bitmap> petImages;
    private imageadapter imageAdapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main8);

        Button btnCamera = findViewById(R.id.btn_camera);
        GridView gridView = findViewById(R.id.grid_view);

        petImages = new ArrayList<>();
        imageAdapter = new imageadapter(this, petImages);
        gridView.setAdapter(imageAdapter);

        // Load saved images on app startup
        loadImagesFromSharedPreferences();

        // Camera Button Click
        btnCamera.setOnClickListener(v -> {
            if (checkPermission(Manifest.permission.CAMERA, CAMERA_PERMISSION_REQUEST)) {
                openCamera();
            }
        });

        // Long press to delete image
        gridView.setOnItemLongClickListener((parent, view, position, id) -> {
            petImages.remove(position); // Remove image from list
            imageAdapter.notifyDataSetChanged(); // Refresh GridView
            saveImagesToSharedPreferences(); // Save updated images
            Toast.makeText(MainActivity8.this, "Image deleted", Toast.LENGTH_SHORT).show();
            return true;
        });
    }

    private boolean checkPermission(String permission, int requestCode) {
        if (ContextCompat.checkSelfPermission(this, permission) == PackageManager.PERMISSION_GRANTED) {
            return true;
        } else {
            ActivityCompat.requestPermissions(this, new String[]{permission}, requestCode);
            return false;
        }
    }

    private void openCamera() {
        Intent cameraIntent = new Intent(MediaStore.ACTION_IMAGE_CAPTURE);
        cameraLauncher.launch(cameraIntent);
    }

    private final ActivityResultLauncher<Intent> cameraLauncher = registerForActivityResult(
            new ActivityResultContracts.StartActivityForResult(),
            result -> {
                if (result.getResultCode() == RESULT_OK && result.getData() != null) {
                    Bitmap photo = (Bitmap) result.getData().getExtras().get("data");
                    if (photo != null) {
                        // Compress the image before saving
                        Bitmap compressedPhoto = compressImage(photo);
                        petImages.add(compressedPhoto);
                        saveImagesToSharedPreferences();  // Save image to SharedPreferences
                        imageAdapter.notifyDataSetChanged();
                    }
                }
            });

    // Compress the image to reduce size
    private Bitmap compressImage(Bitmap image) {
        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        image.compress(Bitmap.CompressFormat.JPEG, 50, outputStream); // Adjust quality as needed
        byte[] byteArray = outputStream.toByteArray();
        return BitmapFactory.decodeByteArray(byteArray, 0, byteArray.length);
    }

    // Convert Bitmap to Base64 string
    private String encodeBitmapToBase64(Bitmap bitmap) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        bitmap.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream);
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        return Base64.encodeToString(byteArray, Base64.DEFAULT);
    }

    // Save images list to SharedPreferences
    private void saveImagesToSharedPreferences() {
        SharedPreferences sharedPreferences = getSharedPreferences("PetGalleryPrefs", MODE_PRIVATE);
        SharedPreferences.Editor editor = sharedPreferences.edit();

        // Convert all images to Base64 strings
        JSONArray jsonArray = new JSONArray();
        for (Bitmap bitmap : petImages) {
            jsonArray.put(encodeBitmapToBase64(bitmap));
        }

        // Save the JSON array as a string
        editor.putString("pet_images", jsonArray.toString());
        editor.apply();
    }

    // Load images list from SharedPreferences
    private void loadImagesFromSharedPreferences() {
        SharedPreferences sharedPreferences = getSharedPreferences("PetGalleryPrefs", MODE_PRIVATE);
        String encodedImagesJson = sharedPreferences.getString("pet_images", null);

        if (encodedImagesJson != null) {
            try {
                JSONArray jsonArray = new JSONArray(encodedImagesJson);
                for (int i = 0; i < jsonArray.length(); i++) {
                    String encodedImage = jsonArray.getString(i);
                    Bitmap bitmap = decodeBase64ToBitmap(encodedImage);
                    petImages.add(bitmap);
                }
                imageAdapter.notifyDataSetChanged();
            } catch (JSONException e) {
                e.printStackTrace();
                Toast.makeText(this, "Error loading images", Toast.LENGTH_SHORT).show();
            }
        }
    }

    // Decode Base64 string to Bitmap
    private Bitmap decodeBase64ToBitmap(String encodedImage) {
        byte[] decodedByte = Base64.decode(encodedImage, Base64.DEFAULT);
        return BitmapFactory.decodeByteArray(decodedByte, 0, decodedByte.length);
    }

    @Override
    public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions, @NonNull int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        if (grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
            if (requestCode == CAMERA_PERMISSION_REQUEST) {
                openCamera();
            }
        } else {
            Toast.makeText(this, "Permission denied", Toast.LENGTH_SHORT).show();
        }
    }
}