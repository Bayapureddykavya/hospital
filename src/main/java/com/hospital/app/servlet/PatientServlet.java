package com.hospital.app.servlet;

import com.hospital.app.dao.PatientDAO;
import com.hospital.app.model.Patient;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

@WebServlet(name = "PatientServlet", urlPatterns = {"/patients"})
public class PatientServlet extends HttpServlet {

    private PatientDAO patientDAO;

    @Override
    public void init() {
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

        try {
            List<Patient> patients = patientDAO.getAllPatients();
            req.setAttribute("patients", patients);
        } catch (SQLException e) {
            req.setAttribute("error", "Error loading patients: " + e.getMessage());
        }
        req.getRequestDispatcher("patients.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        if (!ensureAdmin(req, resp)) return;

        String name = req.getParameter("name");
        String ageStr = req.getParameter("age");
        String phone = req.getParameter("phone");

        try {
            int age = Integer.parseInt(ageStr);
            if (age <= 0) throw new NumberFormatException();
            Patient p = new Patient(name.trim(), age, phone.trim());
            patientDAO.addPatient(p);
            req.setAttribute("success", "Patient registered successfully!");
        } catch (NumberFormatException e) {
            req.setAttribute("error", "Invalid age.");
        } catch (SQLException e) {
            req.setAttribute("error", "Error registering patient: " + e.getMessage());
        }
        doGet(req, resp);
    }
}
