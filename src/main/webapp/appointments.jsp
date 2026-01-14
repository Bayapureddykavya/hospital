<%@ page import="java.util.List" %>
<%@ page import="com.hospital.app.model.Appointment" %>
<%@ page import="com.hospital.app.model.Doctor" %>
<%@ page import="com.hospital.app.model.Patient" %>
<%@ include file="WEB-INF/includes/header.jspf" %>
<%
    String error = (String) request.getAttribute("error");
    String success = (String) request.getAttribute("success");
    List<Appointment> appointments = (List<Appointment>) request.getAttribute("appointments");
    List<Doctor> doctors = (List<Doctor>) request.getAttribute("doctors");
    List<Patient> patients = (List<Patient>) request.getAttribute("patients");
%>
<div class="row">
    <div class="col-md-5 mb-4">
        <div class="card p-4">
            <h3 class="mb-3">Book Appointment</h3>
            <% if (error != null) { %>
                <div class="alert alert-danger"><%=error%></div>
            <% } %>
            <% if (success != null) { %>
                <div class="alert alert-success"><%=success%></div>
            <% } %>
            <form method="post" action="appointments">
                <div class="mb-3">
                    <label class="form-label">Doctor</label>
                    <select name="doctorId" class="form-select" required>
                        <option value="">Select doctor</option>
                        <% if (doctors != null) {
                               for (Doctor d : doctors) { %>
                            <option value="<%=d.getId()%>">
                                <%=d.getName()%> (<%=d.getSpecialization()%>)
                            </option>
                        <%   }
                           } %>
                    </select>
                </div>
                <div class="mb-3">
                    <label class="form-label">Patient</label>
                    <select name="patientId" class="form-select" required>
                        <option value="">Select patient</option>
                        <% if (patients != null) {
                               for (Patient p : patients) { %>
                            <option value="<%=p.getId()%>">
                                <%=p.getName()%> (Age <%=p.getAge()%>)
                            </option>
                        <%   }
                           } %>
                    </select>
                </div>
                <div class="mb-3">
                    <label class="form-label">Date</label>
                    <input type="date" name="date" class="form-control" required/>
                </div>
                <div class="mb-3">
                    <label class="form-label">Time (HH:MM)</label>
                    <input type="time" name="time" class="form-control" required/>
                </div>
                <button class="btn btn-primary w-100">Book</button>
            </form>
        </div>
    </div>
    <div class="col-md-7 mb-4">
        <div class="card p-4">
            <h3 class="mb-3">Appointments</h3>
            <table class="table table-hover align-middle">
                <thead class="table-light">
                <tr>
                    <th>ID</th>
                    <th>Doctor</th>
                    <th>Patient</th>
                    <th>Date</th>
                    <th>Time</th>
                    <th>Status</th>
                    <th></th>
                </tr>
                </thead>
                <tbody>
                <% if (appointments != null && !appointments.isEmpty()) {
                       for (Appointment a : appointments) { %>
                    <tr>
                        <td><%=a.getId()%></td>
                        <td><%=a.getDoctor().getName()%></td>
                        <td><%=a.getPatient().getName()%></td>
                        <td><%=a.getDate()%></td>
                        <td><%=a.getTime()%></td>
                        <td>
                            <span class="badge bg-<%= "BOOKED".equals(a.getStatus()) ? "success" : "secondary" %>">
                                <%=a.getStatus()%>
                            </span>
                        </td>
                        <td>
                            <% if ("BOOKED".equals(a.getStatus())) { %>
                                <a href="appointments?action=cancel&id=<%=a.getId()%>"
                                   class="btn btn-sm btn-outline-danger">Cancel</a>
                            <% } %>
                        </td>
                    </tr>
                <%   }
                   } else { %>
                    <tr><td colspan="7" class="text-center text-muted">No appointments.</td></tr>
                <% } %>
                </tbody>
            </table>
        </div>
    </div>
</div>
<%@ include file="WEB-INF/includes/footer.jspf" %>
