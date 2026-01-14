package com.hospital.app.dao;

import com.hospital.app.model.Appointment;
import com.hospital.app.model.Doctor;
import com.hospital.app.model.Patient;
import com.hospital.app.util.DBUtil;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AppointmentDAO {

    public void addAppointment(Appointment appt) throws SQLException {
        String sql = "INSERT INTO appointments (doctor_id, patient_id, date, time, status) VALUES (?, ?, ?, ?, ?)";
        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, appt.getDoctor().getId());
            ps.setInt(2, appt.getPatient().getId());
            ps.setDate(3, appt.getDate());
            ps.setTime(4, appt.getTime());
            ps.setString(5, appt.getStatus());
            ps.executeUpdate();
        }
    }

    public List<Appointment> getAllAppointments() throws SQLException {
        List<Appointment> list = new ArrayList<>();
        String sql = "SELECT a.id, a.date, a.time, a.status, " +
                     "d.id AS did, d.name AS dname, d.specialization, " +
                     "p.id AS pid, p.name AS pname, p.age, p.phone " +
                     "FROM appointments a " +
                     "JOIN doctors d ON a.doctor_id = d.id " +
                     "JOIN patients p ON a.patient_id = p.id " +
                     "ORDER BY a.date, a.time";
        try (Connection con = DBUtil.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                Doctor d = new Doctor(
                        rs.getInt("did"),
                        rs.getString("dname"),
                        rs.getString("specialization")
                );
                Patient p = new Patient(
                        rs.getInt("pid"),
                        rs.getString("pname"),
                        rs.getInt("age"),
                        rs.getString("phone")
                );
                Appointment a = new Appointment(
                        rs.getInt("id"),
                        d,
                        p,
                        rs.getDate("date"),
                        rs.getTime("time"),
                        rs.getString("status")
                );
                list.add(a);
            }
        }
        return list;
    }

    public List<Appointment> getScheduleForDoctorOnDate(int doctorId, Date date) throws SQLException {
        List<Appointment> list = new ArrayList<>();
        String sql = "SELECT a.id, a.date, a.time, a.status, " +
                     "d.id AS did, d.name AS dname, d.specialization, " +
                     "p.id AS pid, p.name AS pname, p.age, p.phone " +
                     "FROM appointments a " +
                     "JOIN doctors d ON a.doctor_id = d.id " +
                     "JOIN patients p ON a.patient_id = p.id " +
                     "WHERE a.doctor_id = ? AND a.date = ? " +
                     "ORDER BY a.time";
        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, doctorId);
            ps.setDate(2, date);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Doctor d = new Doctor(
                            rs.getInt("did"),
                            rs.getString("dname"),
                            rs.getString("specialization")
                    );
                    Patient p = new Patient(
                            rs.getInt("pid"),
                            rs.getString("pname"),
                            rs.getInt("age"),
                            rs.getString("phone")
                    );
                    Appointment a = new Appointment(
                            rs.getInt("id"),
                            d,
                            p,
                            rs.getDate("date"),
                            rs.getTime("time"),
                            rs.getString("status")
                    );
                    list.add(a);
                }
            }
        }
        return list;
    }

    public void cancelAppointment(int id) throws SQLException {
        String sql = "UPDATE appointments SET status = 'CANCELLED' WHERE id = ?";
        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        }
    }
}
