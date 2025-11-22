package com.example.petcare;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.NotificationCompat;

public class MainActivity7 extends AppCompatActivity {

    private TextView tvNoScheduleMessage, tvSavedSchedule;
    private EditText etMealTime, etPortionSize;
    private Button btnAddSchedule;
    private SharedPreferences sharedPreferences;

    private static final String PREFS_NAME = "MealSchedulePrefs";
    private static final String KEY_MEAL_TIME = "MealTime";
    private static final String KEY_PORTION_SIZE = "PortionSize";
    private static final String CHANNEL_ID = "MealScheduleNotification";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main7);

        // Initialize views
        tvNoScheduleMessage = findViewById(R.id.tvNoScheduleMessage);
        tvSavedSchedule = findViewById(R.id.tvSavedSchedule);
        etMealTime = findViewById(R.id.etMealTime);
        etPortionSize = findViewById(R.id.etPortionSize);
        btnAddSchedule = findViewById(R.id.btnAddSchedule);

        // Initialize SharedPreferences
        sharedPreferences = getSharedPreferences(PREFS_NAME, MODE_PRIVATE);

        // Create Notification Channel
        createNotificationChannel();

        // Load saved schedule
        loadSchedule();

        // Set up button click listener
        btnAddSchedule.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (etMealTime.getVisibility() == View.GONE) {
                    // Show input fields to add schedule
                    tvNoScheduleMessage.setVisibility(View.GONE);
                    etMealTime.setVisibility(View.VISIBLE);
                    etPortionSize.setVisibility(View.VISIBLE);
                    btnAddSchedule.setText("Save Schedule");
                } else {
                    // Save the schedule
                    saveSchedule();
                }
            }
        });
    }

    private void loadSchedule() {
        String savedMealTime = sharedPreferences.getString(KEY_MEAL_TIME, "");
        String savedPortionSize = sharedPreferences.getString(KEY_PORTION_SIZE, "");

        if (!savedMealTime.isEmpty() && !savedPortionSize.isEmpty()) {
            tvNoScheduleMessage.setVisibility(View.GONE);
            tvSavedSchedule.setVisibility(View.VISIBLE);
            tvSavedSchedule.setText("Meal Time: " + savedMealTime + "\nPortion Size: " + savedPortionSize);
            etMealTime.setVisibility(View.GONE);
            etPortionSize.setVisibility(View.GONE);
            btnAddSchedule.setText("Add Another Schedule");
        } else {
            tvNoScheduleMessage.setVisibility(View.VISIBLE);
            tvSavedSchedule.setVisibility(View.GONE);
            etMealTime.setVisibility(View.GONE);
            etPortionSize.setVisibility(View.GONE);
            btnAddSchedule.setText("Add Schedule");
        }
    }

    private void saveSchedule() {
        String mealTime = etMealTime.getText().toString();
        String portionSize = etPortionSize.getText().toString();

        if (mealTime.isEmpty() || portionSize.isEmpty()) {
            Toast.makeText(MainActivity7.this, "Please fill in all fields", Toast.LENGTH_SHORT).show();
        } else {
            SharedPreferences.Editor editor = sharedPreferences.edit();
            editor.putString(KEY_MEAL_TIME, mealTime);
            editor.putString(KEY_PORTION_SIZE, portionSize);
            editor.apply();

            tvSavedSchedule.setVisibility(View.VISIBLE);
            tvSavedSchedule.setText("Meal Time: " + mealTime + "\nPortion Size: " + portionSize);

            tvNoScheduleMessage.setVisibility(View.GONE);
            etMealTime.setVisibility(View.GONE);
            etPortionSize.setVisibility(View.GONE);
            btnAddSchedule.setText("Add Another Schedule");

            Toast.makeText(MainActivity7.this, "Schedule saved successfully!", Toast.LENGTH_SHORT).show();

            // Trigger a notification
            sendNotification(mealTime, portionSize);
        }
    }

    private void sendNotification(String mealTime, String portionSize) {
        NotificationCompat.Builder builder = new NotificationCompat.Builder(this, CHANNEL_ID)
                .setSmallIcon(R.drawable.ic) // Add a small icon in your drawable folder
                .setContentTitle("Meal Schedule Saved")
                .setContentText("Meal Time: " + mealTime + ", Portion: " + portionSize)
                .setPriority(NotificationCompat.PRIORITY_HIGH)
                .setAutoCancel(true);

        NotificationManager notificationManager = (NotificationManager) getSystemService(Context.NOTIFICATION_SERVICE);
        notificationManager.notify(1, builder.build());
    }

    private void createNotificationChannel() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            CharSequence name = "Meal Schedule Channel";
            String description = "Channel for meal schedule notifications";
            int importance = NotificationManager.IMPORTANCE_HIGH;
            NotificationChannel channel = new NotificationChannel(CHANNEL_ID, name, importance);
            channel.setDescription(description);

            NotificationManager notificationManager = getSystemService(NotificationManager.class);
            notificationManager.createNotificationChannel(channel);
        }
    }
}
