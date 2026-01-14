package com.hospital.app.servlet;

import com.hospital.app.dao.AppointmentDAO;
import com.hospital.app.dao.DoctorDAO;
import com.hospital.app.model.Appointment;
import com.hospital.app.model.Doctor;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.sql.Date;
import java.sql.SQLException;
import java.util.List;

@WebServlet(name = "ScheduleServlet", urlPatterns = {"/schedule"})
public class ScheduleServlet extends HttpServlet {

    private AppointmentDAO appointmentDAO;
    private DoctorDAO doctorDAO;

    @Override
    public void init() {
        appointmentDAO = new AppointmentDAO();
        doctorDAO = new DoctorDAO();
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

        try {
            List<Doctor> doctors = doctorDAO.getAllDoctors();
            req.setAttribute("doctors", doctors);
        } catch (SQLException e) {
            req.setAttribute("error", "Error loading doctors: " + e.getMessage());
        }

        String doctorIdStr = req.getParameter("doctorId");
        String dateStr = req.getParameter("date");

        if (doctorIdStr != null && dateStr != null && !doctorIdStr.isEmpty() && !dateStr.isEmpty()) {
            try {
                int doctorId = Integer.parseInt(doctorIdStr);
                Date date = Date.valueOf(dateStr);
                List<Appointment> schedule = appointmentDAO.getScheduleForDoctorOnDate(doctorId, date);
                req.setAttribute("schedule", schedule);
                req.setAttribute("selectedDoctorId", doctorIdStr);
                req.setAttribute("selectedDate", dateStr);
            } catch (Exception e) {
                req.setAttribute("error", "Error fetching schedule: " + e.getMessage());
            }
        }

        req.getRequestDispatcher("schedule.jsp").forward(req, resp);
    }
}
