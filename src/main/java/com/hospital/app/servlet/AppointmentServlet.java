package com.hospital.app.servlet;

import com.hospital.app.dao.AppointmentDAO;
import com.hospital.app.dao.DoctorDAO;
import com.hospital.app.dao.PatientDAO;
import com.hospital.app.model.Appointment;
import com.hospital.app.model.Doctor;
import com.hospital.app.model.Patient;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.sql.Date;
import java.sql.SQLException;
import java.sql.Time;
import java.util.List;

@WebServlet(name = "AppointmentServlet", urlPatterns = {"/appointments"})
public class AppointmentServlet extends HttpServlet {

    private AppointmentDAO appointmentDAO;
    private DoctorDAO doctorDAO;
    private PatientDAO patientDAO;

    @Override
    public void init() {
        appointmentDAO = new AppointmentDAO();
        doctorDAO = new DoctorDAO();
        patientDAO = new PatientDAO();
    }

    private boolean ensureAdmin(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        HttpSession session = req.getSession(false);
        if (session == null || session.getAttribute("adminUser") == null) {
            resp.sendRedirect(req.getContextPath() + "/login");
            return false;
        }
        return true;
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        if (!ensureAdmin(req, resp)) return;

        String action = req.getParameter("action");
        String idStr = req.getParameter("id");

        if ("cancel".equals(action) && idStr != null) {
            try {
                int id = Integer.parseInt(idStr);
                appointmentDAO.cancelAppointment(id);
                req.setAttribute("success", "Appointment cancelled.");
            } catch (Exception e) {
                req.setAttribute("error", "Error cancelling: " + e.getMessage());
            }
        }

        try {
            List<Appointment> appointments = appointmentDAO.getAllAppointments();
            List<Doctor> doctors = doctorDAO.getAllDoctors();
            List<Patient> patients = patientDAO.getAllPatients();
            req.setAttribute("appointments", appointments);
            req.setAttribute("doctors", doctors);
            req.setAttribute("patients", patients);
        } catch (SQLException e) {
            req.setAttribute("error", "Error loading data: " + e.getMessage());
        }

        req.getRequestDispatcher("appointments.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        if (!ensureAdmin(req, resp)) return;

        String doctorIdStr = req.getParameter("doctorId");
        String patientIdStr = req.getParameter("patientId");
        String dateStr = req.getParameter("date");
        String timeStr = req.getParameter("time");

        try {
            int doctorId = Integer.parseInt(doctorIdStr);
            int patientId = Integer.parseInt(patientIdStr);
            Date date = Date.valueOf(dateStr);
            Time time = Time.valueOf(timeStr + ":00");

            Doctor doctor = doctorDAO.getDoctorById(doctorId);
            Patient patient = patientDAO.getPatientById(patientId);
            if (doctor == null || patient == null) {
                throw new RuntimeException("Invalid doctor or patient.");
            }

            Appointment appt = new Appointment(doctor, patient, date, time, "BOOKED");
            appointmentDAO.addAppointment(appt);
            req.setAttribute("success", "Appointment booked!");
        } catch (Exception e) {
            req.setAttribute("error", "Error booking appointment: " + e.getMessage());
        }
        doGet(req, resp);
    }
}
