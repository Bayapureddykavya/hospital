package com.hospital.app.model;

import java.sql.Date;
import java.sql.Time;

public class Appointment {
    private int id;
    private Doctor doctor;
    private Patient patient;
    private Date date;
    private Time time;
    private String status;

    public Appointment() {}

    public Appointment(int id, Doctor doctor, Patient patient, Date date, Time time, String status) {
        this.id = id;
        this.doctor = doctor;
        this.patient = patient;
        this.date = date;
        this.time = time;
        this.status = status;
    }

    public Appointment(Doctor doctor, Patient patient, Date date, Time time, String status) {
        this.doctor = doctor;
        this.patient = patient;
        this.date = date;
        this.time = time;
        this.status = status;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public Doctor getDoctor() { return doctor; }
    public void setDoctor(Doctor doctor) { this.doctor = doctor; }

    public Patient getPatient() { return patient; }
    public void setPatient(Patient patient) { this.patient = patient; }

    public Date getDate() { return date; }
    public void setDate(Date date) { this.date = date; }

    public Time getTime() { return time; }
    public void setTime(Time time) { this.time = time; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}
