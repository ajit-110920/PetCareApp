package com.example.petcare;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import android.widget.Button;
import android.widget.TextView;
import android.widget.TimePicker;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.Calendar;

public class MainActivity11 extends AppCompatActivity {

    private TimePicker timePicker;
    private Button setAlarmButton;
    private TextView alarmStatus;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main11);

        // Initialize views
        timePicker = findViewById(R.id.timePicker);
        setAlarmButton = findViewById(R.id.setAlarmButton);
        alarmStatus = findViewById(R.id.alarmStatus);

        // Set button click listener
        setAlarmButton.setOnClickListener(v -> {
            int hour, minute;

            // Get the selected time from the TimePicker
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
                hour = timePicker.getHour();
                minute = timePicker.getMinute();
            } else {
                hour = timePicker.getCurrentHour();
                minute = timePicker.getCurrentMinute();
            }

            // Set the alarm
            setAlarm(hour, minute);
        });
    }

    private void setAlarm(int hour, int minute) {
        try {
            Calendar calendar = Calendar.getInstance();
            calendar.set(Calendar.HOUR_OF_DAY, hour);
            calendar.set(Calendar.MINUTE, minute);
            calendar.set(Calendar.SECOND, 0);

            // If the time is in the past, set for the next day
            if (calendar.before(Calendar.getInstance())) {
                calendar.add(Calendar.DATE, 1);
            }

            // Get the AlarmManager
            AlarmManager alarmManager = (AlarmManager) getSystemService(Context.ALARM_SERVICE);

            if (alarmManager == null) {
                Toast.makeText(this, "AlarmManager is not available!", Toast.LENGTH_SHORT).show();
                return;
            }

            // Create the intent for the AlarmReceiver
            Intent intent = new Intent(this, AlarmReceiver.class);

            PendingIntent pendingIntent = PendingIntent.getBroadcast(
                    this,
                    0,
                    intent,
                    PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE
            );

            // Set the exact alarm
            alarmManager.setExactAndAllowWhileIdle(
                    AlarmManager.RTC_WAKEUP,
                    calendar.getTimeInMillis(),
                    pendingIntent
            );

            // Update the alarm status text
            String alarmTime = String.format("%02d:%02d", hour, minute);
            alarmStatus.setText("Alarm set for: " + alarmTime);
            Toast.makeText(this, "Alarm set for: " + alarmTime, Toast.LENGTH_SHORT).show();

            Log.d("MainActivity11", "Alarm set for: " + calendar.getTime());
        } catch (Exception e) {
            Log.e("MainActivity11", "Error setting alarm", e);
            Toast.makeText(this, "Failed to set alarm: " + e.getMessage(), Toast.LENGTH_SHORT).show();
        }
    }
}