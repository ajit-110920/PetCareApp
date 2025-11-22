package com.example.petcare;

import android.app.Notification;
import android.app.NotificationChannel;
import android.content.Context;
import android.os.Build;

import androidx.core.app.NotificationCompat;

public class NotificationManager {
    private static final String CHANNEL_ID = "appointment_channel";

    public static void sendAppointmentNotification(Context context, String appointmentDetails) {
        android.app.NotificationManager notificationManager = (android.app.NotificationManager) context.getSystemService(Context.NOTIFICATION_SERVICE);

        // Create notification channel for Android Oreo and higher versions
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            NotificationChannel channel = new NotificationChannel(
                    CHANNEL_ID,
                    "Appointment Notifications",
                    android.app.NotificationManager.IMPORTANCE_DEFAULT
            );
            notificationManager.createNotificationChannel(channel);
        }

        // Create notification
        Notification notification = new NotificationCompat.Builder(context, CHANNEL_ID)
                .setContentTitle("New Appointment Scheduled")
                .setContentText(appointmentDetails)
                .setSmallIcon(android.R.drawable.ic_menu_today)
                .setPriority(NotificationCompat.PRIORITY_DEFAULT)
                .build();

        // Show notification
        notificationManager.notify(0, notification);
    }
}
