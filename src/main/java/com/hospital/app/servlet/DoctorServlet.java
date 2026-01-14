package com.hospital.app.servlet;

import com.hospital.app.dao.DoctorDAO;
import com.hospital.app.model.Doctor;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

@WebServlet(name = "DoctorServlet", urlPatterns = {"/doctors"})
public class DoctorServlet extends HttpServlet {

    private DoctorDAO doctorDAO;

    @Override
    public void init() {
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
        req.getRequestDispatcher("doctors.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        if (!ensureAdmin(req, resp)) return;

        String name = req.getParameter("name");
        String spec = req.getParameter("specialization");

        if (name == null || name.trim().isEmpty() || spec == null || spec.trim().isEmpty()) {
            req.setAttribute("error", "Name and specialization cannot be empty.");
        } else {
            Doctor d = new Doctor(name.trim(), spec.trim());
            try {
                doctorDAO.addDoctor(d);
                req.setAttribute("success", "Doctor added successfully!");
            } catch (SQLException e) {
                req.setAttribute("error", "Error adding doctor: " + e.getMessage());
            }
        }
        doGet(req, resp);
    }
}
