package com.example.petcare;

import android.app.AlertDialog;
import android.app.DatePickerDialog;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;
import java.util.Locale;

public class MainActivity9 extends AppCompatActivity {

    private static final String PREFS_NAME = "AppointmentsPrefs";
    private static final String APPOINTMENT_KEY = "Appointments";

    private List<Appointment> appointments = new ArrayList<>();
    private LinearLayout todayAppointmentsLayout;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main9);

        todayAppointmentsLayout = findViewById(R.id.todayAppointmentsLayout);
        appointments = loadAppointments();

        // Add a button to trigger the dialog for adding new appointments
        Button btnAddAppointment = findViewById(R.id.addAppointmentButton);
        btnAddAppointment.setOnClickListener(v -> showAddAppointmentDialog());

        // Display all saved appointments
        for (Appointment appointment : appointments) {
            addAppointment(appointment, todayAppointmentsLayout);
        }
    }

    private void showAddAppointmentDialog() {
        LayoutInflater inflater = LayoutInflater.from(this);
        View dialogView = inflater.inflate(R.layout.dialog_add_appointment, null);

        EditText etTitle = dialogView.findViewById(R.id.etTitle);
        EditText etDoctor = dialogView.findViewById(R.id.etDoctor);
        EditText etTime = dialogView.findViewById(R.id.etTime);
        TextView tvDate = dialogView.findViewById(R.id.tvDate);
        Button btnAdd = dialogView.findViewById(R.id.btnAdd);

        // Date picker dialog setup
        tvDate.setOnClickListener(v -> {
            Calendar calendar = Calendar.getInstance();
            new DatePickerDialog(this, (DatePickerDialog.OnDateSetListener) (view, year, month, dayOfMonth) -> {
                String selectedDate = String.format(Locale.getDefault(), "%02d/%02d/%d", dayOfMonth, month + 1, year);
                tvDate.setText(selectedDate);
            }, calendar.get(Calendar.YEAR), calendar.get(Calendar.MONTH), calendar.get(Calendar.DAY_OF_MONTH)).show();
        });

        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setView(dialogView);
        AlertDialog dialog = builder.create();

        btnAdd.setOnClickListener(v -> {
            String title = etTitle.getText().toString().trim();
            String doctor = etDoctor.getText().toString().trim();
            String time = etTime.getText().toString().trim();
            String date = tvDate.getText().toString().trim();

            if (title.isEmpty() || doctor.isEmpty() || time.isEmpty() || date.equals("Select Date")) {
                Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show();
            } else {
                // Create a new appointment object with date
                Appointment newAppointment = new Appointment(title, doctor, time, date);

                // Add appointment to the list and today's layout
                appointments.add(newAppointment);
                addAppointment(newAppointment, todayAppointmentsLayout);

                // Save appointments
                saveAppointments();

                // Send notification
                String appointmentDetails = title + " - " + doctor + " - " + time + " on " + date;
                NotificationManager.sendAppointmentNotification(this, appointmentDetails);

                // Close dialog
                dialog.dismiss();
            }
        });

        dialog.show();
    }


    private void addAppointment(Appointment appointment, LinearLayout layout) {
        View appointmentView = getLayoutInflater().inflate(android.R.layout.simple_list_item_2, layout, false);
        TextView text1 = appointmentView.findViewById(android.R.id.text1);
        TextView text2 = appointmentView.findViewById(android.R.id.text2);

        text1.setText(appointment.getTitle() + " - " + appointment.getTime() + " - " + appointment.getDate());
        text2.setText(appointment.getDoctor());

        // Add long-press listener for deletion
        appointmentView.setOnLongClickListener(v -> {
            showDeleteConfirmationDialog(appointment, layout, appointmentView);
            return true;
        });

        layout.addView(appointmentView);
    }

    private void showDeleteConfirmationDialog(Appointment appointment, LinearLayout layout, View appointmentView) {
        new AlertDialog.Builder(this)
                .setTitle("Delete Appointment")
                .setMessage("Are you sure you want to delete this appointment?")
                .setPositiveButton("Yes", (dialog, which) -> {
                    // Remove appointment from the list
                    appointments.remove(appointment);
                    // Remove view from layout
                    layout.removeView(appointmentView);
                    // Save updated list to SharedPreferences
                    saveAppointments();
                })
                .setNegativeButton("No", null)
                .show();
    }

    private void saveAppointments() {
        SharedPreferences sharedPreferences = getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
        SharedPreferences.Editor editor = sharedPreferences.edit();
        Gson gson = new Gson();
        String json = gson.toJson(appointments);
        editor.putString(APPOINTMENT_KEY, json);
        editor.apply();
    }

    private List<Appointment> loadAppointments() {
        SharedPreferences sharedPreferences = getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
        Gson gson = new Gson();
        String json = sharedPreferences.getString(APPOINTMENT_KEY, null);
        Type type = new TypeToken<ArrayList<Appointment>>() {}.getType();
        return json != null ? gson.fromJson(json, type) : new ArrayList<>();
    }
}