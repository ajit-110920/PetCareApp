package com.example.petcare;

public class Appointment {
    private String title;
    private String doctor;
    private String time;
    private String date;

    public Appointment(String title, String doctor, String time, String date) {
        this.title = title;
        this.doctor = doctor;
        this.time = time;
        this.date = date;
    }

    public String getTitle() {
        return title;
    }

    public String getDoctor() {
        return doctor;
    }

    public String getTime() {
        return time;
    }

    public String getDate() {
        return date;
    }
}
